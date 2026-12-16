package dev.nonlog.colorosnative.font

import android.content.Context
import android.os.ParcelFileDescriptor
import android.os.Build

import io.github.libxposed.service.XposedService
import java.io.File
import java.security.MessageDigest

internal object NativeFontBridge {
    fun prepare(context: Context, service: XposedService, overrideKey: String? = null,
                overrideValue: Int? = null, overrideFile: File? = null): String {
        val overrides = if (overrideKey != null) mapOf(overrideKey to (requireNotNull(overrideValue) to overrideFile)) else emptyMap()
        return prepare(context, service, overrides)
    }

    fun prepare(context: Context, service: XposedService, overrides: Map<String, Pair<Int, File?>>): String {
        val de = context.createDeviceProtectedStorageContext()
        val directory = File(de.cacheDir, "native_font_metadata").also { check(it.isDirectory || it.mkdirs()) }
        val prefs = context.settingsPrefs()
        val available = service.listRemoteFiles().toMutableSet()
        val paths = linkedMapOf<String, String>()
        val selected = linkedMapOf<String, List<FontOverlayXml.Source>>()
        fun publish(prefix: String, suffix: String, bytes: ByteArray): String {
            FontOperation.report(FontOperation.Step.VERIFY_FONT, "SHA-256")
            val hash = digest(bytes)
            val name = "$prefix$hash$suffix"
            if (name !in available) {
                FontOperation.report(FontOperation.Step.PUBLISH_FONT, name)
                try {
                    ParcelFileDescriptor.AutoCloseOutputStream(service.openRemoteFile(name)).use { output ->
                        output.channel.truncate(0); output.channel.position(0)
                        output.write(bytes); output.fd.sync()
                    }
                    available += name
                } catch (error: Exception) { runCatching { service.deleteRemoteFile(name) }; throw error }
            }
            return name
        }
        val processedCustomCache = mutableMapOf<String, FontOverlayXml.Source>()
        val roles = listOf("zh" to SystemFontHooks.ZH, "latin" to SystemFontHooks.LATIN, "mono" to SystemFontHooks.MONO, "emoji" to SystemFontHooks.EMOJI)
        for ((role, key) in roles) {
            FontOperation.report(FontOperation.Step.BUILD_CONFIG, key)
            val override = overrides[key]
            val choice = override?.first ?: prefs.getInt(key, SystemFontHooks.defaultChoice(key))
            if ((role == "mono" && choice < 0) || (role == "emoji" && choice == 0)) continue
            // Default must explicitly undo any previous overlay, even when OEM replacement is disabled.
            if ((role == "zh" || role == "latin") && choice == 0) {
                selected[role] = SystemOppoFonts.find(role == "zh").map { file ->
                    FontOperation.report(FontOperation.Step.PARSE_FONT, file.absolutePath)
                    FontOverlayXml.Source("../..${file.absolutePath}", FontFileInfo.read(file))
                }
                continue
            }
            if (role == "zh" && choice == 1) {
                selected[role] = SystemCjkFonts.find().map { file ->
                    FontOperation.report(FontOperation.Step.PARSE_FONT, file.absolutePath)
                    FontOverlayXml.Source("../..${file.absolutePath}", FontFileInfo.read(file))
                }
                continue
            }
            if (role == "emoji") {
                val file = if (choice == SystemFontStore.customIndex(key)) {
                    override?.second ?: File(de.filesDir, "system_fonts/$key.font")
                } else EmojiFontStore.obtain(context, choice)
                val digest = MessageDigest.getInstance("SHA-256")
                FontOperation.report(FontOperation.Step.VERIFY_FONT, file.name + "\nSHA-256")
                file.inputStream().use { input ->
                    val buffer = ByteArray(65536)
                    while (true) {
                        FontOperation.check()
                        val count = input.read(buffer); if (count < 0) break
                        digest.update(buffer, 0, count)
                    }
                }
                val hash = digest.digest().joinToString("") { "%02x".format(it.toInt() and 255) }
                val name = "nativefont_$hash.font"
                if (name !in available) {
                    FontOperation.report(FontOperation.Step.PUBLISH_FONT, name)
                    try {
                        ParcelFileDescriptor.AutoCloseOutputStream(service.openRemoteFile(name)).use { output ->
                            output.channel.truncate(0); output.channel.position(0)
                            file.inputStream().use { FontOperation.copy(it, output) }; output.fd.sync()
                        }
                        available += name
                    } catch (error: Exception) { runCatching { service.deleteRemoteFile(name) }; throw error }
                }
                paths["/system/fonts/colorosnative/$hash.ttf"] = name
                selected[role] = listOf(FontOverlayXml.Source("colorosnative/$hash.ttf", FontFileInfo.read(file).filter { it.color }))
                continue
            }
            if (choice == SystemFontStore.customIndex(key)) {
                val file = override?.second ?: File(de.filesDir, "system_fonts/$key.font")
                val cacheKey = file.canonicalPath
                val cached = processedCustomCache[cacheKey]
                if (cached != null) {
                    selected[role] = listOf(cached)
                    continue
                }
                FontOperation.report(FontOperation.Step.LOAD_FONT, file.absolutePath)
                val raw = file.readBytes().also { FontOperation.check() }
                FontOperation.report(FontOperation.Step.PARSE_FONT, key)
                val data = EmojiFontPriority.apply(raw)
                val hash = digest(data)
                val path = "/system/fonts/colorosnative/$hash.ttf"
                paths[path] = publish("nativefont_", ".font", data)
                val metaFile = File.createTempFile("metadata-", ".font", directory)
                val src = try {
                    FontOperation.report(FontOperation.Step.PARSE_FONT, "colorosnative/$hash.ttf")
                    metaFile.writeBytes(data)
                    FontOverlayXml.Source("colorosnative/$hash.ttf", FontFileInfo.read(metaFile))
                } finally { metaFile.delete() }
                processedCustomCache[cacheKey] = src
                selected[role] = listOf(src)
                continue
            }
            val bytes: List<ByteArray> = run {
                val assets = when (role) {
                    "latin" -> when (choice) {
                        4 -> listOf("clock_fonts/Figtree.ttf", "clock_fonts/Figtree-Italic.ttf")
                        5 -> listOf("clock_fonts/GoogleSansFlex.ttf")
                        else -> listOf("clock_fonts/${if (choice == 1) "Inter" else "Manrope"}.ttf")
                    }
                    else -> {
                        val name = listOf("MapleMono", "JetBrainsMono", "FiraCode", "CascadiaCode")[choice.coerceIn(0, 3)]
                        if (choice == 2) listOf("system_fonts/$name.ttf")
                        else listOf("system_fonts/$name.ttf", "system_fonts/$name-Italic.ttf")
                    }
                }
                assets.map { asset ->
                    FontOperation.report(FontOperation.Step.LOAD_FONT, asset)
                    context.assets.open(asset).use { input ->
                        input.readBytes().also { FontOperation.check() }
                    }
                }
            }
            val fonts = mutableListOf<FontOverlayXml.Source>()
            for (raw in bytes) {
                FontOperation.report(FontOperation.Step.PARSE_FONT, key)
                val data = EmojiFontPriority.apply(raw)
                val hash = digest(data)
                val path = "/system/fonts/colorosnative/$hash.ttf"
                paths[path] = publish("nativefont_", ".font", data)
                val file = File.createTempFile("metadata-", ".font", directory)
                try {
                    FontOperation.report(FontOperation.Step.PARSE_FONT, "colorosnative/$hash.ttf")
                    file.writeBytes(data); fonts += FontOverlayXml.Source("colorosnative/$hash.ttf", FontFileInfo.read(file))
                }
                finally { file.delete() }
            }
            selected[role] = fonts
        }
        for (path in listOf("/system/etc/fonts.xml", "/system/etc/font_fallback.xml", "/system_ext/etc/fonts_base.xml",
                            "/product/etc/fonts_customization.xml")) {
            val source = File(path)
            if (!source.isFile) continue
            FontOperation.report(FontOperation.Step.BUILD_CONFIG, path)
            val config = if (path.startsWith("/product/")) selected.mapValues { (_, fonts) ->
                fonts.map { FontOverlayXml.Source(if (it.path.startsWith("../../")) it.path else "../../system/fonts/${it.path}", it.faces) }
            } else selected
            val remote = publish("nativecfg_", ".xml", FontOverlayXml.rewrite(original(context, path), config))
            paths[path] = remote
            if (path.startsWith("/system_ext/") || path.startsWith("/product/")) paths["/system$path"] = remote
        }
        check("/system/etc/fonts.xml" in paths) { "System font configuration unavailable" }
        val manifest = paths.entries.joinToString("\n", postfix = "\n") { (path, remote) -> "$path\t$remote" }.toByteArray()
        return publish("nativemap_", ".txt", manifest)
    }
    private fun digest(bytes: ByteArray) = MessageDigest.getInstance("SHA-256").digest(bytes)
        .joinToString("") { "%02x".format(it.toInt() and 255) }

