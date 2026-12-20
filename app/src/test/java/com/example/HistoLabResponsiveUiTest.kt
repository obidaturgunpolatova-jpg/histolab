package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.hasTestTag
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
import androidx.compose.ui.test.swipeDown
import androidx.compose.ui.test.swipeLeft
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
        // First scroll down in small increments so LazyColumn items aren't skipped past
        repeat(10) {
            val nodes = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
            if (nodes.isNotEmpty() && runCatching { composeRule.onNodeWithTag(tag).assertIsDisplayed() }.isSuccess) {
                return
            }
            composeRule.onNode(isRoot()).performTouchInput {
                swipeUp(
                    startY = height * 0.68f,
                    endY = height * 0.42f,
                    durationMillis = 200
                )
            }
            composeRule.waitForIdle()
        }
        // Fallback: swipe back up toward top in case the target was above the viewport
        repeat(10) {
            val nodes = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
            if (nodes.isNotEmpty() && runCatching { composeRule.onNodeWithTag(tag).assertIsDisplayed() }.isSuccess) {
                return
            }
            composeRule.onNode(isRoot()).performTouchInput {
                swipeDown(
                    startY = height * 0.32f,
                    endY = height * 0.68f,
                    durationMillis = 200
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

    private fun clickPracticeChip(tag: String) {
        composeRule.waitForIdle()
        repeat(6) {
            val nodes = composeRule.onAllNodesWithTag(tag).fetchSemanticsNodes()
            if (nodes.isNotEmpty() && runCatching { composeRule.onNodeWithTag(tag).assertIsDisplayed() }.isSuccess) {
                composeRule.onNodeWithTag(tag).performClick()
                composeRule.waitForIdle()
                return
            }
            // Scroll the practice tab chip row horizontally
            val anyVisibleChip = composeRule.onAllNodes(hasTestTag("practice_tab_identify")).fetchSemanticsNodes()
            val swipeY = if (anyVisibleChip.isNotEmpty()) {
                anyVisibleChip.first().boundsInRoot.center.y
            } else {
                composeRule.onNode(isRoot()).getBoundsInRoot().top.value + 320f
            }
            composeRule.onNode(isRoot()).performTouchInput {
                swipeLeft(
                    startX = width * 0.85f,
                    endX = width * 0.15f,
                    durationMillis = 200
                )
            }
            composeRule.waitForIdle()
            @Suppress("UNUSED_VARIABLE")
            val unused = swipeY
        }
        composeRule.onNodeWithTag(tag).performScrollTo().performClick()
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
    fun `standard phone navigates all screens, switches EN UZ RU, dual modes, microscope, resources, and settings`() {
        // Home rendered in EN
        composeRule.onNodeWithTag("hero_start_learning_btn").assertIsDisplayed()

        // Switch EN -> UZ -> RU -> EN and verify live update
        composeRule.onNodeWithTag("lang_btn_uz").performClick()
        assertTrue(
            composeRule.onAllNodesWithText("Oʻrganish", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
        composeRule.onNodeWithTag("lang_btn_ru").performClick()
        assertTrue(
            composeRule.onAllNodesWithText("Обучение", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
        composeRule.onNodeWithTag("lang_btn_en").performClick()

        // Learn search & open topic detail with dual study modes
        composeRule.onNodeWithTag("nav_learn").performClick()
        composeRule.onNodeWithTag("learn_search_input").performTextInput("epithel")
        composeRule.onNodeWithTag("topic_card_epithelial").performClick()

        // Toggle Complete Study Material & back to Quick Review
        waitForTagAndClick("study_mode_complete_btn")
        composeRule.onNodeWithTag("study_mode_quick_btn").performScrollTo().performClick()
        composeRule.onNodeWithTag("topic_mark_complete_btn").performScrollTo().performClick()
        composeRule.onNodeWithTag("top_back_button").performClick()

        // Microscope objectives, optics toggle, ocular toggle, zoom, & fullscreen
        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_obj_x40")
        waitForTagAndClick("scope_optics_toggle")
        waitForTagAndClick("scope_toggle_ocular")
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

        clickPracticeChip("practice_tab_label")
        waitForTagAndClick("label_pin_1")
        waitForTagAndClick("label_option_0")
        waitForTagAndClick("label_submit_btn")

        clickPracticeChip("practice_tab_quiz")
        waitForTagAndClick("quiz_start_btn")
        waitForTagAndClick("quiz_option_0")
        scrollToTag("quiz_next_btn")
        composeRule.onNodeWithTag("quiz_next_btn").assertIsDisplayed()

        // Drawer -> Glossary search
        composeRule.onNodeWithTag("top_menu_button").performClick()
        composeRule.onNodeWithTag("drawer_glossary_item").assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("glossary_search_input").assertIsDisplayed().performTextInput("osteo")

        // Settings screen & language switch
        composeRule.onNodeWithTag("top_settings_button").performClick()
        composeRule.onNodeWithTag("settings_lang_ru").assertIsDisplayed().performClick()
        assertTrue(
            composeRule.onAllNodesWithText("Настройки", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        )
        composeRule.onNodeWithTag("settings_lang_en").performClick()
        composeRule.onNodeWithTag("top_back_button").performClick()

        // Progress screen & reset confirmation dialog
        composeRule.onNodeWithTag("nav_progress").performClick()
        waitForTagAndClick("reset_progress_btn")
        composeRule.onNodeWithTag("confirm_reset_progress_btn").assertIsDisplayed().performClick()
    }

    @Test
    @Config(qualifiers = "w320dp-h568dp-xxhdpi")
    fun `compact phone renders all destinations in RU without crash`() {
        composeRule.onNodeWithTag("lang_btn_ru").performClick()
        composeRule.onNodeWithTag("hero_start_learning_btn").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_learn").performClick()
        composeRule.onNodeWithTag("topic_card_epithelial").performClick()
        composeRule.onNodeWithTag("study_mode_complete_btn").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("topic_open_microscope_btn").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithTag("topic_mark_complete_btn").performScrollTo().assertIsDisplayed()

        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()

        composeRule.onNodeWithTag("nav_practice").performClick()
        scrollToTag("identify_opt_0")
        composeRule.onNodeWithTag("identify_opt_0").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_progress").performClick()
        composeRule.waitForIdle()
        assertTrue(
            composeRule.onAllNodesWithText("Прогресс", substring = true)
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
        composeRule.onNodeWithTag("drawer_settings_item").performScrollTo().assertIsDisplayed()
        composeRule.onNodeWithText("Identify the Tissue").assertIsDisplayed().performClick()
        composeRule.onNodeWithTag("identify_diff_beginner").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_microscope").performClick()
        waitForTagAndClick("scope_zoom_in")
        waitForTagAndClick("scope_fullscreen_btn")
        assertExitFullscreenVisible()
        composeRule.onNodeWithTag("scope_exit_fullscreen_btn").performClick()
    }
}
