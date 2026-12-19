package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.isRoot
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.printToString
import androidx.compose.ui.test.swipeUp
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class HistoLabResponsiveUiTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun clearPrefs() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.getSharedPreferences("histolab_local_progress", Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    private fun scrollToTag(tag: String) {
        composeRule.waitForIdle()
        repeat(8) {
            val nodes = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
            if (nodes.isNotEmpty() && runCatching { composeRule.onNodeWithTag(tag).assertIsDisplayed() }.isSuccess) {
                return
            }
            composeRule.onNode(isRoot()).performTouchInput {
                swipeUp(
                    startY = height * 0.72f,
                    endY = height * 0.22f,
                    durationMillis = 250
                )
            }
            composeRule.waitForIdle()
        }
    }

    private fun waitForTagAndClick(tag: String) {
        scrollToTag(tag)
        val found = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
        assertTrue(
            "Tag '$tag' not found. Root tree:\n${composeRule.onNode(isRoot()).printToString()}",
            found.isNotEmpty()
        )
        composeRule.onNodeWithTag(tag).performClick()
        composeRule.waitForIdle()
    }

    private fun assertExitFullscreenVisible() {
        val node = composeRule.onNodeWithTag("scope_exit_fullscreen_btn")
        val bounds = node.getBoundsInRoot()
        val rootBounds = composeRule.onNode(isRoot()).getBoundsInRoot()
        try {
            node.assertIsDisplayed()
        } catch (e: AssertionError) {
            throw AssertionError(
                "Exit fullscreen not displayed. btnBounds=$bounds, rootBounds=$rootBounds, tree=${node.printToString()}",
                e
            )
        }
    }

    @Test
    @Config(qualifiers = "w412dp-h915dp-xxhdpi")
    fun `standard phone navigates all screens, switches language, and runs core flows`() {
        // Home rendered in EN
        composeRule.onNodeWithTag("hero_start_learning_btn").assertIsDisplayed()

        // Switch EN -> UZ and verify live update across nav and hero CTA
        composeRule.onNodeWithTag("lang_btn_uz").performClick()
        assertTrue(
            composeRule.onAllNodesWithText("Oʻrganish", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
        composeRule.onNodeWithTag("lang_btn_en").performClick()

        // Learn search & open topic detail
        composeRule.onNodeWithTag("nav_learn").performClick()
        composeRule.onNodeWithTag("learn_search_input").performTextInput("epithel")
        composeRule.onNodeWithTag("topic_card_epithelial").performClick()

        // Topic detail buttons & back
        composeRule.onNodeWithTag("topic_mark_complete_btn").performScrollTo().performClick()
        composeRule.onNodeWithTag("top_back_button").performClick()

        // Microscope controls & fullscreen toggle
        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_zoom_in")
        waitForTagAndClick("scope_zoom_out")
        waitForTagAndClick("scope_toggle_annotations")
        waitForTagAndClick("scope_toggle_reticle")
        waitForTagAndClick("scope_reset")
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()

        // Practice hub: Identify -> Label -> Quiz
        composeRule.onNodeWithTag("nav_practice").performClick()
        waitForTagAndClick("identify_opt_0")
        scrollToTag("identify_next_btn")
        composeRule.onNodeWithTag("identify_next_btn").assertIsDisplayed()

        composeRule.onNodeWithTag("practice_tab_label").performClick()
        waitForTagAndClick("label_pin_1")
        waitForTagAndClick("label_option_0")
        waitForTagAndClick("label_submit_btn")

        composeRule.onNodeWithTag("practice_tab_quiz").performClick()
        waitForTagAndClick("quiz_start_btn")
        waitForTagAndClick("quiz_option_0")
        scrollToTag("quiz_next_btn")
        composeRule.onNodeWithTag("quiz_next_btn").assertIsDisplayed()

        // Progress screen & reset confirmation dialog
        composeRule.onNodeWithTag("nav_progress").performClick()
        waitForTagAndClick("reset_progress_btn")
        composeRule.onNodeWithTag("confirm_reset_progress_btn").assertIsDisplayed().performClick()
    }

    @Test
    @Config(qualifiers = "w320dp-h568dp-xxhdpi")
    fun `compact phone renders all destinations in UZ without crash`() {
        composeRule.onNodeWithTag("lang_btn_uz").performClick()
        composeRule.onNodeWithTag("hero_start_learning_btn").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_learn").performClick()
        composeRule.onNodeWithTag("topic_card_epithelial").performClick()
        composeRule.onNodeWithTag("topic_open_microscope_btn").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("topic_mark_complete_btn").performScrollTo().assertIsDisplayed()

        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()

        composeRule.onNodeWithTag("nav_practice").performClick()
        composeRule.onNodeWithTag("practice_tab_label").performClick()
        composeRule.onNodeWithTag("practice_tab_quiz").performClick()

        composeRule.onNodeWithTag("nav_progress").performClick()
        composeRule.waitForIdle()
        assertTrue(
            composeRule.onAllNodesWithText("Mening natijalarim", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
    }

    @Test
    @Config(qualifiers = "w800dp-h360dp-xxhdpi")
    fun `landscape phone uses navigation rail and opens fullscreen microscope`() {
        composeRule.onNodeWithTag("nav_microscope").assertIsDisplayed().performClick()
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()
        composeRule.onNodeWithTag("nav_progress").performScrollTo().performClick()
        composeRule.waitForIdle()
    }

    @Test
    @Config(qualifiers = "w960dp-h600dp-xhdpi")
    fun `tablet layout renders home, drawer, microscope, and practice without crash`() {
        composeRule.onNodeWithTag("top_menu_button").performClick()
        composeRule.onNodeWithText("Identify the Tissue").assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("identify_diff_beginner").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_zoom_in")
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()
    }
}
