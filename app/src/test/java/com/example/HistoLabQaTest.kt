package com.example

import android.app.Application
import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.data.ProgressRepository
import com.example.data.QuizBankPart2
import com.example.data.ResourcesData
import com.example.data.SpecimenCatalog
import com.example.data.TopicLibraryDataPart2
import com.example.data.UserSettings
import com.example.data.curriculum.CompleteChaptersPart2
import com.example.data.db.AchievementEntity
import com.example.data.db.BookmarkEntity
import com.example.data.db.DownloadedModuleEntity
import com.example.data.db.HistoLabDatabase
import com.example.data.db.MistakeRecordEntity
import com.example.data.db.PersonalNoteEntity
import com.example.model.AppDestination
import com.example.model.AppLanguage
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.ProgressState
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import com.example.model.ResourceTab
import com.example.model.StudyMode
import com.example.viewmodel.HistoLabViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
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

    private fun containsCyrillic(value: String): Boolean =
        value.any { it in '\u0400'..'\u04FF' }

    private fun assertNoCyrillic(value: String, label: String) {
        val cyrillic = value.filter { it in '\u0400'..'\u04FF' }
        assertTrue("Unexpected Cyrillic characters '$cyrillic' in $label: $value", cyrillic.isEmpty())
    }

    private fun assertValidTrilingual(
        en: String,
        uz: String,
        ru: String,
        label: String,
        requireCyrillicInRu: Boolean = true
    ) {
        assertTrue("Blank EN text in $label", en.isNotBlank())
        assertTrue("Blank UZ text in $label", uz.isNotBlank())
        assertTrue("Blank RU text in $label", ru.isNotBlank())
        assertNoCyrillic(en, "$label.en")
        assertNoCyrillic(uz, "$label.uz")
        if (requireCyrillicInRu) {
            assertTrue("Expected Cyrillic text in $label.ru: '$ru'", containsCyrillic(ru))
        }
    }

    private fun assertValidTrilingual(text: LocalizedText, label: String, requireCyrillicInRu: Boolean = true) {
        assertValidTrilingual(text.en, text.uz, text.ru, label, requireCyrillicInRu)
    }

    @Test
    fun `catalog covers all 11 histology pillars with valid trilingual quick review and complete chapters`() {
        assertEquals(11, HistologyCategory.entries.size)
        assertEquals(11, TopicLibraryDataPart2.allTopics.size)
        assertEquals(11, CompleteChaptersPart2.allChapters.size)
        assertEquals(16, SpecimenCatalog.specimens.size)
        assertEquals(16, ExerciseCatalog.labelExercises.size)

        val specimenIds = SpecimenCatalog.specimens.map { it.id }.toSet()
        assertEquals("Specimen IDs must be unique", SpecimenCatalog.specimens.size, specimenIds.size)

        HistologyCategory.entries.forEach { cat ->
            assertValidTrilingual(cat.title, "category.${cat.id}.title")
            assertValidTrilingual(cat.shortSummary, "category.${cat.id}.summary")

            val topic = TopicLibraryDataPart2.allTopics.find { it.category == cat }
            assertNotNull("Missing Quick Review topic for ${cat.id}", topic)
            topic!!
            assertTrue(
                "Primary specimen missing for ${cat.id}: ${topic.primarySpecimenId}",
                topic.primarySpecimenId in specimenIds
            )
            assertValidTrilingual(topic.introduction, "topic.${cat.id}.intro")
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
            assertValidTrilingual(topic.quickCheck.prompt, "qc.${cat.id}.prompt")
            assertValidTrilingual(topic.quickCheck.explanation, "qc.${cat.id}.explanation")
            topic.quickCheck.options.forEachIndexed { idx, opt ->
                assertValidTrilingual(opt, "qc.${cat.id}.opt$idx", requireCyrillicInRu = false)
            }

            // Complete Study Material chapter validation
            val chapter = CompleteChaptersPart2.allChapters[cat]
            assertNotNull("Missing Complete Chapter for ${cat.id}", chapter)
            chapter!!
            assertTrue("Chapter version blank for ${cat.id}", chapter.version.isNotBlank())
            assertTrue("Read minutes invalid for ${cat.id}", chapter.readMinutes > 0)
            assertValidTrilingual(chapter.embryology, "chapter.${cat.id}.embryology")
            assertTrue("Chapter sections empty for ${cat.id}", chapter.sections.size >= 2)
            chapter.sections.forEach { sec ->
                assertValidTrilingual(sec.heading, "chapter.${cat.id}.${sec.id}.heading")
                assertValidTrilingual(sec.body, "chapter.${cat.id}.${sec.id}.body")
            }
            val table = chapter.comparisonTable
            assertValidTrilingual(table.title, "chapter.${cat.id}.table.title")
            assertTrue("Comparison rows empty for ${cat.id}", table.rows.isNotEmpty())
            assertTrue("Clinical correlations empty for ${cat.id}", chapter.clinicalCorrelations.isNotEmpty())
            assertTrue("Pathology notes empty for ${cat.id}", chapter.pathologyNotes.isNotEmpty())
            assertTrue("Lab observations empty for ${cat.id}", chapter.labObservations.isNotEmpty())
            assertTrue("Exam questions empty for ${cat.id}", chapter.examQuestions.isNotEmpty())
            assertTrue("References empty for ${cat.id}", chapter.references.isNotEmpty())
        }
    }

    @Test
    fun `all 16 specimens have valid normalized coordinates, unique pins, and transparent attribution`() {
        SpecimenCatalog.specimens.forEach { spec ->
            assertValidTrilingual(spec.title, "spec.${spec.id}.title")
            assertValidTrilingual(spec.stain, "spec.${spec.id}.stain")
            assertValidTrilingual(spec.description, "spec.${spec.id}.desc")
            assertValidTrilingual(spec.sourceAttribution, "spec.${spec.id}.src")
            assertTrue("Specimen ${spec.id} must have at least 4 annotations", spec.annotations.size >= 4)

            val pinIds = spec.annotations.map { it.id }.toSet()
            val pinNums = spec.annotations.map { it.number }.toSet()
            assertEquals("Duplicate pin IDs in ${spec.id}", spec.annotations.size, pinIds.size)
            assertEquals("Duplicate pin numbers in ${spec.id}", spec.annotations.size, pinNums.size)

            spec.annotations.forEach { pin ->
                assertTrue("xFraction out of range for ${pin.id}: ${pin.xFraction}", pin.xFraction in 0f..1f)
                assertTrue("yFraction out of range for ${pin.id}: ${pin.yFraction}", pin.yFraction in 0f..1f)
                assertValidTrilingual(pin.label, "pin.${pin.id}.label")
                assertValidTrilingual(pin.description, "pin.${pin.id}.desc")
            }
        }
    }

    @Test
    fun `quiz bank has 49 valid trilingual questions covering all 11 categories`() {
        val questions = QuizBankPart2.allQuestions
        assertEquals(49, questions.size)
        val ids = questions.map { it.id }.toSet()
        assertEquals("Quiz IDs must be unique", questions.size, ids.size)
        val specimenIds = SpecimenCatalog.specimens.map { it.id }.toSet()

        HistologyCategory.entries.forEach { cat ->
            val count = questions.count { it.category == cat }
            assertTrue("Expected at least 1 quiz question for ${cat.id}, found $count", count >= 1)
        }

        questions.forEach { q ->
            assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
            assertTrue("correctIndex invalid for ${q.id}", q.correctIndex in 0..3)
            q.specimenId?.let { sid ->
                assertTrue("Invalid specimenId '$sid' in quiz ${q.id}", sid in specimenIds)
            }
            assertValidTrilingual(q.prompt, "quiz.${q.id}.prompt")
            assertValidTrilingual(q.explanation, "quiz.${q.id}.explanation")
            q.options.forEachIndexed { idx, opt ->
                assertValidTrilingual(opt, "quiz.${q.id}.opt$idx", requireCyrillicInRu = false)
            }
        }
    }

    @Test
    fun `all exercises, pin games, match pairs, compare, and scavenger clues are valid`() {
        val specimenById = SpecimenCatalog.specimens.associateBy { it.id }

        // Identify exercises (13 items across all 4 difficulties)
        assertEquals(13, ExerciseCatalog.identifyExercises.size)
        assertEquals(Difficulty.entries.toSet(), ExerciseCatalog.identifyExercises.map { it.difficulty }.toSet())
        ExerciseCatalog.identifyExercises.forEach { ex ->
            assertTrue("Invalid specimenId ${ex.specimenId}", ex.specimenId in specimenById)
            assertEquals("Identify ${ex.id} must have 4 options", 4, ex.options.size)
            assertTrue("correctIndex invalid for ${ex.id}", ex.correctIndex in 0..3)
            assertValidTrilingual(ex.prompt, "identify.${ex.id}.prompt")
            assertValidTrilingual(ex.explanation, "identify.${ex.id}.exp")
            assertValidTrilingual(ex.hint, "identify.${ex.id}.hint")
            ex.options.forEachIndexed { idx, opt ->
                assertValidTrilingual(opt, "identify.${ex.id}.opt$idx")
            }
        }

        // Label exercises (16 items)
        assertEquals(16, ExerciseCatalog.labelExercises.size)
        ExerciseCatalog.labelExercises.forEach { ex ->
            assertTrue("Invalid specimenId ${ex.specimenId}", ex.specimenId in specimenById)
            assertTrue("Label ${ex.id} targets empty", ex.targets.isNotEmpty())
            assertValidTrilingual(ex.title, "label.${ex.id}.title")
            assertValidTrilingual(ex.instruction, "label.${ex.id}.inst")
            ex.targets.forEach { target ->
                assertValidTrilingual(target.correctOption, "label.${ex.id}.${target.pinId}")
            }
        }

        // Find feature & identify cell pin targets
        assertEquals(6, ExerciseCatalog.findFeatureTargets.size)
        assertEquals(5, ExerciseCatalog.identifyCellTargets.size)
        (ExerciseCatalog.findFeatureTargets + ExerciseCatalog.identifyCellTargets).forEach { target ->
            val spec = specimenById[target.specimenId]
            assertNotNull("Missing specimen ${target.specimenId} for ${target.id}", spec)
            assertTrue(
                "Missing pin ${target.targetPinId} in ${target.specimenId}",
                spec!!.annotations.any { it.id == target.targetPinId }
            )
            assertValidTrilingual(target.prompt, "pinGame.${target.id}.prompt")
            assertValidTrilingual(target.explanation, "pinGame.${target.id}.explanation")
        }

        // Match pairs
        assertEquals(8, ExerciseCatalog.matchPairs.size)
        ExerciseCatalog.matchPairs.forEach { pair ->
            assertValidTrilingual(pair.structure, "match.${pair.id}.structure")
            assertValidTrilingual(pair.functionDesc, "match.${pair.id}.fact")
        }

        // Compare exercises
        assertEquals(4, ExerciseCatalog.compareExercises.size)
        ExerciseCatalog.compareExercises.forEach { cmp ->
            assertTrue("Invalid specimenAId ${cmp.specimenAId}", cmp.specimenAId in specimenById)
            assertTrue("Invalid specimenBId ${cmp.specimenBId}", cmp.specimenBId in specimenById)
            assertEquals("Compare ${cmp.id} must have 4 options", 4, cmp.options.size)
            assertTrue("correctIndex invalid for ${cmp.id}", cmp.correctIndex in 0..3)
            assertValidTrilingual(cmp.prompt, "compare.${cmp.id}.prompt")
            assertValidTrilingual(cmp.explanation, "compare.${cmp.id}.exp")
        }

        // Scavenger clues
        assertEquals(6, ExerciseCatalog.scavengerClues.size)
        ExerciseCatalog.scavengerClues.forEach { clue ->
            val spec = specimenById[clue.specimenId]
            assertNotNull("Missing specimen ${clue.specimenId} for ${clue.id}", spec)
            assertTrue(
                "Missing pin ${clue.targetPinId} in ${clue.specimenId}",
                spec!!.annotations.any { it.id == clue.targetPinId }
            )
            assertValidTrilingual(clue.clue, "scavenger.${clue.id}.clue")
            assertValidTrilingual(clue.explanation, "scavenger.${clue.id}.exp")
        }
    }

    @Test
    fun `resources glossary, flashcards, achievements, and references are valid trilingual entries`() {
        assertEquals(33, ResourcesData.glossary.size)
        assertEquals(22, ResourcesData.flashcards.size)
        assertEquals(7, ResourcesData.achievements.size)
        assertTrue(ResourcesData.referenceList.size >= 4)

        ResourcesData.glossary.forEach { g ->
            assertValidTrilingual(g.term, "glossary.${g.id}.term")
            assertValidTrilingual(g.definition, "glossary.${g.id}.def")
            assertTrue("Blank Latin term for ${g.id}", g.latinTerm.isNotBlank())
        }
        ResourcesData.flashcards.forEach { fc ->
            assertValidTrilingual(fc.front, "flashcard.${fc.id}.front")
            assertValidTrilingual(fc.back, "flashcard.${fc.id}.back")
            assertTrue("Blank Latin term for ${fc.id}", fc.latinTerm.isNotBlank())
        }
        ResourcesData.achievements.forEach { ach ->
            assertValidTrilingual(ach.title, "ach.${ach.id}.title")
            assertValidTrilingual(ach.description, "ach.${ach.id}.desc")
            assertTrue("Achievement XP must be positive for ${ach.id}", ach.xpReward > 0)
        }
    }

    @Test
    fun `ui strings contain zero blanks, no Cyrillic in EN or UZ, and Cyrillic in RU`() {
        val en = BilingualStrings.of(AppLanguage.EN)
        val uz = BilingualStrings.of(AppLanguage.UZ)
        val ru = BilingualStrings.of(AppLanguage.RU)
        assertValidTrilingual(en.navHome, uz.navHome, ru.navHome, "navHome")
        assertValidTrilingual(en.navLearn, uz.navLearn, ru.navLearn, "navLearn")
        assertValidTrilingual(en.navScope, uz.navScope, ru.navScope, "navScope")
        assertValidTrilingual(en.navPractice, uz.navPractice, ru.navPractice, "navPractice")
        assertValidTrilingual(en.navProgress, uz.navProgress, ru.navProgress, "navProgress")
        assertValidTrilingual(en.navResources, uz.navResources, ru.navResources, "navResources")
        assertValidTrilingual(en.navSettings, uz.navSettings, ru.navSettings, "navSettings")
        assertValidTrilingual(en.quickReviewBtn, uz.quickReviewBtn, ru.quickReviewBtn, "quickReviewBtn")
        assertValidTrilingual(en.completeMaterialBtn, uz.completeMaterialBtn, ru.completeMaterialBtn, "completeMaterialBtn")
        assertValidTrilingual(en.simulatedDisclosure, uz.simulatedDisclosure, ru.simulatedDisclosure, "simulatedDisclosure")
        assertValidTrilingual(en.zoomLabel, uz.zoomLabel, ru.zoomLabel, "zoomLabel")
        assertValidTrilingual(en.resourcesTitle, uz.resourcesTitle, ru.resourcesTitle, "resourcesTitle")
        assertValidTrilingual(en.settingsTitle, uz.settingsTitle, ru.settingsTitle, "settingsTitle")
    }

    @Test
    fun `progress repository round-trips XP, games, best timed exam, and preserves settings on clear`() {
        val repo = ProgressRepository(app)
        assertTrue(repo.load().completedTopicIds.isEmpty())

        val settings = UserSettings(
            language = AppLanguage.RU,
            circularOcularDefault = false,
            showScaleBarDefault = true,
            showSimulationNotice = false
        )
        repo.saveSettings(settings)

        val state = ProgressState(
            completedTopicIds = setOf("epithelial", "blood"),
            completedIdentifyIds = setOf("id_ep"),
            completedLabelIds = setOf("lbl_spec_epithelium"),
            completedGameIds = setOf("match_set_1", "scavenger_1"),
            quizHistory = listOf(QuizResultRecord("epithelial", 4, 5, 1700000000000L, "clinical_quiz")),
            totalQuestionsAnswered = 5,
            totalCorrectAnswers = 4,
            totalXp = 185,
            bestTimedExamScore = 9,
            recentItems = listOf(RecentStudyItem("epithelial", "topic", 1700000000000L))
        )
        repo.save(state)
        assertEquals(state, repo.load())

        // Corrupt JSON recovery
        app.getSharedPreferences("histolab_local_progress", Context.MODE_PRIVATE)
            .edit().putString("quiz_history", "{not-valid-json").commit()
        assertEquals(ProgressState(), repo.load())

        repo.save(state)
        repo.clear()
        assertEquals(ProgressState(), repo.load())
        // Settings must survive clearing progress
        assertEquals(settings, repo.loadSettings())
    }

    @Test
    fun `room database CRUD works for notes, bookmarks, downloads, mistakes, and achievements`() = runBlocking {
        val db = Room.inMemoryDatabaseBuilder(app, HistoLabDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        val dao = db.histoLabDao()

        try {
            // Notes
            val note = PersonalNoteEntity("n1", "Epithelium Note", "Tall basal nuclei", "specimen", "spec_epithelium", 1000L)
            dao.upsertNote(note)
            assertEquals(listOf(note), dao.observeNotes().first())
            dao.deleteNoteById("n1")
            assertTrue(dao.observeNotes().first().isEmpty())

            // Bookmarks
            val bm = BookmarkEntity("topic:blood", "topic", "blood", 2000L)
            dao.insertBookmark(bm)
            assertEquals(listOf(bm), dao.observeBookmarks().first())
            dao.deleteBookmarkByKey("topic:blood")
            assertTrue(dao.observeBookmarks().first().isEmpty())

            // Downloads
            val dl = DownloadedModuleEntity("epithelial", "2.0.0", 240, 3000L)
            dao.insertDownload(dl)
            assertEquals(1, dao.observeDownloads().first().size)
            dao.clearDownloads()
            assertTrue(dao.observeDownloads().first().isEmpty())

            // Mistakes
            val mistake = MistakeRecordEntity(
                id = "quiz:q1",
                sourceType = "quiz",
                questionKey = "q1",
                promptEn = "P", promptUz = "PU", promptRu = "П",
                chosenEn = "C", chosenUz = "CU", chosenRu = "В",
                correctEn = "A", correctUz = "AU", correctRu = "О",
                explanationEn = "E", explanationUz = "EU", explanationRu = "Э",
                timestampMs = 4000L
            )
            dao.upsertMistake(mistake)
            assertEquals(1, dao.observeMistakes().first().size)
            dao.clearMistakes()
            assertTrue(dao.observeMistakes().first().isEmpty())

            // Achievements
            dao.insertAchievement(AchievementEntity("ach_first_topic", 5000L))
            assertEquals(1, dao.observeAchievements().first().size)
            dao.clearAchievements()
            assertTrue(dao.observeAchievements().first().isEmpty())
        } finally {
            db.close()
        }
    }

    @Test
    fun `viewmodel trilingual persistence, dual study mode, navigation, and quiz lifecycle`() {
        val vm = HistoLabViewModel(app)
        assertEquals(AppLanguage.EN, vm.uiState.value.language)
        vm.toggleLanguage()
        assertEquals(AppLanguage.UZ, vm.uiState.value.language)
        vm.toggleLanguage()
        assertEquals(AppLanguage.RU, vm.uiState.value.language)

        // Verify persistence across a new ViewModel instance
        val vmReloaded = HistoLabViewModel(app)
        assertEquals(AppLanguage.RU, vmReloaded.uiState.value.language)

        vm.toggleLanguage()
        assertEquals(AppLanguage.EN, vm.uiState.value.language)

        // Navigation & back stack for RESOURCES, SETTINGS, TOPIC_DETAIL, MICROSCOPE
        vm.navigateTo(AppDestination.PROGRESS)
        vm.openTopic(HistologyCategory.NERVOUS, StudyMode.COMPLETE_MATERIAL)
        assertEquals(AppDestination.TOPIC_DETAIL, vm.uiState.value.destination)
        assertEquals(StudyMode.COMPLETE_MATERIAL, vm.uiState.value.studyMode)
        vm.navigateBack()
        assertEquals(AppDestination.PROGRESS, vm.uiState.value.destination)

        vm.openResources(ResourceTab.GLOSSARY)
        assertEquals(AppDestination.RESOURCES, vm.uiState.value.destination)
        vm.navigateBack()
        assertEquals(AppDestination.PROGRESS, vm.uiState.value.destination)

        vm.openSettings()
        assertEquals(AppDestination.SETTINGS, vm.uiState.value.destination)
        vm.navigateBack()
        assertEquals(AppDestination.PROGRESS, vm.uiState.value.destination)

        vm.navigateTo(AppDestination.LEARN)
        vm.openTopic(HistologyCategory.EPITHELIAL)
        vm.openSpecimen("spec_epithelium")
        assertEquals(AppDestination.MICROSCOPE, vm.uiState.value.destination)
        vm.navigateBack()
        assertEquals(AppDestination.TOPIC_DETAIL, vm.uiState.value.destination)

        // Topic completion toggle awards XP
        vm.toggleTopicCompleted("epithelial")
        assertTrue("epithelial" in vm.uiState.value.progress.completedTopicIds)
        assertTrue(vm.uiState.value.progress.totalXp >= 30)
        vm.toggleTopicCompleted("epithelial")
        assertFalse("epithelial" in vm.uiState.value.progress.completedTopicIds)

        // Clinical-only quiz pool & randomize toggle
        vm.setQuizCategoryFilter(null)
        vm.setQuizClinicalOnly(true)
        vm.setQuizRandomize(true)
        val clinicalPool = vm.getFilteredQuizPool()
        assertTrue("Clinical pool must be non-empty", clinicalPool.isNotEmpty())
        assertTrue(clinicalPool.all { it.isClinicalCorrelation })

        // Standard category quiz run
        vm.setQuizClinicalOnly(false)
        vm.setQuizRandomize(false)
        vm.setQuizCategoryFilter(HistologyCategory.BLOOD)
        vm.startQuiz()
        val questions = vm.uiState.value.quizQuestions
        assertTrue(questions.isNotEmpty())
        assertTrue(vm.uiState.value.quizActive)

        questions.forEachIndexed { idx, q ->
            val choice = if (idx < 2) q.correctIndex else (q.correctIndex + 1) % 4
            vm.answerQuizQuestion(choice)
            vm.answerQuizQuestion((choice + 1) % 4)
            assertEquals(choice, vm.uiState.value.quizSelectedOption)
            vm.nextQuizQuestion()
        }

        assertFalse(vm.uiState.value.quizActive)
        assertTrue(vm.uiState.value.quizFinished)
        assertEquals(2.coerceAtMost(questions.size), vm.uiState.value.quizScore)
        assertEquals(1, vm.uiState.value.progress.quizHistory.size)

        // Timed exam updates best score
        vm.finishTimedExam(score = 7, total = 10)
        assertEquals(7, vm.uiState.value.progress.bestTimedExamScore)
        vm.finishTimedExam(score = 4, total = 10)
        assertEquals(7, vm.uiState.value.progress.bestTimedExamScore)

        // Record practice & game completion
        vm.recordIdentifyCompleted("id_ep")
        vm.recordLabelCompleted("lbl_spec_epithelium")
        vm.recordGameCompleted("match_set_1", 25)
        assertTrue("match_set_1" in vm.uiState.value.progress.completedGameIds)

        vm.resetQuizToSetup()
        assertNull(vm.uiState.value.quizSelectedOption)

        // Reset all progress preserves language setting
        vm.setLanguage(AppLanguage.UZ)
        vm.resetAllProgress()
        assertEquals(ProgressState(), vm.uiState.value.progress)
        assertEquals(AppLanguage.UZ, vm.uiState.value.language)
    }
}
