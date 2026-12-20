package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.PracticeTab
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoWarmWhite
import com.example.viewmodel.HistoLabUiState

@Composable
fun PracticeHubScreen(
    state: HistoLabUiState,
    onSelectTab: (PracticeTab) -> Unit,
    onIdentifyCompleted: (String) -> Unit,
    onLabelCompleted: (String) -> Unit,
    onGameCompleted: (String) -> Unit,
    onFinishTimedExam: (Int, Int) -> Unit,
    onRecordMistake: (String, String, LocalizedText, LocalizedText, LocalizedText, LocalizedText) -> Unit,
    onClearMistakes: () -> Unit,
    onQuizCategoryFilter: (HistologyCategory?) -> Unit,
    onQuizDifficultyFilter: (Difficulty?) -> Unit,
    onQuizClinicalOnly: (Boolean) -> Unit,
    onQuizRandomize: (Boolean) -> Unit,
    onStartQuiz: () -> Unit,
    onSelectQuizOption: (Int) -> Unit,
    onNextQuizQuestion: () -> Unit,
    onRestartQuiz: () -> Unit,
    onReviewLibrary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(state.language)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite)
    ) {
        Column(modifier = Modifier.padding(top = 14.dp, bottom = 6.dp)) {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = strings.practiceTitle,
                    style = MaterialTheme.typography.displaySmall,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.practiceSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = HistoMutedText
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(PracticeTab.entries, key = { it.name }) { tab ->
                    val selected = state.practiceTab == tab
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectTab(tab) },
                        label = { Text(tab.title.get(state.language), maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HistoNavy,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier.testTag("practice_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }

        when (state.practiceTab) {
            PracticeTab.IDENTIFY -> IdentifyScreen(
                language = state.language,
                completedIdentifyIds = state.progress.completedIdentifyIds,
                onExerciseCompleted = onIdentifyCompleted,
                onMistake = { prompt, chosen, correct, exp, key ->
                    onRecordMistake("identify", key, prompt, chosen, correct, exp)
                },
                modifier = Modifier.weight(1f)
            )
            PracticeTab.LABEL -> LabelScreen(
                language = state.language,
                completedLabelIds = state.progress.completedLabelIds,
                onExerciseCompleted = onLabelCompleted,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.QUIZ -> QuizScreen(
                state = state,
                onCategoryFilter = onQuizCategoryFilter,
                onDifficultyFilter = onQuizDifficultyFilter,
                onClinicalOnly = onQuizClinicalOnly,
                onRandomize = onQuizRandomize,
                onStartQuiz = onStartQuiz,
                onSelectOption = onSelectQuizOption,
                onNextQuestion = onNextQuizQuestion,
                onRestart = onRestartQuiz,
                onReviewLibrary = onReviewLibrary,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.FIND_FEATURE -> SlidePinTargetGameScreen(
                language = state.language,
                title = PracticeTab.FIND_FEATURE.title.get(state.language),
                promptHeader = strings.findFeaturePrompt,
                challenges = ExerciseCatalog.findFeatureTargets,
                onCompleted = onGameCompleted,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.IDENTIFY_CELL -> SlidePinTargetGameScreen(
                language = state.language,
                title = PracticeTab.IDENTIFY_CELL.title.get(state.language),
                promptHeader = strings.identifyCellPrompt,
                challenges = ExerciseCatalog.identifyCellTargets,
                onCompleted = onGameCompleted,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.MATCH -> MatchGameScreen(
                language = state.language,
                onCompleted = onGameCompleted,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.COMPARE -> CompareTissuesScreen(
                language = state.language,
                onCompleted = onGameCompleted,
                onMistake = { prompt, chosen, correct, exp, key ->
                    onRecordMistake("compare", key, prompt, chosen, correct, exp)
                },
                modifier = Modifier.weight(1f)
            )
            PracticeTab.SCAVENGER -> ScavengerHuntScreen(
                language = state.language,
                onCompleted = onGameCompleted,
                modifier = Modifier.weight(1f)
            )
            PracticeTab.TIMED_EXAM -> TimedExamScreen(
                language = state.language,
                onFinishExam = onFinishTimedExam,
                onMistake = { prompt, chosen, correct, exp, key ->
                    onRecordMistake("timed_exam", key, prompt, chosen, correct, exp)
                },
                modifier = Modifier.weight(1f)
            )
            PracticeTab.MISTAKES -> MistakesReviewScreen(
                language = state.language,
                mistakes = state.mistakes,
                onClearMistakes = onClearMistakes,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
