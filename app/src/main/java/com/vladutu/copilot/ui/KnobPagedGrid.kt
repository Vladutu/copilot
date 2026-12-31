package com.vladutu.copilot.ui

import androidx.compose.foundation.gestures.BringIntoViewSpec
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.vladutu.copilot.ui.lists.DotStrip
import com.vladutu.copilot.ui.lists.PageIndicator
import com.vladutu.copilot.ui.theme.LayoutMode
import com.vladutu.copilot.ui.theme.LocalLayoutMode
import com.vladutu.copilot.ui.theme.LocalPageSizes
import com.vladutu.copilot.ui.theme.PageSizeDefaults
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.first
import kotlin.math.abs

/**
 * One caller-owned extra knob stop after the last tile of the last page — Home's Like
 * heart, which renders inside the [KnobPagedGrid.bottom] slot (the now-playing strip),
 * not as a tile. The dot strip shows it as the trailing heart (see [DotStrip]).
 *
 * Data class on purpose: callers construct it inline on every recomposition, and it
 * keys the grid's focus effect — value equality keeps that effect from relaunching.
 */
data class TrailingStop(
    val focusRequester: FocusRequester,
    val heartFilled: Boolean,
)

private const val FOCUS_ATTEMPTS = 5

/**
 * Stops the pager from scrolling itself when a tile gains focus. Tiles are only focused
 * on the settled page, where they are already fully visible, yet the default spec can
 * react to a sub-pixel offset by scrolling a whole page away from the focused tile.
 */
private val NoBringIntoView = object : BringIntoViewSpec {
    override fun calculateScrollDistance(offset: Float, size: Float, containerSize: Float) = 0f
}

/**
 * Shared paged tile rail driven by the BMW knob. Extracted from SavedListScreen so
 * every screen inherits the same already-debugged focus behavior:
 *
 *  - `focusedStop` is the single source of truth; a LaunchedEffect pushes focus to
 *    the matching FocusRequester.
 *  - DPAD Left/Right are ALWAYS consumed (clamped at the ends). Returning false would
 *    hand the event to Compose's default directional focus search, which moves focus
 *    independently of our state — the two desync and the knob appears to jump around.
 *  - Page edges: last stop + right → next page first stop; first stop + left →
 *    previous page last stop. Stale positions after deletions are clamped.
 *
 * The rail is a single horizontal row of [pageSize] big tiles (redesign-spec §2b); in
 * portrait mode (LocalLayoutMode) the same page folds into rows of
 * [PageSizeDefaults.PORTRAIT_COLUMNS], with [pageSize] rounded down to a column multiple
 * so every page fills its grid, top-left to bottom-right. Slot order — and with
 * it every stop, dot and focus index — stays reading order in both modes, so
 * [KnobGridNav] never knows about columns.
 * [tile] receives the item and, when its page is the settled one, [stopsPerItem]
 * FocusRequesters in item-major knob order (all stops of item N before item N+1).
 * On non-settled pages it receives null and must not attach requesters.
 *
 * [onRangeChange] reports the visible 1-based item range (e.g. "1–5 / 24") whenever the
 * page or the list changes, so the caller's header can show a position count without
 * KnobPagedGrid owning the header.
 *
 * Bottom dot strip: a list that fits on a single page gets one dot per item with the
 * pill tracking the focused item (same feel as Home); anything longer gets one dot
 * per page, the pill moving on page flips. [perItemDots] forces the per-item strip
 * even across pages — for fixed menus (Home, Music) that stay small enough to dot each
 * entry, as opposed to unbounded saved lists.
 *
 * [trailingStop] adds one caller-owned stop after the last tile (Home's heart); its dot
 * renders as the trailing heart. [bottom] renders below the dots but INSIDE the grid's
 * key-handler scope — required for any content hosting the trailing stop's focus target,
 * otherwise a twist while it is focused would fall through to Compose's default focus
 * search instead of [KnobGridNav]. [horizontalPadding] insets the tile row (Home passes
 * 0 to stay flush inside its own screen padding).
 */
