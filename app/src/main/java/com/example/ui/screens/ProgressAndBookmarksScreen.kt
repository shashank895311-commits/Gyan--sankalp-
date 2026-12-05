package com.example.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.MetricPill
import com.example.ui.components.bilingualTitle
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SaffronGold
import com.example.ui.theme.SuccessEmerald
import com.example.ui.viewmodel.MainDashboardState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ProgressAndBookmarksScreen(
    state: MainDashboardState,
    initialTab: Int = 0,
    onOpenChapter: (Int) -> Unit,
    onToggleBookmark: (Int) -> Unit
) {
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab) }
    val totalChapters = state.chapters.size.coerceAtLeast(1)
    val completedChapters = state.completedChapterIds.size
    val masteryPercent = (completedChapters * 100) / totalChapters
    val avgTestScore = if (state.testAttempts.isEmpty()) 0 else state.testAttempts.map { it.scorePercent }.average().toInt()
    val bookmarkedChapters = state.chapters.filter { it.id in state.bookmarkedChapterIds }
    val dateFmt = remember { SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Progress") },
                    modifier = Modifier.testTag("tab_progress")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Saved (${bookmarkedChapters.size})") },
                    modifier = Modifier.testTag("tab_saved")
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("Test History (${state.testAttempts.size})") },
                    modifier = Modifier.testTag("tab_history")
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when (selectedTab) {
                    0 -> {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                shape = RoundedCornerShape(18.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(18.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(modifier = Modifier.size(96.dp), contentAlignment = Alignment.Center) {
                                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            val stroke = 10.dp.toPx()
                                            drawArc(
                                                color = trackColor,
                                                startAngle = 0f,
                                                sweepAngle = 360f,
                                                useCenter = false,
                                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                                            )
                                            drawArc(
                                                color = RoyalBlue,
                                                startAngle = -90f,
                                                sweepAngle = (masteryPercent / 100f) * 360f,
                                                useCenter = false,
                                                style = Stroke(width = stroke, cap = StrokeCap.Round)
                                            )
                                        }
                                        Text(
                                            text = "$masteryPercent%",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Syllabus Mastery",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "$completedChapters of $totalChapters GS chapters completed",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            MetricPill("Avg Quiz", "$avgTestScore%", SuccessEmerald, Modifier.weight(1f))
                                            MetricPill("Tests", "${state.testAttempts.size}", SaffronGold, Modifier.weight(1f))
                                        }
                                    }
                                }
                            }
                        }

                        if (state.testAttempts.isNotEmpty()) {
                            item {
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = "Recent Quiz Score Trend",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        val recent = state.testAttempts.take(6).reversed()
                                        Canvas(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(110.dp)
                                        ) {
                                            val barWidth = (size.width / recent.size.coerceAtLeast(1)) * 0.55f
                                            val slot = size.width / recent.size.coerceAtLeast(1)
                                            recent.forEachIndexed { i, attempt ->
                                                val h = (attempt.scorePercent / 100f) * size.height
                                                val left = i * slot + (slot - barWidth) / 2f
                                                drawRect(
                                                    color = RoyalBlue,
                                                    topLeft = Offset(left, size.height - h),
                                                    size = Size(barWidth, h.coerceAtLeast(6f))
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Text(
                                text = "Subject-wise Chapter Progress",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        items(state.subjects.filter { s -> state.chapters.any { it.subjectId == s.id } }, key = { it.id }) { subject ->
                            val subChapters = state.chapters.filter { it.subjectId == subject.id }
                            val subDone = subChapters.count { it.id in state.completedChapterIds }
                            val fraction = subDone.toFloat() / subChapters.size.coerceAtLeast(1)
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(subject.nameEn, style = MaterialTheme.typography.titleMedium)
                                        Text("$subDone/${subChapters.size}", style = MaterialTheme.typography.labelLarge, color = RoyalBlue)
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    LinearProgressIndicator(
                                        progress = { fraction },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                    )
                                }
                            }
                        }
                    }

                    1 -> {
                        if (bookmarkedChapters.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    icon = Icons.Filled.Bookmark,
                                    title = "No Saved Notes Yet",
                                    description = "Tap the bookmark icon inside any GS chapter to save it for quick revision."
                                )
                            }
                        } else {
                            items(bookmarkedChapters, key = { it.id }) { chapter ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onOpenChapter(chapter.id) },
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = bilingualTitle(chapter.titleEn, chapter.titleHi, state.studyLanguage),
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = chapter.summary,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 2
                                            )
                                        }
                                        IconButton(onClick = { onToggleBookmark(chapter.id) }) {
                                            Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove bookmark")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    2 -> {
                        if (state.testAttempts.isEmpty()) {
                            item {
                                EmptyStateCard(
                                    icon = Icons.Filled.History,
                                    title = "No Test History Yet",
                                    description = "Attempt the Daily 20-Q Quiz or a Chapter Test to track your scores and accuracy."
                                )
                            }
                        } else {
                            items(state.testAttempts, key = { it.id }) { attempt ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(attempt.testTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                            Text(
                                                text = "Correct: ${attempt.correctCount} • Wrong: ${attempt.wrongCount} • Skipped: ${attempt.skippedCount}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Text(
                                                text = dateFmt.format(Date(attempt.attemptedAt)),
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Text(
                                            text = "${attempt.scorePercent}%",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = if (attempt.scorePercent >= 60) SuccessEmerald else SaffronGold,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
