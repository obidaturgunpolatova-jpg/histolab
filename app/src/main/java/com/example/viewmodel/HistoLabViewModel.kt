package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ProgressRepository
import com.example.data.QuizBankPart2
import com.example.data.ResourcesData
import com.example.data.SpecimenCatalog
import com.example.data.UserSettings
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
import com.example.model.PracticeTab
import com.example.model.ProgressState
import com.example.model.QuizQuestion
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import com.example.model.ResourceTab
import com.example.model.StudyMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class HistoLabUiState(
    val language: AppLanguage = AppLanguage.EN,
    val settings: UserSettings = UserSettings(),
    val destination: AppDestination = AppDestination.HOME,
    val previousDestination: AppDestination = AppDestination.LEARN,
    val practiceTab: PracticeTab = PracticeTab.IDENTIFY,
    val resourceTab: ResourceTab = ResourceTab.GLOSSARY,
    val studyMode: StudyMode = StudyMode.QUICK_REVIEW,
    val selectedCategory: HistologyCategory = HistologyCategory.EPITHELIAL,
    val selectedSpecimenId: String = "spec_epithelium",
    val learnQuery: String = "",
    val progress: ProgressState = ProgressState(),
    // Room-backed collections
    val notes: List<PersonalNoteEntity> = emptyList(),
    val bookmarks: List<BookmarkEntity> = emptyList(),
    val downloads: List<DownloadedModuleEntity> = emptyList(),
    val mistakes: List<MistakeRecordEntity> = emptyList(),
    val achievements: List<AchievementEntity> = emptyList(),
    // Quiz runtime state
    val quizCategoryFilter: HistologyCategory? = null,
    val quizDifficultyFilter: Difficulty? = null,
    val quizClinicalOnly: Boolean = false,
    val quizRandomize: Boolean = false,
    val quizActive: Boolean = false,
    val quizFinished: Boolean = false,
    val quizQuestions: List<QuizQuestion> = emptyList(),
    val quizIndex: Int = 0,
    val quizSelectedOption: Int? = null,
    val quizScore: Int = 0
)

class HistoLabViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = ProgressRepository(application.applicationContext)
    private val dao = HistoLabDatabase.getInstance(application.applicationContext).histoLabDao()

    private val initialSettings = repo.loadSettings()

    private val _uiState = MutableStateFlow(
        HistoLabUiState(
            language = initialSettings.language,
            settings = initialSettings,
            progress = repo.load()
        )
    )
    val uiState: StateFlow<HistoLabUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            dao.observeNotes().collect { list ->
                _uiState.update { it.copy(notes = list) }
            }
        }
        viewModelScope.launch {
            dao.observeBookmarks().collect { list ->
                _uiState.update { it.copy(bookmarks = list) }
            }
        }
        viewModelScope.launch {
            dao.observeDownloads().collect { list ->
                _uiState.update { it.copy(downloads = list) }
            }
        }
        viewModelScope.launch {
            dao.observeMistakes().collect { list ->
                _uiState.update { it.copy(mistakes = list) }
            }
        }
        viewModelScope.launch {
            dao.observeAchievements().collect { list ->
                _uiState.update { it.copy(achievements = list) }
            }
        }
    }

    fun setLanguage(lang: AppLanguage) {
        val updated = _uiState.value.settings.copy(language = lang)
        repo.saveSettings(updated)
        _uiState.update { it.copy(language = lang, settings = updated) }
    }

    fun toggleLanguage() {
        val next = when (_uiState.value.language) {
            AppLanguage.EN -> AppLanguage.UZ
            AppLanguage.UZ -> AppLanguage.RU
            AppLanguage.RU -> AppLanguage.EN
        }
        setLanguage(next)
    }

    fun updateMicroscopeDefaults(
        circularOcular: Boolean = _uiState.value.settings.circularOcularDefault,
        showScaleBar: Boolean = _uiState.value.settings.showScaleBarDefault,
        showSimNotice: Boolean = _uiState.value.settings.showSimulationNotice
    ) {
        val updated = _uiState.value.settings.copy(
            circularOcularDefault = circularOcular,
            showScaleBarDefault = showScaleBar,
            showSimulationNotice = showSimNotice
        )
        repo.saveSettings(updated)
        _uiState.update { it.copy(settings = updated) }
    }

    fun navigateTo(destination: AppDestination) {
        _uiState.update {
            it.copy(
                previousDestination = if (it.destination != destination) it.destination else it.previousDestination,
                destination = destination
            )
        }
    }

    fun openPractice(tab: PracticeTab) {
        _uiState.update {
            it.copy(
                previousDestination = it.destination,
                destination = AppDestination.PRACTICE,
                practiceTab = tab
            )
        }
    }

    fun setPracticeTab(tab: PracticeTab) {
        _uiState.update { it.copy(practiceTab = tab) }
    }

    fun openResources(tab: ResourceTab) {
        _uiState.update {
            it.copy(
                previousDestination = if (it.destination != AppDestination.RESOURCES) it.destination else it.previousDestination,
                destination = AppDestination.RESOURCES,
                resourceTab = tab
            )
        }
    }

    fun setResourceTab(tab: ResourceTab) {
        _uiState.update { it.copy(resourceTab = tab) }
    }

    fun openSettings() {
        _uiState.update {
            it.copy(
                previousDestination = if (it.destination != AppDestination.SETTINGS) it.destination else it.previousDestination,
                destination = AppDestination.SETTINGS
            )
        }
    }

    fun setStudyMode(mode: StudyMode) {
        _uiState.update { it.copy(studyMode = mode) }
    }

    fun openTopic(category: HistologyCategory, initialMode: StudyMode? = null) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedRecent = prependRecent(state.progress.recentItems, category.id, "topic", now)
            val newProgress = state.progress.copy(recentItems = updatedRecent)
            repo.save(newProgress)
            state.copy(
                previousDestination = if (state.destination != AppDestination.TOPIC_DETAIL) state.destination else state.previousDestination,
                destination = AppDestination.TOPIC_DETAIL,
                selectedCategory = category,
                studyMode = initialMode ?: state.studyMode,
                progress = newProgress
            )
        }
    }

    fun openSpecimen(specimenId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedRecent = prependRecent(state.progress.recentItems, specimenId, "specimen", now)
            val newProgress = state.progress.copy(recentItems = updatedRecent)
            repo.save(newProgress)
            state.copy(
                previousDestination = if (state.destination != AppDestination.MICROSCOPE) state.destination else state.previousDestination,
                destination = AppDestination.MICROSCOPE,
                selectedSpecimenId = specimenId,
                progress = newProgress
            )
        }
    }

    fun selectSpecimenInScope(specimenId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedRecent = prependRecent(state.progress.recentItems, specimenId, "specimen", now)
            val newProgress = state.progress.copy(recentItems = updatedRecent)
            repo.save(newProgress)
            state.copy(selectedSpecimenId = specimenId, progress = newProgress)
        }
    }

    fun updateLearnQuery(query: String) {
        _uiState.update { it.copy(learnQuery = query) }
    }

    fun navigateBack() {
        _uiState.update { state ->
            val target = when (state.destination) {
                AppDestination.TOPIC_DETAIL -> {
                    if (state.previousDestination == AppDestination.TOPIC_DETAIL ||
                        state.previousDestination == AppDestination.MICROSCOPE
                    ) {
                        AppDestination.LEARN
                    } else {
                        state.previousDestination
                    }
                }
                AppDestination.MICROSCOPE -> {
                    if (state.previousDestination == AppDestination.TOPIC_DETAIL ||
                        state.previousDestination == AppDestination.RESOURCES
                    ) {
                        state.previousDestination
                    } else {
                        AppDestination.HOME
                    }
                }
                AppDestination.RESOURCES, AppDestination.SETTINGS -> {
                    if (state.previousDestination == AppDestination.RESOURCES ||
                        state.previousDestination == AppDestination.SETTINGS
                    ) {
                        AppDestination.HOME
                    } else {
                        state.previousDestination
                    }
                }
                else -> AppDestination.HOME
            }
            state.copy(destination = target)
        }
    }

    // Progress & XP
    fun toggleTopicCompleted(categoryId: String) {
        _uiState.update { state ->
            val set = state.progress.completedTopicIds.toMutableSet()
            val added = if (set.contains(categoryId)) {
                set.remove(categoryId)
                false
            } else {
                set.add(categoryId)
                true
            }
            val newProgress = state.progress.copy(
                completedTopicIds = set,
                totalXp = state.progress.totalXp + if (added) 30 else 0
            )
            repo.save(newProgress)
            if (set.isNotEmpty()) unlockAchievement("ach_first_topic")
            if (set.size >= 5) unlockAchievement("ach_five_topics")
            state.copy(progress = newProgress)
        }
    }

    fun recordIdentifyCompleted(exerciseId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val isNew = exerciseId !in state.progress.completedIdentifyIds
            val updated = state.progress.copy(
                completedIdentifyIds = state.progress.completedIdentifyIds + exerciseId,
                totalXp = state.progress.totalXp + if (isNew) 25 else 5,
                recentItems = prependRecent(state.progress.recentItems, exerciseId, "identify", now)
            )
            repo.save(updated)
            unlockAchievement("ach_first_identify")
            state.copy(progress = updated)
        }
    }

    fun recordLabelCompleted(exerciseId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val isNew = exerciseId !in state.progress.completedLabelIds
            val ids = state.progress.completedLabelIds + exerciseId
            val updated = state.progress.copy(
                completedLabelIds = ids,
                totalXp = state.progress.totalXp + if (isNew) 30 else 5,
                recentItems = prependRecent(state.progress.recentItems, exerciseId, "label", now)
            )
            repo.save(updated)
            if (ids.size >= 3) unlockAchievement("ach_label_master")
            state.copy(progress = updated)
        }
    }

    fun recordGameCompleted(gameId: String, xp: Int = 25) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val isNew = gameId !in state.progress.completedGameIds
            val updated = state.progress.copy(
                completedGameIds = state.progress.completedGameIds + gameId,
                totalXp = state.progress.totalXp + if (isNew) xp else 5,
                recentItems = prependRecent(state.progress.recentItems, gameId, "game", now)
            )
            repo.save(updated)
            unlockAchievement("ach_game_player")
            state.copy(progress = updated)
        }
    }

    fun finishTimedExam(score: Int, total: Int) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val record = QuizResultRecord(
                categoryId = "timed_exam",
                correct = score,
                total = total,
                timestampMs = now,
                examMode = "timed_exam"
            )
            val best = maxOf(state.progress.bestTimedExamScore, score)
            val updated = state.progress.copy(
                quizHistory = (listOf(record) + state.progress.quizHistory).take(30),
                totalQuestionsAnswered = state.progress.totalQuestionsAnswered + total,
                totalCorrectAnswers = state.progress.totalCorrectAnswers + score,
                totalXp = state.progress.totalXp + (score * 15) + 20,
                bestTimedExamScore = best,
                recentItems = prependRecent(state.progress.recentItems, "timed_exam", "quiz", now)
            )
            repo.save(updated)
            if (total > 0 && score.toFloat() / total >= 0.8f) unlockAchievement("ach_quiz_ace")
            state.copy(progress = updated)
        }
    }

    // Room-backed Notes
    fun saveNote(id: String? = null, title: String, body: String, linkedType: String = "general", linkedId: String = "") {
        val trimmedTitle = title.trim().ifEmpty { "Observation" }
        val trimmedBody = body.trim()
        if (trimmedBody.isEmpty()) return
        val entity = PersonalNoteEntity(
            id = id ?: UUID.randomUUID().toString(),
            title = trimmedTitle,
            body = trimmedBody,
            linkedType = linkedType,
            linkedId = linkedId,
            updatedAtMs = System.currentTimeMillis()
        )
        viewModelScope.launch {
            dao.upsertNote(entity)
            unlockAchievement("ach_notebook_scribe")
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch {
            dao.deleteNoteById(id)
        }
    }

    // Room-backed Bookmarks & Saved Slides
    fun isBookmarked(itemType: String, itemId: String): Boolean {
        val key = "$itemType:$itemId"
        return _uiState.value.bookmarks.any { it.key == key }
    }

    fun toggleBookmark(itemType: String, itemId: String) {
        val key = "$itemType:$itemId"
        val exists = _uiState.value.bookmarks.any { it.key == key }
        viewModelScope.launch {
            if (exists) {
                dao.deleteBookmarkByKey(key)
            } else {
                dao.insertBookmark(BookmarkEntity(key, itemType, itemId, System.currentTimeMillis()))
            }
        }
    }

    // Room-backed Offline Downloads
    fun isModuleDownloaded(categoryId: String): Boolean {
        return _uiState.value.downloads.any { it.categoryId == categoryId }
    }

    fun toggleDownloadModule(categoryId: String) {
        val exists = isModuleDownloaded(categoryId)
        viewModelScope.launch {
            if (exists) {
                dao.deleteDownload(categoryId)
            } else {
                dao.insertDownload(
                    DownloadedModuleEntity(
                        categoryId = categoryId,
                        contentVersion = "2.0.0",
                        sizeKb = 240,
                        downloadedAtMs = System.currentTimeMillis()
                    )
                )
            }
        }
    }

    fun downloadAllModules() {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            HistologyCategory.entries.forEach { cat ->
                dao.insertDownload(
                    DownloadedModuleEntity(
                        categoryId = cat.id,
                        contentVersion = "2.0.0",
                        sizeKb = 240,
                        downloadedAtMs = now
                    )
                )
            }
        }
    }

    fun clearDownloads() {
        viewModelScope.launch {
            dao.clearDownloads()
        }
    }

    // Room-backed Mistake Log
    fun recordMistake(
        sourceType: String,
        questionKey: String,
        prompt: LocalizedText,
        chosen: LocalizedText,
        correct: LocalizedText,
        explanation: LocalizedText
    ) {
        val entity = MistakeRecordEntity(
            id = "$sourceType:$questionKey",
            sourceType = sourceType,
            questionKey = questionKey,
            promptEn = prompt.en,
            promptUz = prompt.uz,
            promptRu = prompt.ru,
            chosenEn = chosen.en,
            chosenUz = chosen.uz,
            chosenRu = chosen.ru,
            correctEn = correct.en,
            correctUz = correct.uz,
            correctRu = correct.ru,
            explanationEn = explanation.en,
            explanationUz = explanation.uz,
            explanationRu = explanation.ru,
            timestampMs = System.currentTimeMillis()
        )
        viewModelScope.launch {
            dao.upsertMistake(entity)
        }
    }

    fun clearMistakes() {
        viewModelScope.launch {
            dao.clearMistakes()
        }
    }

    private fun unlockAchievement(id: String) {
        if (_uiState.value.achievements.any { it.id == id }) return
        val def = ResourcesData.achievements.find { it.id == id } ?: return
        viewModelScope.launch {
            dao.insertAchievement(AchievementEntity(id = id, unlockedAtMs = System.currentTimeMillis()))
            _uiState.update { state ->
                val updated = state.progress.copy(totalXp = state.progress.totalXp + def.xpReward)
                repo.save(updated)
                state.copy(progress = updated)
            }
        }
    }

    // Quiz methods
    fun setQuizCategoryFilter(category: HistologyCategory?) {
        _uiState.update { it.copy(quizCategoryFilter = category, quizActive = false, quizFinished = false) }
    }

    fun setQuizDifficultyFilter(difficulty: Difficulty?) {
        _uiState.update { it.copy(quizDifficultyFilter = difficulty, quizActive = false, quizFinished = false) }
    }

    fun setQuizClinicalOnly(clinicalOnly: Boolean) {
        _uiState.update { it.copy(quizClinicalOnly = clinicalOnly, quizActive = false, quizFinished = false) }
    }

    fun setQuizRandomize(randomize: Boolean) {
        _uiState.update { it.copy(quizRandomize = randomize, quizActive = false, quizFinished = false) }
    }

    fun getFilteredQuizPool(): List<QuizQuestion> {
        val state = _uiState.value
        return QuizBankPart2.allQuestions.filter { q ->
            (state.quizCategoryFilter == null || q.category == state.quizCategoryFilter) &&
                (state.quizDifficultyFilter == null || q.difficulty == state.quizDifficultyFilter) &&
                (!state.quizClinicalOnly || q.isClinicalCorrelation)
        }
    }

    fun startQuiz() {
        val state = _uiState.value
        val filtered = getFilteredQuizPool()
        val pool = if (state.quizRandomize) filtered.shuffled() else filtered
        _uiState.update {
            it.copy(
                quizQuestions = pool,
                quizIndex = 0,
                quizSelectedOption = null,
                quizScore = 0,
                quizActive = pool.isNotEmpty(),
                quizFinished = false
            )
        }
    }

    fun answerQuizQuestion(optionIndex: Int) {
        _uiState.update { state ->
            if (state.quizSelectedOption != null || state.quizIndex !in state.quizQuestions.indices) return@update state
            val currentQ = state.quizQuestions[state.quizIndex]
            val isCorrect = optionIndex == currentQ.correctIndex
            if (!isCorrect && optionIndex in currentQ.options.indices) {
                recordMistake(
                    sourceType = "quiz",
                    questionKey = currentQ.id,
                    prompt = currentQ.prompt,
                    chosen = currentQ.options[optionIndex],
                    correct = currentQ.options[currentQ.correctIndex],
                    explanation = currentQ.explanation
                )
            }
            val newProgress = state.progress.copy(
                totalQuestionsAnswered = state.progress.totalQuestionsAnswered + 1,
                totalCorrectAnswers = state.progress.totalCorrectAnswers + if (isCorrect) 1 else 0,
                totalXp = state.progress.totalXp + if (isCorrect) 10 else 2
            )
            repo.save(newProgress)
            state.copy(
                quizSelectedOption = optionIndex,
                quizScore = state.quizScore + if (isCorrect) 1 else 0,
                progress = newProgress
            )
        }
    }

    fun nextQuizQuestion() {
        _uiState.update { state ->
            if (state.quizIndex + 1 < state.quizQuestions.size) {
                state.copy(
                    quizIndex = state.quizIndex + 1,
                    quizSelectedOption = null
                )
            } else {
                val now = System.currentTimeMillis()
                val categoryKey = state.quizCategoryFilter?.id ?: "all"
                val total = state.quizQuestions.size
                val record = QuizResultRecord(
                    categoryId = categoryKey,
                    correct = state.quizScore,
                    total = total,
                    timestampMs = now,
                    examMode = if (state.quizClinicalOnly) "clinical_quiz" else "quiz"
                )
                val updatedHistory = listOf(record) + state.progress.quizHistory
                val updatedRecent = prependRecent(state.progress.recentItems, categoryKey, "quiz", now)
                val newProgress = state.progress.copy(
                    quizHistory = updatedHistory.take(30),
                    recentItems = updatedRecent
                )
                repo.save(newProgress)
                if (total > 0 && state.quizScore.toFloat() / total >= 0.8f) unlockAchievement("ach_quiz_ace")
                state.copy(
                    quizActive = false,
                    quizFinished = true,
                    progress = newProgress
                )
            }
        }
    }

    fun resetQuizToSetup() {
        _uiState.update {
            it.copy(
                quizActive = false,
                quizFinished = false,
                quizIndex = 0,
                quizSelectedOption = null,
                quizScore = 0
            )
        }
    }

    fun resetAllProgress() {
        repo.clear()
        viewModelScope.launch {
            dao.clearMistakes()
            dao.clearAchievements()
        }
        _uiState.update {
            it.copy(progress = ProgressState())
        }
    }

    fun getCurrentSpecimen() = SpecimenCatalog.findById(_uiState.value.selectedSpecimenId)

    private fun prependRecent(
        existing: List<RecentStudyItem>,
        id: String,
        type: String,
        timestampMs: Long
    ): List<RecentStudyItem> {
        val deduped = existing.filterNot { it.id == id && it.type == type }
        return (listOf(RecentStudyItem(id, type, timestampMs)) + deduped).take(14)
    }
}
