package eu.kanade.tachiyomi.ui.reader.model

/**
 * Exact reading position inside a chapter for continuous-scroll viewers.
 *
 * [pageIndex] is the index of the anchor page within the chapter, and [fraction] is how many page
 * heights the anchor page is scrolled above the top of the viewport. A fraction of 0 means the top
 * of the page is aligned with the top of the viewport, 0.5 means half of the page is above the
 * viewport, and negative/values above 1 cover the case where the viewport is above/below the
 * chapter's own pages (for example while a chapter transition or a neighboring chapter's page is
 * at the top of the screen).
 */
data class ReaderPosition(
    val chapterId: Long,
    val pageIndex: Int,
    val fraction: Float,
) {
    fun serialize(): String = "$chapterId:$pageIndex:$fraction"

    companion object {
        fun parse(value: String?): ReaderPosition? {
            if (value.isNullOrBlank()) return null
            val parts = value.split(':')
            if (parts.size != 3) return null
            val chapterId = parts[0].toLongOrNull() ?: return null
            val pageIndex = parts[1].toIntOrNull() ?: return null
            val fraction = parts[2].toFloatOrNull() ?: return null
            if (pageIndex < 0 || !fraction.isFinite()) return null
            return ReaderPosition(chapterId, pageIndex, fraction)
        }
    }
}
