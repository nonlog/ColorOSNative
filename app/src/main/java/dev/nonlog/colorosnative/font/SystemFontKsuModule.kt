package dev.nonlog.colorosnative.font

import android.content.Context
import java.io.File
import java.security.MessageDigest
import java.util.concurrent.TimeUnit

/**
 * Publishes user-imported custom fonts into a KernelSU / Magisk module overlay at
 * `/data/adb/modules/coloros_native_fonts/system/fonts/` so native/Rust apps that scan
 * `/system/fonts` directly via readdir (such as Tern / fontdb) can discover them by family name.
 * Never overwrites stock `/system/fonts` files.
 */
internal object SystemFontKsuModule {
    const val ENABLED = "system_font_ksu_dir_mount"
    private const val MODULE_DIR = "/data/adb/modules/coloros_native_fonts"
    private const val FONTS_DIR = "$MODULE_DIR/system/fonts"

    fun isEnabled(context: Context): Boolean =
        context.settingsPrefs().getBoolean(ENABLED, false)

    fun setEnabled(context: Context, enabled: Boolean): Int {
        val app = context.applicationContext
        app.settingsPrefs().edit().putBoolean(ENABLED, enabled).apply()
        return if (enabled) sync(app) else {
            remove()
            0
        }
    }

    fun syncIfEnabled(context: Context) {
        val app = context.applicationContext
        if (isEnabled(app)) {
            runCatching { sync(app) }
                .onFailure { FontFailureLog.record("KSU /system/fonts sync failed", it) }
        }
    }

    @Synchronized
    fun sync(context: Context): Int {
        val app = context.applicationContext
        val prefs = app.settingsPrefs()
        val de = app.createDeviceProtectedStorageContext()
        val customDir = File(de.filesDir, "system_fonts")

        val entries = linkedMapOf<String, Pair<File, String>>() // sha256 -> (sourceFile, safeName)
        val slots = listOf(SystemFontHooks.MONO, SystemFontHooks.LATIN, SystemFontHooks.ZH)
        for (slot in slots) {
            val choice = prefs.getInt(slot, SystemFontHooks.defaultChoice(slot))
            if (choice != SystemFontStore.customIndex(slot)) continue
            val src = File(customDir, "$slot.font")
            if (!src.isFile || src.length() <= 0L) continue
            val hash = sha256(src)
            if (hash in entries) continue
            val label = SystemFontStore.customLabel(app, slot)
            val fileName = sanitizeFileName(label, fallback = "ColorOSNative_${slot}.ttf")
            entries[hash] = src to fileName
        }

        if (entries.isEmpty()) {
            remove()
            return 0
        }

        val prop = """
            id=coloros_native_fonts
            name=ColorOS Native System Fonts
            version=v1.0
            versionCode=1
            author=ColorOSNative
            description=Mounts custom imported fonts into /system/fonts for native apps (e.g. Tern).
        """.trimIndent() + "\n"

        val stageDir = File(de.cacheDir, "ksu_fonts_stage").apply {
            deleteRecursively()
            mkdirs()
        }
        val propFile = File(stageDir, "module.prop").apply { writeText(prop) }

        val usedNames = hashSetOf<String>()
        val copyCommands = StringBuilder()
        copyCommands.append("set -e; ")
        copyCommands.append("rm -rf ${quote(FONTS_DIR)} && mkdir -p ${quote(FONTS_DIR)} && ")
        copyCommands.append("chmod 0755 ${quote(MODULE_DIR)} ${quote("$MODULE_DIR/system")} ${quote(FONTS_DIR)} && ")
        copyCommands.append("cp ${quote(propFile.absolutePath)} ${quote("$MODULE_DIR/module.prop")} && ")
        copyCommands.append("chmod 0644 ${quote("$MODULE_DIR/module.prop")} && ")

        for ((_, pair) in entries) {
            val (src, desiredName) = pair
            var targetName = desiredName
            if (File("/system/fonts/$targetName").exists() || !usedNames.add(targetName.lowercase())) {
                targetName = "ColorOSNative_$targetName"
                usedNames.add(targetName.lowercase())
            }
            val dest = "$FONTS_DIR/$targetName"
            copyCommands.append("cp ${quote(src.absolutePath)} ${quote(dest)} && ")
            copyCommands.append("chmod 0644 ${quote(dest)} && ")
            copyCommands.append("(chcon u:object_r:system_file:s0 ${quote(dest)} 2>/dev/null || true) && ")
        }
        copyCommands.append("true")

        try {
            runRoot(copyCommands.toString())
        } finally {
            stageDir.deleteRecursively()
        }
        return entries.size
    }

    @Synchronized
    fun remove() {
        runRoot("rm -rf ${quote(MODULE_DIR)}")
    }

    private fun sanitizeFileName(raw: String?, fallback: String): String {
        val base = raw?.substringAfterLast('/')?.substringAfterLast('\\')?.trim().orEmpty()
        val cleaned = base.replace(Regex("[^A-Za-z0-9._-]"), "_")
            .trim('_')
        if (cleaned.isEmpty()) return fallback
        val lower = cleaned.lowercase()
        return if (lower.endsWith(".ttf") || lower.endsWith(".otf") || lower.endsWith(".ttc")) {
            cleaned
        } else {
            "$cleaned.ttf"
        }
    }

    private fun sha256(file: File): String {
        val md = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buf = ByteArray(65536)
            while (true) {
                val n = input.read(buf)
                if (n < 0) break
                md.update(buf, 0, n)
            }
        }
        return md.digest().joinToString("") { "%02x".format(it.toInt() and 255) }
    }

    private fun quote(value: String) = "'" + value.replace("'", "'\\''") + "'"

    private fun runRoot(cmd: String) {
        val proc = ProcessBuilder("su", "-c", cmd).redirectErrorStream(true).start()
        val output = proc.inputStream.bufferedReader().readText()
        if (!proc.waitFor(30, TimeUnit.SECONDS)) {
            proc.destroyForcibly()
            error("Root command timed out")
        }
        check(proc.exitValue() == 0) { output.ifBlank { "su exited with ${proc.exitValue()}" } }
    }
}
