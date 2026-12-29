package eu.kanade.tachiyomi.ui.reader.model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ReaderPositionTest {

    @Test
    fun `round trips through serialization`() {
        val position = ReaderPosition(chapterId = 42L, pageIndex = 7, fraction = 0.375f)
        assertEquals(position, ReaderPosition.parse(position.serialize()))
    }

    @Test
    fun `keeps negative and large fractions`() {
        val above = ReaderPosition(chapterId = 1L, pageIndex = 0, fraction = -0.5f)
        assertEquals(above, ReaderPosition.parse(above.serialize()))

        val below = ReaderPosition(chapterId = 1L, pageIndex = 2, fraction = 2.25f)
        assertEquals(below, ReaderPosition.parse(below.serialize()))
    }

    @Test
    fun `rejects malformed values`() {
        assertNull(ReaderPosition.parse(null))
        assertNull(ReaderPosition.parse(""))
        assertNull(ReaderPosition.parse("1:2"))
        assertNull(ReaderPosition.parse("1:2:0.5:extra"))
        assertNull(ReaderPosition.parse("abc:2:0.5"))
        assertNull(ReaderPosition.parse("1:abc:0.5"))
        assertNull(ReaderPosition.parse("1:2:abc"))
        assertNull(ReaderPosition.parse("1:-1:0.5"))
        assertNull(ReaderPosition.parse("1:2:NaN"))
        assertNull(ReaderPosition.parse("1:2:Infinity"))
    }
}
