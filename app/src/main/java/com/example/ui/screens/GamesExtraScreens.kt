package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ExerciseCatalog
import com.example.data.QuizBankPart2
import com.example.data.SlidePinChallenge
import com.example.data.SpecimenCatalog
import com.example.data.db.MistakeRecordEntity
import com.example.model.AppLanguage
import com.example.model.LocalizedText
import com.example.model.QuizQuestion
import com.example.ui.components.CodePill
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoAmber
import com.example.ui.theme.HistoAmberContainer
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
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun SlidePinTargetGameScreen(
    language: AppLanguage,
    title: String,
    promptHeader: String,
    challenges: List<SlidePinChallenge>,
    onCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    var index by remember { mutableIntStateOf(0) }
    val challenge = challenges[index.coerceIn(0, challenges.lastIndex)]
    val specimen = remember(challenge.specimenId) { SpecimenCatalog.findById(challenge.specimenId) }
    var tappedPinId by remember(challenge.id) { mutableStateOf<String?>(null) }
    val density = LocalDensity.current
    val answered = tappedPinId != null
    val isCorrect = tappedPinId == challenge.targetPinId

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(title, style = MaterialTheme.typography.headlineLarge, color = HistoNavy)
                Spacer(modifier = Modifier.height(4.dp))
                Text("${index + 1} / ${challenges.size} • $promptHeader", style = MaterialTheme.typography.bodyMedium, color = HistoMutedText)
            }
        }
        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = HistoTealSoft.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, HistoTeal.copy(alpha = 0.4f))
            ) {
                Text(
                    text = challenge.prompt.get(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = HistoNavy,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    ) {
                        val widthPx = with(density) { maxWidth.toPx() }
                        val heightPx = with(density) { maxHeight.toPx() }
                        val pinBoxPx = with(density) { 48.dp.toPx() }

                        SpecimenVisual(
                            visualType = specimen.visualType,
                            contentDescription = specimen.title.get(language),
                            contentScale = ContentScale.FillBounds
                        )

                        specimen.annotations.forEach { pin ->
                            val isSelected = tappedPinId == pin.id
                            val isTarget = pin.id == challenge.targetPinId
                            val bg = when {
                                answered && isTarget -> HistoSuccess
                                answered && isSelected && !isTarget -> HistoError
                                else -> HistoNavy.copy(alpha = 0.88f)
                            }
                            Box(
                                modifier = Modifier
                                    .offset {
                                        IntOffset(
                                            (pin.xFraction * widthPx - pinBoxPx / 2f).roundToInt(),
                                            (pin.yFraction * heightPx - pinBoxPx / 2f).roundToInt()
                                        )
                                    }
                                    .minimumInteractiveComponentSize()
                                    .size(48.dp)
                                    .clickable(enabled = !answered) {
                                        tappedPinId = pin.id
                                        if (pin.id == challenge.targetPinId) {
                                            onCompleted(challenge.id)
                                        }
                                    }
                                    .testTag("game_pin_${pin.id}"),
                                contentAlignment = Alignment.Center
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = bg,
                                    border = BorderStroke(2.dp, Color.White),
                                    shadowElevation = 4.dp,
                                    modifier = Modifier.size(30.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text("${pin.number}", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        text = strings.tapOnSlideHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = HistoMutedText,
                        modifier = Modifier.padding(12.dp)
                    )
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
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(challenge.explanation.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = { tappedPinId = null }, modifier = Modifier.weight(1f).height(48.dp)) {
                        Text(strings.tryAgain)
                    }
                    Button(
                        onClick = { index = (index + 1) % challenges.size },
                        modifier = Modifier.weight(1f).height(48.dp).testTag("game_next_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                    ) {
                        Text(strings.nextLabel)
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
fun MatchGameScreen(
    language: AppLanguage,
    onCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val pairs = remember { ExerciseCatalog.matchPairs.take(5) }
    val shuffledDefs = remember { pairs.shuffled(kotlin.random.Random(42)) }
    var selectedStructureId by remember { mutableStateOf<String?>(null) }
    val matchedIds = remember { mutableStateMapOf<String, Boolean>() }
    var wrongFlash by remember { mutableStateOf(false) }

    val allMatched = matchedIds.size == pairs.size

    LaunchedEffect(allMatched) {
        if (allMatched) onCompleted("game_match_1")
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(strings.matchTitle, style = MaterialTheme.typography.headlineLarge, color = HistoNavy)
                Spacer(modifier = Modifier.height(4.dp))
                Text(strings.matchSubtitle, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText)
                Spacer(modifier = Modifier.height(6.dp))
                Text("${matchedIds.size} / ${pairs.size}", style = MaterialTheme.typography.labelLarge, color = HistoTealDark)
            }
        }
        if (wrongFlash) {
            item {
                Surface(shape = RoundedCornerShape(10.dp), color = HistoErrorContainer) {
                    Text(strings.incorrectLabel, color = HistoError, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    pairs.forEach { item ->
                        val matched = matchedIds[item.id] == true
                        val selected = selectedStructureId == item.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !matched) {
                                    wrongFlash = false
                                    selectedStructureId = item.id
                                }
                                .testTag("match_struct_${item.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                matched -> HistoSuccessContainer
                                selected -> HistoNavy
                                else -> Color.White
                            },
                            border = BorderStroke(1.dp, if (matched) HistoSuccess else if (selected) HistoNavy else HistoBorder)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = item.structure.get(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) Color.White else HistoNavy
                                )
                                Text(
                                    text = item.latinTerm,
                                    style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
                                    color = if (selected) Color.White.copy(alpha = 0.8f) else HistoMutedText
                                )
                            }
                        }
                    }
                }
                Column(modifier = Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    shuffledDefs.forEach { def ->
                        val matched = matchedIds[def.id] == true
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !matched && selectedStructureId != null) {
                                    if (selectedStructureId == def.id) {
                                        matchedIds[def.id] = true
                                        selectedStructureId = null
                                        wrongFlash = false
                                    } else {
                                        wrongFlash = true
                                    }
                                }
                                .testTag("match_def_${def.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (matched) HistoSuccessContainer else Color.White,
                            border = BorderStroke(1.dp, if (matched) HistoSuccess else HistoBorder)
                        ) {
                            Text(
                                text = def.functionDesc.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = HistoNavy,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }
            }
        }
        if (allMatched) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = HistoSuccessContainer) {
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = HistoSuccess)
                            Text(strings.correctLabel, style = MaterialTheme.typography.titleMedium, color = HistoSuccess)
                        }
                        OutlinedButton(onClick = { matchedIds.clear(); selectedStructureId = null; wrongFlash = false }) {
                            Text(strings.tryAgain)
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
fun CompareTissuesScreen(
    language: AppLanguage,
    onCompleted: (String) -> Unit,
    onMistake: (LocalizedText, LocalizedText, LocalizedText, LocalizedText, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val itemsList = ExerciseCatalog.compareExercises
    var index by remember { mutableIntStateOf(0) }
    val exercise = itemsList[index.coerceIn(0, itemsList.lastIndex)]
    val specA = remember(exercise.specimenAId) { SpecimenCatalog.findById(exercise.specimenAId) }
    val specB = remember(exercise.specimenBId) { SpecimenCatalog.findById(exercise.specimenBId) }
    var selected by remember(exercise.id) { mutableStateOf<Int?>(null) }
    val answered = selected != null
    val isCorrect = selected == exercise.correctIndex

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column {
                Text(strings.compareTitle, style = MaterialTheme.typography.headlineLarge, color = HistoNavy)
                Text(strings.compareSubtitle, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText)
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(shape = RoundedCornerShape(12.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                        Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
                            SpecimenVisual(specA.visualType, specA.title.get(language), contentScale = ContentScale.Crop)
                            CodePill(code = "A", modifier = Modifier.align(Alignment.TopStart).padding(6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(specA.title.get(language), style = MaterialTheme.typography.labelSmall, color = HistoNavy, maxLines = 1)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Surface(shape = RoundedCornerShape(12.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                        Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
                            SpecimenVisual(specB.visualType, specB.title.get(language), contentScale = ContentScale.Crop)
                            CodePill(code = "B", containerColor = HistoTeal, modifier = Modifier.align(Alignment.TopStart).padding(6.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(specB.title.get(language), style = MaterialTheme.typography.labelSmall, color = HistoNavy, maxLines = 1)
                }
            }
        }
        item {
            Text(exercise.prompt.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy)
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                exercise.options.forEachIndexed { idx, opt ->
                    val chosen = selected == idx
                    val right = idx == exercise.correctIndex
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !answered) {
                                selected = idx
                                if (right) {
                                    onCompleted(exercise.id)
                                } else {
                                    onMistake(exercise.prompt, opt, exercise.options[exercise.correctIndex], exercise.explanation, exercise.id)
                                }
                            }
                            .testTag("compare_opt_$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = when {
                            answered && right -> HistoSuccessContainer
                            answered && chosen && !right -> HistoErrorContainer
                            else -> Color.White
                        },
                        border = BorderStroke(1.dp, when {
                            answered && right -> HistoSuccess
                            answered && chosen && !right -> HistoError
                            else -> HistoBorder
                        })
                    ) {
                        Text(opt.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy, modifier = Modifier.padding(14.dp))
                    }
                }
            }
        }
        if (answered) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = if (isCorrect) HistoSuccessContainer else HistoErrorContainer) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(if (isCorrect) strings.correctLabel else strings.incorrectLabel, style = MaterialTheme.typography.titleSmall, color = if (isCorrect) HistoSuccess else HistoError)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(exercise.explanation.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                    }
                }
            }
            item {
                Button(
                    onClick = { index = (index + 1) % itemsList.size },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                ) { Text(strings.nextLabel) }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
fun ScavengerHuntScreen(
    language: AppLanguage,
    onCompleted: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val clues = remember {
        ExerciseCatalog.scavengerClues.map { sc ->
            SlidePinChallenge(sc.id, sc.specimenId, sc.targetPinId, sc.clue, sc.explanation)
        }
    }
    SlidePinTargetGameScreen(
        language = language,
        title = strings.scavengerTitle,
        promptHeader = strings.scavengerSubtitle,
        challenges = clues,
        onCompleted = onCompleted,
        modifier = modifier
    )
}

@Composable
fun TimedExamScreen(
    language: AppLanguage,
    onFinishExam: (score: Int, total: Int) -> Unit,
    onMistake: (LocalizedText, LocalizedText, LocalizedText, LocalizedText, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    var active by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var timeLeftSec by remember { mutableIntStateOf(120) }
    var questions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(active, finished) {
        if (active && !finished) {
            while (timeLeftSec > 0) {
                delay(1000L)
                timeLeftSec -= 1
            }
            if (active && !finished) {
                active = false
                finished = true
                onFinishExam(score, questions.size.coerceAtLeast(1))
            }
        }
    }

    val minutes = timeLeftSec / 60
    val seconds = timeLeftSec % 60
    val timeText = String.format(Locale.US, "%02d:%02d", minutes, seconds)

    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (!active && !finished) {
            item {
                Surface(shape = RoundedCornerShape(18.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Icon(Icons.Outlined.Timer, contentDescription = null, tint = HistoAmber, modifier = Modifier.size(36.dp))
                        Text(strings.timedExamTitle, style = MaterialTheme.typography.headlineLarge, color = HistoNavy)
                        Text(strings.timedExamSubtitle, style = MaterialTheme.typography.bodyLarge, color = HistoMutedText)
                        Button(
                            onClick = {
                                questions = QuizBankPart2.allQuestions.shuffled().take(8)
                                index = 0
                                score = 0
                                selected = null
                                timeLeftSec = 120
                                finished = false
                                active = true
                            },
                            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("timed_exam_start_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                        ) { Text(strings.startTimedExam) }
                    }
                }
            }
        } else if (active && index in questions.indices) {
            val q = questions[index]
            val answered = selected != null
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("${strings.questionProgressPrefix} ${index + 1}/${questions.size}", style = MaterialTheme.typography.labelLarge, color = HistoNavy)
                    Surface(shape = RoundedCornerShape(10.dp), color = if (timeLeftSec < 25) HistoErrorContainer else HistoAmberContainer) {
                        Text(
                            text = "${strings.timeRemainingLabel}: $timeText",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (timeLeftSec < 25) HistoError else HistoAmber,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { (timeLeftSec / 120f).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = if (timeLeftSec < 25) HistoError else HistoTeal
                )
            }
            item {
                Surface(shape = RoundedCornerShape(16.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Text(q.prompt.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy, modifier = Modifier.padding(18.dp))
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    q.options.forEachIndexed { idx, opt ->
                        val chosen = selected == idx
                        val right = idx == q.correctIndex
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = !answered) {
                                    selected = idx
                                    if (right) score += 1
                                    else onMistake(q.prompt, opt, q.options[q.correctIndex], q.explanation, q.id)
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                answered && right -> HistoSuccessContainer
                                answered && chosen && !right -> HistoErrorContainer
                                else -> Color.White
                            },
                            border = BorderStroke(1.dp, when {
                                answered && right -> HistoSuccess
                                answered && chosen && !right -> HistoError
                                else -> HistoBorder
                            })
                        ) {
                            Text(opt.get(language), style = MaterialTheme.typography.bodyMedium, color = HistoNavy, modifier = Modifier.padding(14.dp))
                        }
                    }
                }
            }
            if (answered) {
                item {
                    Button(
                        onClick = {
                            if (index + 1 < questions.size) {
                                index += 1
                                selected = null
                            } else {
                                active = false
                                finished = true
                                onFinishExam(score, questions.size)
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                    ) { Text(if (index + 1 < questions.size) strings.nextQuestion else strings.finishQuiz) }
                }
            }
        } else {
            val total = questions.size.coerceAtLeast(1)
            val pct = (score * 100) / total
            item {
                Surface(shape = RoundedCornerShape(18.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Column(modifier = Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = HistoSuccess, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(strings.quizCompleteTitle, style = MaterialTheme.typography.headlineLarge, color = HistoNavy)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("$score / $total ($pct%)", style = MaterialTheme.typography.displaySmall, color = HistoTealDark)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { finished = false; active = false }, modifier = Modifier.fillMaxWidth().height(48.dp), colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)) {
                            Text(strings.restartQuiz)
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}

@Composable
fun MistakesReviewScreen(
    language: AppLanguage,
    mistakes: List<MistakeRecordEntity>,
    onClearMistakes: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    LazyColumn(
        modifier = modifier.fillMaxWidth().background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(strings.mistakesTitle, style = MaterialTheme.typography.headlineLarge, color = HistoNavy, modifier = Modifier.weight(1f))
                if (mistakes.isNotEmpty()) {
                    OutlinedButton(onClick = onClearMistakes, modifier = Modifier.testTag("clear_mistakes_btn")) {
                        Icon(Icons.Outlined.DeleteOutline, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(strings.clearMistakes)
                    }
                }
            }
        }
        if (mistakes.isEmpty()) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Text(strings.mistakesEmpty, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText, modifier = Modifier.padding(20.dp))
                }
            }
        } else {
            items(mistakes, key = { it.id }) { m ->
                val prompt = when (language) { AppLanguage.EN -> m.promptEn; AppLanguage.UZ -> m.promptUz; AppLanguage.RU -> m.promptRu }
                val chosen = when (language) { AppLanguage.EN -> m.chosenEn; AppLanguage.UZ -> m.chosenUz; AppLanguage.RU -> m.chosenRu }
                val correct = when (language) { AppLanguage.EN -> m.correctEn; AppLanguage.UZ -> m.correctUz; AppLanguage.RU -> m.correctRu }
                val exp = when (language) { AppLanguage.EN -> m.explanationEn; AppLanguage.UZ -> m.explanationUz; AppLanguage.RU -> m.explanationRu }
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoBorder)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(prompt, style = MaterialTheme.typography.titleSmall, color = HistoNavy)
                        Text("✗ $chosen", style = MaterialTheme.typography.bodySmall, color = HistoError)
                        Text("✓ $correct", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = HistoSuccess)
                        Text(exp, style = MaterialTheme.typography.bodySmall, color = HistoMutedText)
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}
