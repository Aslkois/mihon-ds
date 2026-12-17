package eu.kanade.tachiyomi.ui.reader.panel

import eu.kanade.tachiyomi.ui.reader.model.InsertPage
import eu.kanade.tachiyomi.ui.reader.model.ReaderPage

fun ReaderPage.panelPageKey(
    renderVariant: PanelPageRenderVariant = PanelPageRenderVariant.FULL,
): PanelPageKey {
    val chapter = runCatching { chapter.chapter }.getOrNull()
    return PanelPageKey(
        chapterId = chapter?.id?.takeUnless { it == -1L },
        chapterUrl = chapter?.url.orEmpty(),
        chapterName = chapter?.name.orEmpty(),
        pageIndex = index,
        imageUrl = imageUrl,
        pageUrl = url,
        isInsertPage = this is InsertPage,
        renderVariant = renderVariant,
    )
}

