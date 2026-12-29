package dev.anilbeesetti.nextplayer.core.ui.theme

import kotlin.math.atan2
import kotlin.math.cbrt
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Picks the most prominent colorful hue in [pixels] (ARGB).
 * Returns null for artwork that is mostly black, white or grey, so the normal theme stays.
 */
fun contentSeedColor(pixels: IntArray): Int? {
    val weights = DoubleArray(HUE_BUCKETS)
    val best = IntArray(HUE_BUCKETS)
    val bestChroma = DoubleArray(HUE_BUCKETS)
    for (pixel in pixels) {
        if (pixel ushr 24 < 128) continue
        val (tone, chroma, hue) = toLch(pixel)
        if (tone !in 15.0..90.0 || chroma < 16.0) continue
        val bucket = (hue / (360.0 / HUE_BUCKETS)).toInt() % HUE_BUCKETS
        weights[bucket] += chroma
        if (chroma > bestChroma[bucket]) {
            bestChroma[bucket] = chroma
            best[bucket] = pixel
        }
    }
    val winner = weights.indices.maxBy { weights[it] }
    // Ignore tiny specks of color in an otherwise neutral picture.
    return best[winner].takeIf { weights[winner] >= pixels.size * 0.5 }
}

/** Returns CIE lightness (tone), chroma and hue in degrees. */
internal fun toLch(argb: Int): Triple<Double, Double, Double> {
    fun linear(shift: Int): Double {
        val c = (argb shr shift and 0xFF) / 255.0
        return if (c <= 0.04045) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
    }
    val r = linear(16)
    val g = linear(8)
    val b = linear(0)
    fun f(t: Double) = if (t > 0.008856) cbrt(t) else 7.787 * t + 16.0 / 116
    val x = f((0.4124 * r + 0.3576 * g + 0.1805 * b) / 0.95047)
    val y = f(0.2126 * r + 0.7152 * g + 0.0722 * b)
    val z = f((0.0193 * r + 0.1192 * g + 0.9505 * b) / 1.08883)
    val labA = 500 * (x - y)
    val labB = 200 * (y - z)
    val hue = (Math.toDegrees(atan2(labB, labA)) + 360) % 360
    return Triple(116 * y - 16, hypot(labA, labB), hue)
}

/**
 * Builds an opaque ARGB color with the given tone. Chroma is reduced until the color fits in sRGB,
 * which keeps the tone, and therefore text contrast, unchanged.
 */
internal fun fromLch(tone: Double, chroma: Double, hue: Double): Int {
    var c = chroma
    while (true) {
        val y = (tone + 16) / 116
        val x = y + c * cos(Math.toRadians(hue)) / 500
        val z = y - c * sin(Math.toRadians(hue)) / 200
        fun inv(t: Double) = if (t * t * t > 0.008856) t * t * t else (t - 16.0 / 116) / 7.787
        val xr = inv(x) * 0.95047
        val yr = inv(y)
        val zr = inv(z) * 1.08883
        val rgb = doubleArrayOf(
            3.2406 * xr - 1.5372 * yr - 0.4986 * zr,
            -0.9689 * xr + 1.8758 * yr + 0.0415 * zr,
            0.0557 * xr - 0.2040 * yr + 1.0570 * zr,
        )
        if (c <= 0 || rgb.all { it in -0.001..1.001 }) {
            return rgb.fold(0xFF) { result, value ->
                val v = value.coerceIn(0.0, 1.0)
                val s = if (v <= 0.0031308) 12.92 * v else 1.055 * v.pow(1 / 2.4) - 0.055
                (result shl 8) or (s * 255).roundToInt()
            }
        }
        c -= 1.0
    }
}

private const val HUE_BUCKETS = 24
