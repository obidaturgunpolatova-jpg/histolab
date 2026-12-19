package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.QuizBankPart2
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.ui.components.DifficultyBadge
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoError
import com.example.ui.theme.HistoErrorContainer
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoSuccess
import com.example.ui.theme.HistoSuccessContainer
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite
import com.example.viewmodel.HistoLabUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizScreen(
    state: HistoLabUiState,
    onCategoryFilter: (HistologyCategory?) -> Unit,
    onDifficultyFilter: (Difficulty?) -> Unit,
    onStartQuiz: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRestart: () -> Unit,
    onReviewLibrary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val language = state.language
    val strings = BilingualStrings.of(language)

    val matchingCount = QuizBankPart2.allQuestions.count { q ->
        (state.quizCategoryFilter == null || q.category == state.quizCategoryFilter) &&
            (state.quizDifficultyFilter == null || q.difficulty == state.quizDifficultyFilter)
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (state.quizActive && state.quizIndex in state.quizQuestions.indices) {
            val q = state.quizQuestions[state.quizIndex]
            val answered = state.quizSelectedOption != null
            val isCorrect = state.quizSelectedOption == q.correctIndex
            val progress = (state.quizIndex + 1).toFloat() / state.quizQuestions.size.toFloat()

            item {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.questionCounter.format(state.quizIndex + 1, state.quizQuestions.size),
                            style = MaterialTheme.typography.labelLarge,
                            color = HistoNavy
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = HistoTealSoft
                        ) {
                            Text(
                                text = "${strings.scoreLabel}: ${state.quizScore}",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = HistoTealDark,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = HistoTeal,
                        trackColor = HistoSoftGray
                    )
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = HistoNavy
                            ) {
                                Text(
                                    text = q.category.title.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                            DifficultyBadge(difficulty = q.difficulty, language = language)
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = q.prompt.get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = HistoNavy
                        )
                    }
                }
            }

            item {
                val letters = listOf("A", "B", "C", "D")
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    q.options.forEachIndexed { idx, opt ->
                        val isOptSelected = state.quizSelectedOption == idx
                        val isOptCorrect = idx == q.correctIndex
                        val bg = when {
                            answered && isOptCorrect -> HistoSuccessContainer
                            answered && isOptSelected && !isOptCorrect -> HistoErrorContainer
                            else -> Color.White
                        }
                        val border = when {
                            answered && isOptCorrect -> HistoSuccess
                            answered && isOptSelected && !isOptCorrect -> HistoError
                            else -> HistoBorder
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) { onSelectOption(idx) }
                                .testTag("quiz_option_$idx"),
                            shape = RoundedCornerShape(12.dp),
                            color = bg,
                            border = BorderStroke(1.2.dp, border)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(
                                            when {
                                                answered && isOptCorrect -> HistoSuccess
                                                answered && isOptSelected && !isOptCorrect -> HistoError
                                                else -> HistoSoftGray
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = letters.getOrElse(idx) { "${idx + 1}" },
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (answered && (isOptCorrect || isOptSelected)) Color.White else HistoNavy
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = opt.get(language),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = HistoNavy
                                )
                            }
                        }
                    }
                }
            }

            if (answered) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isCorrect) HistoSuccessContainer else HistoErrorContainer,
                        border = BorderStroke(1.dp, if (isCorrect) HistoSuccess else HistoError)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isCorrect) strings.correctLabel else strings.incorrectLabel,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCorrect) HistoSuccess else HistoError
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = q.explanation.get(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = HistoNavy
                            )
                        }
                    }
                }
                item {
                    val isLast = state.quizIndex + 1 == state.quizQuestions.size
                    Button(
                        onClick = onNextQuestion,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("quiz_next_btn"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                    ) {
                        Text(if (isLast) strings.finishQuiz else strings.nextQuestion)
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
            item {
                OutlinedButton(
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Outlined.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.restartQuiz)
                }
            }
        } else if (state.quizFinished) {
            val total = state.quizQuestions.size.coerceAtLeast(1)
            val pct = (state.quizScore * 100) / total
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = HistoSuccess,
                            modifier = Modifier.size(52.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = strings.quizCompleteTitle,
                            style = MaterialTheme.typography.headlineLarge,
                            color = HistoNavy
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.quizCompleteSubtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = HistoMutedText
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${state.quizScore}/$total",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = HistoNavy
                                )
                                Text(strings.scoreLabel, style = MaterialTheme.typography.labelMedium, color = HistoMutedText)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = HistoTealDark
                                )
                                Text(strings.accuracyLabel, style = MaterialTheme.typography.labelMedium, color = HistoMutedText)
                            }
                        }
                        Spacer(modifier = Modifier.height(22.dp))
                        Button(
                            onClick = onRestart,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                        ) {
                            Text(strings.restartQuiz)
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = onReviewLibrary,
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(strings.reviewTopics)
                        }
                    }
                }
            }
        } else {
            // Setup Filter View
            item {
                Column {
                    Text(
                        text = strings.quizTitle,
                        style = MaterialTheme.typography.headlineLarge,
                        color = HistoNavy
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.quizSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = HistoMutedText
                    )
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = strings.topicFilterLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoTealDark
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = state.quizCategoryFilter == null,
                                onClick = { onCategoryFilter(null) },
                                label = { Text(strings.allCategories) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = HistoNavy,
                                    selectedLabelColor = Color.White
                                )
                            )
                            HistologyCategory.entries.forEach { cat ->
                                FilterChip(
                                    selected = state.quizCategoryFilter == cat,
                                    onClick = { onCategoryFilter(cat) },
                                    label = { Text(cat.title.get(language)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HistoNavy,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = strings.difficultyFilterLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoTealDark
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = state.quizDifficultyFilter == null,
                                onClick = { onDifficultyFilter(null) },
                                label = { Text(strings.allLevels) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = HistoTeal,
                                    selectedLabelColor = Color.White
                                )
                            )
                            Difficulty.entries.forEach { diff ->
                                FilterChip(
                                    selected = state.quizDifficultyFilter == diff,
                                    onClick = { onDifficultyFilter(diff) },
                                    label = { Text(diff.label.get(language)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HistoTeal,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }
                    }
                }
            }

            item {
                if (matchingCount == 0) {
                    Text(
                        text = strings.noQuestionsMatch,
                        style = MaterialTheme.typography.bodyMedium,
                        color = HistoError
                    )
                }
                Button(
                    onClick = onStartQuiz,
                    enabled = matchingCount > 0,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("quiz_start_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                ) {
                    Text("${strings.startQuiz} ($matchingCount)", style = MaterialTheme.typography.titleMedium)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}
