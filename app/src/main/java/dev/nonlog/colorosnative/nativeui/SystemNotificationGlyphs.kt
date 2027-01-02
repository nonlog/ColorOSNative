package dev.nonlog.colorosnative.nativeui

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.graphics.drawable.VectorDrawable
import android.os.Looper
import android.util.LruCache
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ForkJoinPool
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/** System small icons only. Never inspect an application's launcher icon, artwork or avatar. */
internal object SystemNotificationGlyphs {
    class Glyph(val icon: Icon, private val state: Drawable.ConstantState) {
        fun newDrawable(resources: Resources): Drawable = state.newDrawable(resources).mutate()
    }

    private val cache = LruCache<Long, CompletableFuture<Glyph?>>(48)

    fun resolve(source: Icon): CompletableFuture<Glyph?>? {
        if (source.type != Icon.TYPE_RESOURCE) return null
        val id = source.resId
        val pkg = source.resPackage
        val framework = id ushr 24 == 1 || id ushr 24 == 0x0c
        if (!framework && pkg != "com.android.systemui") return null
        val res = AospPanelsBridge.hostApplicationContext()?.resources ?: return null
        // Only IDs in SystemUI's own resource table are admitted. Include overlay
        // configuration changes as well as density/night; never cache a tinted view.
        val key = (id.toLong() shl 32) or (res.configuration.hashCode().toLong() and 0xffffffffL)
        val request = synchronized(cache) {
            cache.get(key)?.let { return it }
            CompletableFuture<Glyph?>().also { cache.put(key, it) }
        }
        // RemoteViews normally prepares on a worker. A synchronous bind or a group
        // header on Main.immediate joins the same work without waiting or copying pixels.
        val decode = Runnable {
            var glyph: Glyph? = null
            try {
                glyph = resolveResource(res, id)
            } catch (_: Resources.NotFoundException) {
                // Some builds omit the framework counterpart. Keep the ROM icon.
            } finally {
                request.complete(glyph)
            }
        }
        if (Looper.getMainLooper().isCurrentThread) ForkJoinPool.commonPool().execute(decode) else decode.run()
        return request
    }

    private fun resolveResource(res: Resources, id: Int): Glyph? {
        val name = res.getResourceEntryName(id)
        // Framework and SystemUI IDs differ even across builds of the same API level.
        // Prefer a real Android vector over extracting an OEM picture of another symbol.
        val androidName = when (name) {
            "usb_notification_icon", "stat_sys_data_usb" -> "ic_usb_48dp"
            "adb_notification_icon" -> "stat_sys_adb"
            else -> name.removePrefix("oplus_").removeSuffix("_large")
        }
        if (androidName != name && (androidName.startsWith("stat_") || androidName.startsWith("ic_"))) {
            val match = res.getIdentifier(androidName, "drawable", "android")
            if (match != 0 && match != id) {
                val vector = res.getDrawable(match, null) as? VectorDrawable
                vector?.constantState?.let { return Glyph(Icon.createWithResource("android", match), it) }
            }
        }
        val bitmap = (res.getDrawable(id, null) as? BitmapDrawable)?.bitmap ?: return null
        if (bitmap.width < 16 || abs(bitmap.width - bitmap.height) > 2) return null
        val mask = extractGlyph(bitmap) ?: return null
        val state = BitmapDrawable(res, mask).constantState ?: return null
        return Glyph(Icon.createWithBitmap(mask), state)
    }

    /** Accept only a flat colored surround and one light neutral glyph. Reject photo,
     * gradient, multicolor and solid silhouettes instead of tinting them into dots. */
    private fun extractGlyph(source: Bitmap): Bitmap? {
        val side = min(source.width, 96)
        val readable = if (source.config == Bitmap.Config.HARDWARE) {
            source.copy(Bitmap.Config.ARGB_8888, false) ?: return null
        } else source
        val pixels = IntArray(side * side)
        try {
            if (readable.width == side && readable.height == side) {
                readable.getPixels(pixels, 0, side, 0, 0, side, side)
            } else {
                val sample = Bitmap.createBitmap(side, side, Bitmap.Config.ARGB_8888)
                try {
                    Canvas(sample).drawBitmap(readable, null, android.graphics.Rect(0, 0, side, side), Paint(Paint.FILTER_BITMAP_FLAG))
                    sample.getPixels(pixels, 0, side, 0, 0, side, side)
                } finally {
                    sample.recycle()
                }
            }
        } finally {
            if (readable !== source) readable.recycle()
        }
        val middle = side / 2
        val base = pixels[side * (side / 8) + middle]
        val low = min(Color.red(base), min(Color.green(base), Color.blue(base)))
        val high = max(Color.red(base), max(Color.green(base), Color.blue(base)))
        if (Color.alpha(base) < 240 || high - low < 40 || low > 160) return null
        var minX = side
        var minY = side
        var maxX = -1
        var maxY = -1
        var solid = 0
        var background = 0
        var unmatched = 0
        for (i in pixels.indices) {
            val color = pixels[i]
            pixels[i] = 0
            if (Color.alpha(color) < 200) continue
            val r = Color.red(color)
            val g = Color.green(color)
            val b = Color.blue(color)
            val strength = (min(r, min(g, b)) - low).coerceAtLeast(0) * 255 / (255 - low)
            // Each channel of an antialiased edge lies between the background and white.
            val remaining = 255 - strength
            if (abs(r - strength - Color.red(base) * remaining / 255) > 26 ||
                abs(g - strength - Color.green(base) * remaining / 255) > 26 ||
                abs(b - strength - Color.blue(base) * remaining / 255) > 26
            ) {
                if (++unmatched > pixels.size / 40) return null
                continue
            }
            if (strength < 32) {
                background++
                continue
            }
            pixels[i] = Color.argb(strength, 255, 255, 255)
            if (strength < 128) continue
            solid++
            val x = i % side
            val y = i / side
            minX = min(minX, x)
            maxX = max(maxX, x)
            minY = min(minY, y)
            maxY = max(maxY, y)
        }
        if (background < pixels.size / 2 || solid !in pixels.size / 60..pixels.size / 3) return null
        val extent = max(maxX - minX, maxY - minY) + 1
        if (extent !in side / 4..side * 4 / 5) return null
        val size = min(side, extent + max(2, extent / 9))
        val x = ((minX + maxX + 1 - size) / 2).coerceIn(0, side - size)
        val y = ((minY + maxY + 1 - size) / 2).coerceIn(0, side - size)
        return Bitmap.createBitmap(pixels, y * side + x, side, size, size, Bitmap.Config.ARGB_8888)
    }
}
