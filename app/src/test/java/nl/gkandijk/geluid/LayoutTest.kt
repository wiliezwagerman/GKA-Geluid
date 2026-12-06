package nl.gkandijk.geluid

import org.junit.Assert.assertEquals
import org.junit.Test

class LayoutTest {
    @Test
    fun stereoChannels() {
        val f = FaderDef(label = "Beamer", tag = "Level2", ch = 1, chs = listOf(1, 2))
        assertEquals(listOf(1, 2), f.levelChannels)
        assertEquals(listOf(1, 2), f.muteChannels)
    }

    @Test
    fun separateMuteBlock() {
        val f = FaderDef(label = "Kansel", tag = "Level12", muteTag = "Mute1", muteCh = 1)
        assertEquals(listOf(1), f.levelChannels)
        assertEquals(listOf(1), f.muteChannels)
    }

    @Test
    fun bundledLayoutParses() {
        val text = java.io.File("src/main/assets/layout.json").readText()
        val layout = LayoutLoader.parse(text)
        val beamer = layout.pages.first().faders.first { it.label == "Beamer PC" }
        assertEquals(listOf(1, 2), beamer.levelChannels)
    }
}
