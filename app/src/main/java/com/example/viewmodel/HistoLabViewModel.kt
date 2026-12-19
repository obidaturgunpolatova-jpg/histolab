package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.ProgressRepository
import com.example.data.QuizBankPart2
import com.example.data.SpecimenCatalog
import com.example.model.AppDestination
import com.example.model.AppLanguage
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.PracticeTab
import com.example.model.ProgressState
import com.example.model.QuizQuestion
import com.example.model.QuizResultRecord
import com.example.model.RecentStudyItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HistoLabUiState(
    val language: AppLanguage = AppLanguage.EN,
    val destination: AppDestination = AppDestination.HOME,
    val previousDestination: AppDestination = AppDestination.LEARN,
    val practiceTab: PracticeTab = PracticeTab.IDENTIFY,
    val selectedCategory: HistologyCategory = HistologyCategory.EPITHELIAL,
    val selectedSpecimenId: String = "spec_epithelium",
    val learnQuery: String = "",
    val progress: ProgressState = ProgressState(),
    // Quiz runtime state
    val quizCategoryFilter: HistologyCategory? = null,
    val quizDifficultyFilter: Difficulty? = null,
    val quizActive: Boolean = false,
    val quizFinished: Boolean = false,
    val quizQuestions: List<QuizQuestion> = emptyList(),
    val quizIndex: Int = 0,
    val quizSelectedOption: Int? = null,
    val quizScore: Int = 0
)

class HistoLabViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = ProgressRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(
        HistoLabUiState(progress = repo.load())
    )
    val uiState: StateFlow<HistoLabUiState> = _uiState.asStateFlow()

    fun setLanguage(lang: AppLanguage) {
        _uiState.update { it.copy(language = lang) }
    }

    fun toggleLanguage() {
        _uiState.update {
            it.copy(language = if (it.language == AppLanguage.EN) AppLanguage.UZ else AppLanguage.EN)
        }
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

    fun openTopic(category: HistologyCategory) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updatedRecent = prependRecent(state.progress.recentItems, category.id, "topic", now)
            val newProgress = state.progress.copy(recentItems = updatedRecent)
            repo.save(newProgress)
            state.copy(
                previousDestination = if (state.destination != AppDestination.TOPIC_DETAIL) state.destination else state.previousDestination,
                destination = AppDestination.TOPIC_DETAIL,
                selectedCategory = category,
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
                else -> AppDestination.HOME
            }
            state.copy(destination = target)
        }
    }

    fun toggleTopicCompleted(categoryId: String) {
        _uiState.update { state ->
            val set = state.progress.completedTopicIds.toMutableSet()
            if (set.contains(categoryId)) set.remove(categoryId) else set.add(categoryId)
            val newProgress = state.progress.copy(completedTopicIds = set)
            repo.save(newProgress)
            state.copy(progress = newProgress)
        }
    }

    fun recordIdentifyCompleted(exerciseId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updated = state.progress.copy(
                completedIdentifyIds = state.progress.completedIdentifyIds + exerciseId,
                recentItems = prependRecent(state.progress.recentItems, exerciseId, "identify", now)
            )
            repo.save(updated)
            state.copy(progress = updated)
        }
    }

    fun recordLabelCompleted(exerciseId: String) {
        val now = System.currentTimeMillis()
        _uiState.update { state ->
            val updated = state.progress.copy(
                completedLabelIds = state.progress.completedLabelIds + exerciseId,
                recentItems = prependRecent(state.progress.recentItems, exerciseId, "label", now)
            )
            repo.save(updated)
            state.copy(progress = updated)
        }
    }

    // Quiz methods
    fun setQuizCategoryFilter(category: HistologyCategory?) {
        _uiState.update { it.copy(quizCategoryFilter = category, quizActive = false, quizFinished = false) }
    }

    fun setQuizDifficultyFilter(difficulty: Difficulty?) {
        _uiState.update { it.copy(quizDifficultyFilter = difficulty, quizActive = false, quizFinished = false) }
    }

    fun startQuiz() {
        val state = _uiState.value
        val filtered = QuizBankPart2.allQuestions.filter { q ->
            (state.quizCategoryFilter == null || q.category == state.quizCategoryFilter) &&
                (state.quizDifficultyFilter == null || q.difficulty == state.quizDifficultyFilter)
        }
        val pool = if (filtered.isNotEmpty()) filtered else emptyList()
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
            val newProgress = state.progress.copy(
                totalQuestionsAnswered = state.progress.totalQuestionsAnswered + 1,
                totalCorrectAnswers = state.progress.totalCorrectAnswers + if (isCorrect) 1 else 0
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
                val record = QuizResultRecord(
                    categoryId = categoryKey,
                    correct = state.quizScore,
                    total = state.quizQuestions.size,
                    timestampMs = now
                )
                val updatedHistory = listOf(record) + state.progress.quizHistory
                val updatedRecent = prependRecent(state.progress.recentItems, categoryKey, "quiz", now)
                val newProgress = state.progress.copy(
                    quizHistory = updatedHistory.take(25),
                    recentItems = updatedRecent
                )
                repo.save(newProgress)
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
        return (listOf(RecentStudyItem(id, type, timestampMs)) + deduped).take(12)
    }
}
