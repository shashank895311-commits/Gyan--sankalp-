package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ChapterEntity
import com.example.data.model.StudyLanguage
import com.example.ui.components.LanguageSelectorChips
import com.example.ui.components.bilingualTitle
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SaffronGold
import com.example.ui.theme.SuccessEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterDetailScreen(
    chapter: ChapterEntity,
    subjectName: String,
    className: String,
    mcqCount: Int,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    studyLanguage: StudyLanguage,
    onChangeLanguage: (StudyLanguage) -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleCompleted: () -> Unit,
    onAskAiAboutChapter: (String) -> Unit,
    onStartChapterMcqTest: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = bilingualTitle(chapter.titleEn, chapter.titleHi, studyLanguage),
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1
                        )
                        Text(
                            text = "$className • $subjectName",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("chapter_detail_bookmark")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Save note",
                            tint = if (isBookmarked) SaffronGold else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onToggleCompleted,
                        modifier = Modifier.testTag("chapter_detail_complete")
                    ) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = "Mark chapter completed",
                            tint = if (isCompleted) SuccessEmerald else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    LanguageSelectorChips(selected = studyLanguage, onSelect = onChangeLanguage)
                }

                // Action Bar: Ask AI Teacher & Take Chapter MCQ Test
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onStartChapterMcqTest,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("chapter_start_mcq_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                        ) {
                            Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Chapter MCQs ($mcqCount)")
                        }
                        OutlinedButton(
                            onClick = { onAskAiAboutChapter(chapter.titleEn) },
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("chapter_ask_ai_button")
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = SaffronGold, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Ask AI Teacher")
                        }
                    }
                }

                // Optional Attached PDF card (if Admin attached a PDF)
                if (!chapter.pdfUri.isNullOrBlank()) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Icon(Icons.Filled.PictureAsPdf, contentDescription = "PDF Note", tint = MaterialTheme.colorScheme.tertiary)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = chapter.pdfTitle ?: "Attached Chapter PDF Notes",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                                Button(
                                    onClick = {
                                        runCatching {
                                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                                setDataAndType(Uri.parse(chapter.pdfUri), "application/pdf")
                                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                            }
                                            context.startActivity(intent)
                                        }
                                    }
                                ) {
                                    Text("Open PDF")
                                }
                            }
                        }
                    }
                }

                item { NoteSectionCard("1. Chapter Introduction • अध्याय परिचय", chapter.introduction) }
                item { NoteSectionCard("2. Complete Topic-wise Notes • विषयवार नोट्स", chapter.topicNotes) }
                item { NoteSectionCard("3. Important Facts • महत्वपूर्ण तथ्य", chapter.importantFacts) }
                item { NoteSectionCard("4. Important Dates & Events • प्रमुख तिथियाँ एवं घटनाएँ", chapter.datesAndEvents) }
                item { NoteSectionCard("5. Key Definitions • प्रमुख परिभाषाएँ", chapter.definitions) }
                item { NoteSectionCard("6. Tables & Comparisons • तालिकाएँ एवं तुलना", chapter.tablesAndComparisons) }
                item { NoteSectionCard("7. Examples • उदाहरण", chapter.examples) }
                item {
                    NoteSectionCard(
                        title = "8. Important Exam Points • परीक्षा उपयोगी बिंदु",
                        content = chapter.examPoints,
                        highlight = true
                    )
                }
                item { NoteSectionCard("9. Chapter Summary • अध्याय सारांश", chapter.summary) }
            }
        }
    }
}

@Composable
private fun NoteSectionCard(
    title: String,
    content: String,
    highlight: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (highlight) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Surface(
                color = if (highlight) RoyalBlue else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (highlight) androidx.compose.ui.graphics.Color.White else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                color = if (highlight) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal
            )
        }
    }
}
