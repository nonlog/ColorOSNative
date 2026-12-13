package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.net.Uri
import android.os.ParcelFileDescriptor
import android.provider.OpenableColumns
import dev.nonlog.colorosnative.xposed.AppPrefStore
import dev.nonlog.colorosnative.xposed.PrefKeys
import java.io.File
import java.io.FileOutputStream
import java.security.MessageDigest
import java.util.zip.ZipFile

/**
 * Manages built-in (`Evolution X 17 / marble`) and user-imported (`.apk` RRO Overlay or `.zip`)
 * Status Bar Icon Packs, syncing imported archives to SystemUI via LSPosed `openRemoteFile`.
 */
object StatusBarIconPackStore {
    const val MODE_BUILTIN_EVOX = 0
    const val MODE_CUSTOM_IMPORT = 1
    private const val MAX_PACK_BYTES = 64L * 1024L * 1024L

    data class ImportResult(
        val remoteName: String,
        val displayName: String,
        val isApk: Boolean,
        val entryCount: Int,
    )

    fun currentMode(context: Context): Int =
        AppPrefStore.getInt(context, PrefKeys.STATUS_BAR_ICON_PACK_MODE, MODE_BUILTIN_EVOX)

    fun currentCustomLabel(context: Context): String? =
        AppPrefStore.getString(context, PrefKeys.STATUS_BAR_ICON_PACK_LABEL, null)

    fun useBuiltinEvox(context: Context) {
        AppPrefStore.setInt(context, PrefKeys.STATUS_BAR_ICON_PACK_MODE, MODE_BUILTIN_EVOX)
    }

    /**
     * Imports either:
     * 1) An Android Status Bar Overlay `.apk` (Evolution X / crDroid / Iconify / LineageOS RRO APK), or
     * 2) A `.zip` archive containing PNG/WebP icons named by slot (`wifi_0..4`, `5g`, `lte`, `4g`,
     *    `airplane`, `alarm`, `bluetooth`, `vpn`, `hotspot`, `ringer_vibrate`, `ringer_silent`, `dnd`, etc.).
     */
    @Synchronized
    fun importPack(context: Context, uri: Uri): ImportResult {
        val service = AppPrefStore.firstService() ?: error("LSPosed service disconnected")
        val de = context.createDeviceProtectedStorageContext()
        val cacheDir = File(de.filesDir, "statusbar_packs").apply { mkdirs() }
        val rawName = queryDisplayName(context, uri) ?: "custom_icons.zip"
        val tempFile = File.createTempFile("sbpack-", ".tmp", cacheDir)
        try {
            val digest = MessageDigest.getInstance("SHA-256")
            context.contentResolver.openInputStream(uri).use { input ->
                requireNotNull(input) { "Cannot open selected file" }
                FileOutputStream(tempFile).use { out ->
                    val buf = ByteArray(65536)
                    var total = 0L
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        total += n
                        require(total <= MAX_PACK_BYTES) { "Icon pack exceeds 64 MB limit" }
                        digest.update(buf, 0, n)
                        out.write(buf, 0, n)
                    }
                    out.fd.sync()
                }
            }

            var isApk = false
            var iconCandidateCount = 0
            ZipFile(tempFile).use { zip ->
                val entries = zip.entries()
                while (entries.hasMoreElements()) {
                    val e = entries.nextElement()
                    if (e.isDirectory) continue
                    val name = e.name
                    if (name == "resources.arsc" || name == "AndroidManifest.xml") {
                        isApk = true
                    }
                    val lower = name.substringAfterLast('/').lowercase()
                    if (lower.endsWith(".png") || lower.endsWith(".webp") || lower.endsWith(".xml")) {
                        iconCandidateCount++
                    }
                }
            }
            require(isApk || iconCandidateCount > 0) {
                "Archive contains no recognizable Android resources or icon images (.apk / .zip)"
            }

            val ext = if (isApk) "apk" else "zip"
            val hash = digest.digest().joinToString("") { "%02x".format(it.toInt() and 0xff) }
            val remoteName = "sbpack_${hash.take(24)}.$ext"
            val oldRemote = AppPrefStore.getString(context, PrefKeys.STATUS_BAR_ICON_PACK_FILE, null)

            if (remoteName !in service.listRemoteFiles()) {
                ParcelFileDescriptor.AutoCloseOutputStream(service.openRemoteFile(remoteName)).use { out ->
                    out.channel.truncate(0)
                    out.channel.position(0)
                    tempFile.inputStream().use { it.copyTo(out, 65536) }
                    out.fd.sync()
                }
            }

            val localCopy = File(cacheDir, "current.$ext")
            tempFile.copyTo(localCopy, overwrite = true)

            AppPrefStore.setString(context, PrefKeys.STATUS_BAR_ICON_PACK_FILE, remoteName)
            AppPrefStore.setString(context, PrefKeys.STATUS_BAR_ICON_PACK_LABEL, rawName)
            AppPrefStore.setInt(context, PrefKeys.STATUS_BAR_ICON_PACK_MODE, MODE_CUSTOM_IMPORT)
            AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS, true)

            if (!oldRemote.isNullOrBlank() && oldRemote != remoteName) {
                runCatching { service.deleteRemoteFile(oldRemote) }
            }
            return ImportResult(
                remoteName = remoteName,
                displayName = rawName,
                isApk = isApk,
                entryCount = iconCandidateCount,
            )
        } finally {
            tempFile.delete()
        }
    }

    private fun queryDisplayName(context: Context, uri: Uri): String? = runCatching {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst() && !it.isNull(0)) it.getString(0) else null
        }
    }.getOrNull()
}
