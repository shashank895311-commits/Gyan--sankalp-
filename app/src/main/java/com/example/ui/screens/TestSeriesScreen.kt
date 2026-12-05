package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.StudyLanguage
import com.example.data.model.TestSeriesType
import com.example.ui.components.LanguageSelectorChips
import com.example.ui.components.MetricPill
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.bilingualTitle
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SaffronGold
import com.example.ui.theme.SuccessEmerald
import com.example.ui.viewmodel.ActiveTestSession
import com.example.ui.viewmodel.MainDashboardState
import kotlinx.coroutines.delay

@Composable
fun TestSeriesScreen(
    state: MainDashboardState,
    activeTest: ActiveTestSession?,
    initialFilterType: TestSeriesType?,
    onStartTest: (String, TestSeriesType, Int?, Int?) -> Unit,
    onSelectAnswer: (Int, Int) -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onTickTimer: () -> Unit,
    onSubmitTest: () -> Unit,
    onCloseTest: () -> Unit,
    onChangeLanguage: (StudyLanguage) -> Unit
) {
    if (activeTest != null) {
        ActiveQuizPlayer(
            session = activeTest,
            studyLanguage = state.studyLanguage,
            onSelectAnswer = onSelectAnswer,
            onJumpToQuestion = onJumpToQuestion,
            onTickTimer = onTickTimer,
            onSubmitTest = onSubmitTest,
            onCloseTest = onCloseTest
        )
        return
    }

    var selectedSubjectId by remember { mutableStateOf<Int?>(null) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Test Series & Mock Exams",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "SSC, Railway, UPSC, Police & Defence Pattern • Bilingual Explanations",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                LanguageSelectorChips(selected = state.studyLanguage, onSelect = onChangeLanguage)
            }

            // Core Test Series Types
            items(TestSeriesType.entries.filter { it != TestSeriesType.SUBJECT_TEST && it != TestSeriesType.CHAPTER_TEST }, key = { it.name }) { testType ->
                val isHighlighted = testType == initialFilterType || testType == TestSeriesType.DAILY_QUIZ
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("test_series_card_${testType.name.lowercase()}"),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isHighlighted) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = bilingualTitle(testType.titleEn, testType.titleHi, state.studyLanguage),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Duration: ${testType.durationMinutes} mins • Instant score & solutions",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = { onStartTest(testType.titleEn, testType, null, null) },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("launch_test_${testType.name.lowercase()}"),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Attempt")
                        }
                    }
                }
            }

            // Subject-wise Tests
            item {
                SectionHeaderRow(
                    title = "Subject-wise GS Tests",
                    subtitle = "विषयवार टेस्ट चुनें"
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedSubjectId == subject.id,
                            onClick = {
                                selectedSubjectId = subject.id
                                onStartTest("${subject.nameEn} Test", TestSeriesType.SUBJECT_TEST, null, subject.id)
                            },
                            label = { Text(subject.nameEn) }
                        )
                    }
                }
            }

            // Chapter-wise Tests
            item {
                SectionHeaderRow(
                    title = "Chapter-wise MCQ Practice",
                    subtitle = "अध्यायवार अभ्यास क्विज़"
                )
            }

            items(state.chapters.take(8), key = { "ch_quiz_${it.id}" }) { ch ->
                val count = state.mcqs.count { it.chapterId == ch.id }.let { if (it > 0) it else 10 }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onStartTest("${ch.titleEn} Quiz", TestSeriesType.CHAPTER_TEST, ch.id, ch.subjectId) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, tint = RoyalBlue)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = bilingualTitle(ch.titleEn, ch.titleHi, state.studyLanguage),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "$count Questions • Bilingual Explanations",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text("Start", color = RoyalBlue, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveQuizPlayer(
    session: ActiveTestSession,
    studyLanguage: StudyLanguage,
    onSelectAnswer: (Int, Int) -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onTickTimer: () -> Unit,
    onSubmitTest: () -> Unit,
    onCloseTest: () -> Unit
) {
    BackHandler(onBack = onCloseTest)

    LaunchedEffect(session.title, session.isSubmitted) {
        while (!session.isSubmitted && session.remainingSeconds > 0) {
            delay(1000L)
            onTickTimer()
        }
    }

    if (session.isSubmitted) {
        val correct = session.questions.indices.count { i -> session.selectedAnswers[i] == session.questions[i].correctIndex }
        val wrong = session.questions.indices.count { i ->
            val ans = session.selectedAnswers[i]
            ans != null && ans != session.questions[i].correctIndex
        }
        val skipped = session.questions.size - correct - wrong
        val percent = if (session.questions.isNotEmpty()) (correct * 100) / session.questions.size else 0

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "Test Result • ${session.title}",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Score: $correct / ${session.questions.size} ($percent%)",
                                style = MaterialTheme.typography.headlineMedium,
                                color = SaffronGold,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = onCloseTest,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("close_quiz_result_button"),
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                            ) {
                                Text("Back to Test Series")
                            }
                        }
                    }
                }

                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricPill("Correct", "$correct", SuccessEmerald, Modifier.weight(1f))
                        MetricPill("Wrong", "$wrong", ErrorCrimson, Modifier.weight(1f))
                        MetricPill("Skipped", "$skipped", SaffronGold, Modifier.weight(1f))
                    }
                }

                itemsIndexed(session.questions) { idx, q ->
                    val chosen = session.selectedAnswers[idx]
                    val isRight = chosen == q.correctIndex
                    val options = listOf(q.optionA, q.optionB, q.optionC, q.optionD)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isRight) Icons.Filled.CheckCircle else Icons.Filled.Close,
                                    contentDescription = null,
                                    tint = if (isRight) SuccessEmerald else ErrorCrimson
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Q${idx + 1}. (${q.examTag})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = bilingualTitle(q.questionEn, q.questionHi, studyLanguage),
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Your Answer: ${chosen?.let { options.getOrNull(it) } ?: "Not Answered"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (isRight) SuccessEmerald else ErrorCrimson
                            )
                            Text(
                                text = "Correct Answer: ${options.getOrNull(q.correctIndex).orEmpty()}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SuccessEmerald,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "Explanation: ${q.explanationBilingual}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
        return
    }

    val currentQ = session.questions[session.currentIndex]
    val options = listOf(currentQ.optionA, currentQ.optionB, currentQ.optionC, currentQ.optionD)
    val mins = session.remainingSeconds / 60
    val secs = session.remainingSeconds % 60

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onCloseTest) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit test")
                    }
                    Column {
                        Text(session.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "Question ${session.currentIndex + 1} of ${session.questions.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Timer, contentDescription = "Time left", tint = RoyalBlue, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "%02d:%02d".format(mins, secs),
                            style = MaterialTheme.typography.labelLarge,
                            color = RoyalBlue
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (session.currentIndex + 1f) / session.questions.size.coerceAtLeast(1) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
            )

            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                itemsIndexed(session.questions) { idx, _ ->
                    val answered = session.selectedAnswers.containsKey(idx)
                    val isCurrent = idx == session.currentIndex
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    isCurrent -> RoyalBlue
                                    answered -> SuccessEmerald
                                    else -> MaterialTheme.colorScheme.surfaceVariant
                                }
                            )
                            .clickable { onJumpToQuestion(idx) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${idx + 1}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isCurrent || answered) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = currentQ.examTag,
                                style = MaterialTheme.typography.labelMedium,
                                color = SaffronGold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentQ.questionEn,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentQ.questionHi,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                itemsIndexed(options) { optIdx, optText ->
                    val isSelected = session.selectedAnswers[session.currentIndex] == optIdx
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.dp,
                            color = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .testTag("quiz_option_$optIdx")
                            .clickable { onSelectAnswer(session.currentIndex, optIdx) }
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${'A' + optIdx}.",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isSelected) RoyalBlue else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = optText,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { onJumpToQuestion(session.currentIndex - 1) },
                    enabled = session.currentIndex > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                ) {
                    Text("Previous")
                }
                if (session.currentIndex < session.questions.lastIndex) {
                    Button(
                        onClick = { onJumpToQuestion(session.currentIndex + 1) },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("quiz_next_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                    ) {
                        Text("Next")
                    }
                } else {
                    Button(
                        onClick = onSubmitTest,
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("quiz_submit_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessEmerald)
                    ) {
                        Text("Submit Test")
                    }
                }
            }
        }
    }
}
