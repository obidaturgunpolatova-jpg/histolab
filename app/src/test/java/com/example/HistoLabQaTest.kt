package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.data.ProgressRepository
import com.example.data.QuizBankPart2
import com.example.data.SpecimenCatalog
import com.example.data.TopicLibraryDataPart2
import com.example.model.AppDestination
import com.example.model.AppLanguage
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.PracticeTab
import com.example.model.ProgressState
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import com.example.viewmodel.HistoLabViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class HistoLabQaTest {

    private lateinit var app: Application

    @Before
    fun setup() {
        app = ApplicationProvider.getApplicationContext()
        app.getSharedPreferences("histolab_local_progress", Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    private fun assertNoCyrillic(value: String, label: String) {
        val cyrillic = value.filter { it in '\u0400'..'\u04FF' }
        assertTrue("Unexpected Cyrillic characters '$cyrillic' in $label: $value", cyrillic.isEmpty())
    }

    private fun assertValidBilingual(en: String, uz: String, label: String) {
        assertTrue("Blank EN text in $label", en.isNotBlank())
        assertTrue("Blank UZ text in $label", uz.isNotBlank())
        assertNoCyrillic(en, "$label.en")
        assertNoCyrillic(uz, "$label.uz")
    }

    @Test
    fun `catalog covers all 8 histology categories with valid bilingual content`() {
        assertEquals(8, HistologyCategory.entries.size)
        assertEquals(8, TopicLibraryDataPart2.allTopics.size)
        assertEquals(8, SpecimenCatalog.specimens.size)
        assertEquals(8, ExerciseCatalog.labelExercises.size)

        val specimenIds = SpecimenCatalog.specimens.map { it.id }.toSet()
        assertEquals("Specimen IDs must be unique", SpecimenCatalog.specimens.size, specimenIds.size)

        HistologyCategory.entries.forEach { cat ->
            assertValidBilingual(cat.title.en, cat.title.uz, "category.${cat.id}.title")
            assertValidBilingual(cat.shortSummary.en, cat.shortSummary.uz, "category.${cat.id}.summary")
            val topic = TopicLibraryDataPart2.allTopics.find { it.category == cat }
            assertNotNull("Missing topic for ${cat.id}", topic)
            topic!!
            assertTrue(
                "Primary specimen missing for ${cat.id}: ${topic.primarySpecimenId}",
                topic.primarySpecimenId in specimenIds
            )
            assertValidBilingual(topic.introduction.en, topic.introduction.uz, "topic.${cat.id}.intro")
            assertTrue("Classification empty for ${cat.id}", topic.classification.isNotEmpty())
            assertTrue("Characteristics empty for ${cat.id}", topic.characteristics.isNotEmpty())
            assertTrue("Cell types empty for ${cat.id}", topic.mainCellTypes.isNotEmpty())
            assertTrue("Structures empty for ${cat.id}", topic.importantStructures.isNotEmpty())
            assertTrue("Functions empty for ${cat.id}", topic.functions.isNotEmpty())
            assertTrue("Tips empty for ${cat.id}", topic.identificationTips.isNotEmpty())
            assertTrue("Quick check must have 3-4 options", topic.quickCheck.options.size in 3..4)
            assertTrue(
                "Quick check correctIndex out of range for ${cat.id}",
                topic.quickCheck.correctIndex in topic.quickCheck.options.indices
            )
            assertValidBilingual(topic.quickCheck.prompt.en, topic.quickCheck.prompt.uz, "qc.${cat.id}.prompt")
            assertValidBilingual(
                topic.quickCheck.explanation.en,
                topic.quickCheck.explanation.uz,
                "qc.${cat.id}.explanation"
            )
            topic.quickCheck.options.forEachIndexed { idx, opt ->
                assertValidBilingual(opt.en, opt.uz, "qc.${cat.id}.opt$idx")
            }
        }
    }

    @Test
    fun `specimens and annotations have valid normalized coordinates and unique ids`() {
        SpecimenCatalog.specimens.forEach { spec ->
            assertValidBilingual(spec.title.en, spec.title.uz, "spec.${spec.id}.title")
            assertValidBilingual(spec.stain.en, spec.stain.uz, "spec.${spec.id}.stain")
            assertValidBilingual(spec.description.en, spec.description.uz, "spec.${spec.id}.desc")
            assertValidBilingual(spec.sourceAttribution.en, spec.sourceAttribution.uz, "spec.${spec.id}.src")
            assertTrue("Specimen ${spec.id} must have at least 4 annotations", spec.annotations.size >= 4)

            val pinIds = spec.annotations.map { it.id }.toSet()
            val pinNums = spec.annotations.map { it.number }.toSet()
            assertEquals("Duplicate pin IDs in ${spec.id}", spec.annotations.size, pinIds.size)
            assertEquals("Duplicate pin numbers in ${spec.id}", spec.annotations.size, pinNums.size)

            spec.annotations.forEach { pin ->
                assertTrue("xFraction out of range for ${pin.id}: ${pin.xFraction}", pin.xFraction in 0f..1f)
                assertTrue("yFraction out of range for ${pin.id}: ${pin.yFraction}", pin.yFraction in 0f..1f)
                assertValidBilingual(pin.label.en, pin.label.uz, "pin.${pin.id}.label")
                assertValidBilingual(pin.description.en, pin.description.uz, "pin.${pin.id}.desc")
            }
        }
    }

    @Test
    fun `quiz bank has 40 valid questions balanced across all 8 categories`() {
        val questions = QuizBankPart2.allQuestions
        assertEquals(40, questions.size)
        val ids = questions.map { it.id }.toSet()
        assertEquals("Quiz IDs must be unique", questions.size, ids.size)

        HistologyCategory.entries.forEach { cat ->
            val count = questions.count { it.category == cat }
            assertEquals("Expected 5 quiz questions for ${cat.id}", 5, count)
        }

        questions.forEach { q ->
            assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
            assertTrue("correctIndex invalid for ${q.id}", q.correctIndex in 0..3)
            assertValidBilingual(q.prompt.en, q.prompt.uz, "quiz.${q.id}.prompt")
            assertValidBilingual(q.explanation.en, q.explanation.uz, "quiz.${q.id}.explanation")
            q.options.forEachIndexed { idx, opt ->
                assertValidBilingual(opt.en, opt.uz, "quiz.${q.id}.opt$idx")
            }
        }
    }

    @Test
    fun `identify and label exercises cover all difficulties and valid specimens`() {
        val specimenIds = SpecimenCatalog.specimens.map { it.id }.toSet()
        val difficulties = ExerciseCatalog.identifyExercises.map { it.difficulty }.toSet()
        assertEquals(Difficulty.entries.toSet(), difficulties)

        ExerciseCatalog.identifyExercises.forEach { ex ->
            assertTrue("Invalid specimenId ${ex.specimenId}", ex.specimenId in specimenIds)
            assertEquals("Identify ${ex.id} must have 4 options", 4, ex.options.size)
            assertTrue("correctIndex invalid for ${ex.id}", ex.correctIndex in 0..3)
            assertValidBilingual(ex.prompt.en, ex.prompt.uz, "identify.${ex.id}.prompt")
            assertValidBilingual(ex.explanation.en, ex.explanation.uz, "identify.${ex.id}.exp")
            ex.options.forEachIndexed { idx, opt ->
                assertValidBilingual(opt.en, opt.uz, "identify.${ex.id}.opt$idx")
            }
        }

        ExerciseCatalog.labelExercises.forEach { ex ->
            assertTrue("Invalid specimenId ${ex.specimenId}", ex.specimenId in specimenIds)
            assertTrue("Label ${ex.id} targets empty", ex.targets.isNotEmpty())
            assertValidBilingual(ex.title.en, ex.title.uz, "label.${ex.id}.title")
            assertValidBilingual(ex.instruction.en, ex.instruction.uz, "label.${ex.id}.inst")
            ex.targets.forEach { target ->
                assertValidBilingual(target.correctOption.en, target.correctOption.uz, "label.${ex.id}.${target.pinId}")
            }
        }
    }

    @Test
    fun `ui strings contain no Cyrillic characters and no blanks in key labels`() {
        val en = BilingualStrings.of(AppLanguage.EN)
        val uz = BilingualStrings.of(AppLanguage.UZ)
        assertValidBilingual(en.navHome, uz.navHome, "navHome")
        assertValidBilingual(en.navLearn, uz.navLearn, "navLearn")
        assertValidBilingual(en.navScope, uz.navScope, "navScope")
        assertValidBilingual(en.navPractice, uz.navPractice, "navPractice")
        assertValidBilingual(en.navProgress, uz.navProgress, "navProgress")
        assertValidBilingual(en.zoomLabel, uz.zoomLabel, "zoomLabel")
        assertValidBilingual(en.zoomInLabel, uz.zoomInLabel, "zoomInLabel")
        assertValidBilingual(en.zoomOutLabel, uz.zoomOutLabel, "zoomOutLabel")
        assertValidBilingual(en.closeLabel, uz.closeLabel, "closeLabel")
        assertValidBilingual(en.topicFilterLabel, uz.topicFilterLabel, "topicFilterLabel")
        assertValidBilingual(en.difficultyFilterLabel, uz.difficultyFilterLabel, "difficultyFilterLabel")
    }

    @Test
    fun `progress repository round-trips data, recovers from corrupt json, and clears`() {
        val repo = ProgressRepository(app)
        val initial = repo.load()
        assertTrue(initial.completedTopicIds.isEmpty())

        val state = ProgressState(
            completedTopicIds = setOf("epithelial", "blood"),
            completedIdentifyIds = setOf("id_ep"),
            completedLabelIds = setOf("lbl_spec_epithelium"),
            quizHistory = listOf(QuizResultRecord("epithelial", 4, 5, 1700000000000L)),
            totalQuestionsAnswered = 5,
            totalCorrectAnswers = 4,
            recentItems = listOf(RecentStudyItem("epithelial", "topic", 1700000000000L))
        )
        repo.save(state)
        val loaded = repo.load()
        assertEquals(state, loaded)

        // Corrupt JSON recovery
        app.getSharedPreferences("histolab_local_progress", Context.MODE_PRIVATE)
            .edit().putString("quiz_history", "{not-valid-json").commit()
        val recovered = repo.load()
        assertEquals(ProgressState(), recovered)

        repo.save(state)
        repo.clear()
        assertEquals(ProgressState(), repo.load())
    }

    @Test
    fun `viewmodel navigation, back stack, language toggle, and quiz lifecycle`() {
        val vm = HistoLabViewModel(app)
        assertEquals(AppLanguage.EN, vm.uiState.value.language)
        vm.toggleLanguage()
        assertEquals(AppLanguage.UZ, vm.uiState.value.language)
        vm.setLanguage(AppLanguage.EN)
        assertEquals(AppLanguage.EN, vm.uiState.value.language)

        // Opening topic from PROGRESS and going back returns to PROGRESS
        vm.navigateTo(AppDestination.PROGRESS)
        vm.openTopic(HistologyCategory.NERVOUS)
        assertEquals(AppDestination.TOPIC_DETAIL, vm.uiState.value.destination)
        vm.navigateBack()
        assertEquals(AppDestination.PROGRESS, vm.uiState.value.destination)

        // Opening topic then jumping to microscope then going back to topic doesn't loop
        vm.navigateTo(AppDestination.LEARN)
        vm.openTopic(HistologyCategory.EPITHELIAL)
        vm.openSpecimen("spec_epithelium")
        assertEquals(AppDestination.MICROSCOPE, vm.uiState.value.destination)
        vm.navigateBack()
        assertEquals(AppDestination.HOME, vm.uiState.value.destination)

        // Topic completion toggle
        vm.toggleTopicCompleted("epithelial")
        assertTrue("epithelial" in vm.uiState.value.progress.completedTopicIds)
        vm.toggleTopicCompleted("epithelial")
        assertFalse("epithelial" in vm.uiState.value.progress.completedTopicIds)

        // Out-of-bounds answer guard when quiz isn't started
        vm.answerQuizQuestion(0)
        assertEquals(0, vm.uiState.value.progress.totalQuestionsAnswered)

        // Full quiz run for one category (5 questions)
        vm.setQuizCategoryFilter(HistologyCategory.BLOOD)
        vm.startQuiz()
        val questions = vm.uiState.value.quizQuestions
        assertEquals(5, questions.size)
        assertTrue(vm.uiState.value.quizActive)

        questions.forEachIndexed { idx, q ->
            val choice = if (idx < 3) q.correctIndex else (q.correctIndex + 1) % 4
            vm.answerQuizQuestion(choice)
            // Double-tap should be ignored
            vm.answerQuizQuestion((choice + 1) % 4)
            assertEquals(choice, vm.uiState.value.quizSelectedOption)
            vm.nextQuizQuestion()
        }

        assertFalse(vm.uiState.value.quizActive)
        assertTrue(vm.uiState.value.quizFinished)
        assertEquals(3, vm.uiState.value.quizScore)
        assertEquals(5, vm.uiState.value.progress.totalQuestionsAnswered)
        assertEquals(3, vm.uiState.value.progress.totalCorrectAnswers)
        assertEquals(1, vm.uiState.value.progress.quizHistory.size)
        assertEquals("blood", vm.uiState.value.progress.quizHistory.first().categoryId)

        // Record practice items
        vm.recordIdentifyCompleted("id_ep")
        vm.recordLabelCompleted("lbl_spec_epithelium")
        assertTrue("id_ep" in vm.uiState.value.progress.completedIdentifyIds)
        assertTrue("lbl_spec_epithelium" in vm.uiState.value.progress.completedLabelIds)

        // Reset quiz back to setup
        vm.resetQuizToSetup()
        assertFalse(vm.uiState.value.quizActive)
        assertFalse(vm.uiState.value.quizFinished)
        assertEquals(0, vm.uiState.value.quizScore)
        assertNull(vm.uiState.value.quizSelectedOption)

        // Reset all progress
        vm.resetAllProgress()
        assertEquals(ProgressState(), vm.uiState.value.progress)
    }
}