@Composable
fun <T> KnobPagedGrid(
    items: List<T>,
    resetKey: Any?,
    modifier: Modifier = Modifier,
    stopsPerItem: Int = 1,
    pageSize: Int = LocalPageSizes.current.listTiles,
    perItemDots: Boolean = false,
    trailingStop: TrailingStop? = null,
    horizontalPadding: Dp = 32.dp,
    bottom: (@Composable () -> Unit)? = null,
    onRangeChange: ((String) -> Unit)? = null,
    tile: @Composable (item: T, focusRequesters: List<FocusRequester>?) -> Unit,
) {
    // Portrait pages must fill their grid exactly: an odd tiles-per-page would leave the
    // last slot of EVERY page empty — reads as "cut off" mid-page with more pages still
    // to come — so the setting rounds down to a multiple of the column count. Everything
    // below (nav, focus, ranges, dots) works off this effective size, never the raw one.
    val layoutMode = LocalLayoutMode.current
    val pageTiles = if (layoutMode == LayoutMode.PORTRAIT) {
        (pageSize / PageSizeDefaults.PORTRAIT_COLUMNS * PageSizeDefaults.PORTRAIT_COLUMNS)
            .coerceAtLeast(PageSizeDefaults.PORTRAIT_COLUMNS)
    } else {
        pageSize
    }
    val nav = remember(items.size, pageTiles, stopsPerItem, trailingStop != null) {
        KnobGridNav(items.size, pageTiles, stopsPerItem, hasTrailingStop = trailingStop != null)
    }
    val pagerState = rememberPagerState(pageCount = { nav.pageCount })
    val tileFocus = remember(pageTiles, stopsPerItem) { List(pageTiles * stopsPerItem) { FocusRequester() } }

    // Single source of truth: the knob's page + stop. We drive the pager and the focus
    // FROM this state and never read pagerState.currentPage back into our logic. During a
    // page animation currentPage flips at the halfway point while the old focusedStop is
    // still in place, so a fast second twist used to compute a bogus same-page move and
    // then the settled-page refocus effect would yank focus back to the old page — the
    // "goes to the 2nd page then bounces back to the 1st on fast rotation" bug.
    var pos by remember { mutableStateOf(KnobPos(0, 0)) }

    // resetKey change (top item changed / new list) → land back on page 0, stop 0.
    LaunchedEffect(resetKey) { pos = KnobPos(0, 0) }

    // Nav inputs changed (deletion, page-size setting, trailing stop gone with the
    // song) → repair a now-stale position onto a valid stop.
    LaunchedEffect(nav) { pos = nav.clamp(pos) }

    // A finger swipe moves the pager without going through the knob, so mirror the
    // settled page back into our state — otherwise the dots, range and focus stay on
    // the old page. ONLY for real drags though: a knob-driven settle can also disagree
    // with pos.page — a fast right+left twist at a page edge lets the abandoned scroll
    // cross the finish line before its cancel lands — and mirroring that would overwrite
    // the second twist, dumping focus on the wrong page's last stop. So a drag arms the
    // mirror, the settle consumes it, and knob input disarms it (the knob is authoritative
    // the moment it speaks).
    val dragged by pagerState.interactionSource.collectIsDraggedAsState()
    var dragPending by remember { mutableStateOf(false) }
    LaunchedEffect(dragged) { if (dragged) dragPending = true }
    LaunchedEffect(pagerState.settledPage) {
        if (dragPending && pagerState.settledPage != pos.page) {
            pos = nav.clamp(pos.copy(page = pagerState.settledPage))
        }
        dragPending = false
    }

    // Drive the pager from our page. Relaunching on a page change cancels any in-flight
    // scroll, so a rapid burst of twists just animates to the latest target page once.
    // Then keep watching: anything else that scrolls the pager can leave it resting off
    // our page, and with pos.page unchanged nothing would bring it back — the selection
    // would sit on an invisible page while the knob seems dead.
    LaunchedEffect(pos.page, nav.pageCount) {
        if (nav.pageCount == 0) return@LaunchedEffect
        val page = pos.page.coerceIn(0, nav.pageCount - 1)
        while (true) {
            try {
                pagerState.animateScrollToPage(page)
            } catch (e: CancellationException) {
                // Another scroll took the pager over: carry on watching, unless it is
                // this effect itself that was cancelled.
                currentCoroutineContext().ensureActive()
            }
            withFrameNanos { } // at most one attempt per frame
            snapshotFlow {
                !dragPending && !pagerState.isScrollInProgress &&
                    (pagerState.currentPage != page ||
                        abs(pagerState.currentPageOffsetFraction) > 0.001f)
            }.first { strayed -> strayed }
        }
    }

    // Focus follows our stop, but only once the pager has actually settled on our page:
    // requesters are attached only to the settled page's tiles (see below), so requesting
    // while a scroll is still animating would target the old page and drag focus backward.
    // getOrNull: a stale trailing-stop position can exceed the tile requesters for one
    // frame until the clamp effect above runs — skip rather than crash.
    LaunchedEffect(pos, pagerState.settledPage, trailingStop) {
        if (items.isNotEmpty() && pagerState.settledPage == pos.page) {
            val target =
                if (nav.isTrailingStop(pos)) trailingStop?.focusRequester
                else tileFocus.getOrNull(pos.stop)
            // The settled page's tiles can get their requesters a frame after this effect
            // runs; a request before that is refused, so try again on the next frames.
            // Bounded because in touch mode tiles refuse focus for good.
            if (target != null) {
                for (attempt in 1..FOCUS_ATTEMPTS) {
                    if (target.requestFocus(FocusDirection.Enter)) break
                    withFrameNanos { }
                }
            }
        }
    }

    // Report the visible item range for the caller's header count.
    LaunchedEffect(pos.page, items.size, pageTiles) {
        if (onRangeChange != null && items.isNotEmpty()) {
            val start = pos.page * pageTiles + 1
            val end = minOf((pos.page + 1) * pageTiles, items.size)
            onRangeChange("$start–$end / ${items.size}")
        }
    }

    val keyHandler = Modifier.onPreviewKeyEvent { event ->
        if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
        when (event.key) {
            Key.DirectionRight -> { dragPending = false; pos = nav.next(nav.clamp(pos)); true }
            Key.DirectionLeft -> { dragPending = false; pos = nav.prev(nav.clamp(pos)); true }
            else -> false
        }
    }

    // Key handling sits on the root Column, not the pager, so the [bottom] slot (and
    // the trailing stop focused inside it) stays within the interception scope.
    Column(modifier = modifier.then(keyHandler)) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f).fillMaxWidth(),
            bringIntoViewSpec = NoBringIntoView,
        ) { page ->
            val start = page * pageTiles
            val pageItems = items.subList(start, minOf(start + pageTiles, items.size))
            // Landscape: the classic rail — one row of pageTiles weighted tiles (rows = 1
            // makes the Column wrapper lay out exactly as the bare Row did). Portrait:
            // the same slots wrap into PORTRAIT_COLUMNS-wide rows; a short last row (only
            // the list's final page, since pageTiles is a column multiple) keeps its empty
            // weighted boxes so tiles hold a uniform width.
            val cols = if (layoutMode == LayoutMode.PORTRAIT) {
                PageSizeDefaults.PORTRAIT_COLUMNS
            } else {
                pageTiles
            }
            val rows = pageTiles / cols
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = horizontalPadding),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                for (r in 0 until rows) {
                    Row(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                    ) {
                        for (c in 0 until cols) {
                            val i = r * cols + c
                            Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                if (i < pageItems.size) {
                                    val requesters = if (page == pagerState.settledPage) {
                                        List(stopsPerItem) { s -> tileFocus[i * stopsPerItem + s] }
                                    } else null
                                    tile(pageItems[i], requesters)
                                }
                            }
                        }
                    }
                }
            }
        }
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            contentAlignment = Alignment.Center,
        ) {
            val dotCount = items.size + if (trailingStop != null) 1 else 0
            if (dotCount >= 2 && (perItemDots || items.size <= pageTiles)) {
                // Focus moving between two stops of the same item (Discover's name + play
                // zones) keeps the pill on that item's dot. The trailing stop owns the
                // last dot, drawn as the heart.
                DotStrip(
                    count = dotCount,
                    current = if (nav.isTrailingStop(pos)) items.size
                    else nav.itemIndexOf(pos.page, pos.stop).coerceAtMost(items.size - 1),
                    heartAtLast = trailingStop != null,
                    heartFilled = trailingStop?.heartFilled ?: false,
                )
            } else {
                PageIndicator(pageCount = nav.pageCount, currentPage = pos.page)
            }
        }
        bottom?.invoke()
    }
}
