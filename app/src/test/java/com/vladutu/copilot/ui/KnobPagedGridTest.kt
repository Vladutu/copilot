package com.vladutu.copilot.ui

import android.os.Looper
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.input.InputModeManager
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeLeft
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import kotlin.random.Random

/**
 * Drives the real grid with knob twists on a hand-stepped clock, so twists can land in
 * the middle of page animations. The screen size matters: the pager only misbehaves for
 * tile widths that don't divide the page evenly.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w1280dp-h480dp-land-mdpi")
class KnobPagedGridTest {

    @get:Rule val rule = createAndroidComposeRule<ComponentActivity>()

    @Test fun `selection stays on screen when twisting back and forth over a page edge`() {
        showGrid(itemCount = 8, pageSize = 6)
        repeat(5) { twist(RIGHT, thenMs = 48) } // last tile of page 1

        twist(RIGHT, thenMs = 176)
        twist(RIGHT, thenMs = 224)
        twist(LEFT, thenMs = 288)
        twist(RIGHT, thenMs = 160)

        assertSelected(7)
        twist(LEFT, thenMs = 0)
        assertSelected(6)
    }

    @Test fun `selection follows random fast twisting`() {
        showGrid(itemCount = 23, pageSize = 6)
        var expected = 0
        val random = Random(1)
        repeat(150) {
            repeat(random.nextInt(2, 12)) {
                val right = random.nextInt(100) < 60
                twist(if (right) RIGHT else LEFT, thenMs = random.nextInt(0, 25) * 16L)
                expected = (expected + if (right) 1 else -1).coerceIn(0, 22)
            }
            assertSelected(expected)
        }
    }

    @Test fun `finger swipe turns the page and the knob carries on from there`() {
        showGrid(itemCount = 23, pageSize = 6)

        rule.onRoot().performTouchInput { swipeLeft() }
        assertSelected(6)

        twist(RIGHT, thenMs = 0)
        assertSelected(7)
    }

    private fun showGrid(itemCount: Int, pageSize: Int) {
        lateinit var inputMode: InputModeManager
        rule.setContent {
            inputMode = LocalInputModeManager.current
            KnobPagedGrid(
                items = List(itemCount) { "Item $it" },
                resetKey = Unit,
                pageSize = pageSize,
                modifier = Modifier.fillMaxSize(),
            ) { label, requesters ->
                MediaRowTile(label = label, onClick = {}, focusRequester = requesters?.get(0))
            }
        }
        rule.waitForIdle()
        // Tiles only take focus outside touch mode, as with the knob in the car.
        rule.runOnUiThread { inputMode.requestInputMode(InputMode.Keyboard) }
        rule.waitForIdle()
        rule.mainClock.autoAdvance = false
        settle()
        assertSelected(0)
    }

    private fun twist(keyCode: Int, thenMs: Long) {
        rule.runOnUiThread {
            val root = rule.activity.window.decorView
            root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_DOWN, keyCode))
            root.dispatchKeyEvent(KeyEvent(KeyEvent.ACTION_UP, keyCode))
            Snapshot.sendApplyNotifications()
        }
        shadowOf(Looper.getMainLooper()).idle()
        if (thenMs > 0) rule.mainClock.advanceTimeBy(thenMs)
    }

    private fun settle() = rule.mainClock.advanceTimeBy(1500)

    private fun assertSelected(item: Int) {
        settle()
        rule.onNodeWithText("Item $item").assertIsFocused().assertIsDisplayed()
    }

    private companion object {
        const val LEFT = KeyEvent.KEYCODE_DPAD_LEFT
        const val RIGHT = KeyEvent.KEYCODE_DPAD_RIGHT
    }
}
