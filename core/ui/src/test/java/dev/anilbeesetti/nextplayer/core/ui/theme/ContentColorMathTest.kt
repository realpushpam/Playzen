package dev.anilbeesetti.nextplayer.core.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ContentColorMathTest {
    @Test
    fun neutralArtworkKeepsNormalTheme() {
        assertNull(contentSeedColor(IntArray(100) { 0xFF808080.toInt() }))
    }

    @Test
    fun dominantColorWins() {
        val red = 0xFFC62828.toInt()
        val blue = 0xFF1565C0.toInt()
        assertEquals(red, contentSeedColor(IntArray(100) { if (it < 80) red else blue }))
    }

    @Test
    fun generatedColorKeepsRequestedTone() {
        assertEquals(40.0, toLch(fromLch(40.0, 48.0, 250.0)).first, 1.0)
    }
}
