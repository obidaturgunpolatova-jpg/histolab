package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.PracticeTab
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoWarmWhite
import com.example.viewmodel.HistoLabUiState

@Composable
fun PracticeHubScreen(
    state: HistoLabUiState,
    onSelectTab: (PracticeTab) -> Unit,
    onIdentifyCompleted: (String) -> Unit,
    onLabelCompleted: (String) -> Unit,
    onQuizCategoryFilter: (HistologyCategory?) -> Unit,
    onQuizDifficultyFilter: (Difficulty?) -> Unit,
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
        // Segmented top selector for Identify | Label | Quiz
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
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
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = HistoSoftGray,
                border = BorderStroke(1.dp, HistoBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    PracticeTab.entries.forEach { tab ->
                        val selected = state.practiceTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .height(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (selected) HistoNavy else Color.Transparent)
                                .clickable { onSelectTab(tab) }
                                .testTag("practice_tab_${tab.name.lowercase()}"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tab.title.get(state.language),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else HistoNavy,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        // Active activity content
        when (state.practiceTab) {
            PracticeTab.IDENTIFY -> IdentifyScreen(
                language = state.language,
                completedIdentifyIds = state.progress.completedIdentifyIds,
                onExerciseCompleted = onIdentifyCompleted,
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
                onStartQuiz = onStartQuiz,
                onSelectOption = onSelectQuizOption,
                onNextQuestion = onNextQuizQuestion,
                onRestart = onRestartQuiz,
                onReviewLibrary = onReviewLibrary,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