    // Once mounted, File(path) is our previous output. Always rewrite the stock XML so resetting
    // one font choice also restores its original family. A firmware update gets a fresh baseline.
    @Synchronized
    private fun original(context: Context, path: String): ByteArray {
        val de = context.createDeviceProtectedStorageContext()
        val directory = File(de.filesDir, "font_mount_originals/${digest(Build.FINGERPRINT.toByteArray())}")
        check(directory.isDirectory || directory.mkdirs())
        val file = File(directory, digest(path.toByteArray()) + ".xml")
        if (!file.isFile) {
            val bytes = File(path).readBytes()
            val xml = String(bytes, Charsets.UTF_8)
            check(!xml.contains("colorosnative/") && !xml.contains("coloros-native-webview/")
                && !xml.contains("coloros-native-fonts:") && !xml.contains("colorosmod/")
                && !xml.contains("coloros-mod-webview/") && !xml.contains("coloros-mod-fonts:")) {
                "Stock font configuration unavailable; restore font mounts before rebuilding metadata"
            }
            val temporary = File.createTempFile("original-", ".xml", directory)
            try {
                temporary.outputStream().use { it.write(bytes); it.fd.sync() }
                check(temporary.renameTo(file))
            } finally { temporary.delete() }
        }
        return file.readBytes()
    }
}
