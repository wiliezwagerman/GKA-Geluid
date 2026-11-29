package nl.gkandijk.geluid.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FaderTaperTest {
    @Test
    fun endpoints() {
        assertEquals(0f, FaderTaper.toPos(-100f), 1e-4f)
        assertEquals(1f, FaderTaper.toPos(12f), 1e-4f)
        assertEquals(0.8f, FaderTaper.toPos(0f), 1e-4f)
    }

    @Test
    fun roundTrip() {
        var v = -100f
        while (v <= 12f) {
            assertEquals(v, FaderTaper.toDb(FaderTaper.toPos(v)), 0.01f)
            v += 0.5f
        }
    }

    @Test
    fun monotonic() {
        var prev = -1f
        var v = -110f
        while (v <= 15f) {
            val p = FaderTaper.toPos(v)
            assertTrue(p > prev)
            prev = p
            v += 0.25f
        }
    }
}
