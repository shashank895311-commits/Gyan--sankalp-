package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.ChapterEntity
import com.example.data.local.SubjectEntity
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.LanguageSelectorChips
import com.example.ui.components.bilingualTitle
import com.example.ui.components.subjectIconForKey
import com.example.ui.theme.SaffronGold
import com.example.ui.theme.SuccessEmerald
import com.example.ui.viewmodel.MainDashboardState

@Composable
fun StudyExplorerScreen(
    state: MainDashboardState,
    initialClassId: Int?,
    initialSubjectId: Int?,
    initialFocusSearch: Boolean,
    onOpenChapter: (Int) -> Unit,
    onToggleBookmark: (Int) -> Unit,
    onChangeLanguage: (com.example.data.model.StudyLanguage) -> Unit
) {
    var selectedTab by remember(initialClassId, initialSubjectId, initialFocusSearch) {
        mutableIntStateOf(
            when {
                initialFocusSearch -> 2
                initialSubjectId != null -> 1
                else -> 0
            }
        )
    }
    var selectedClassId by remember(initialClassId) { mutableStateOf(initialClassId) }
    var selectedSubjectId by remember(initialSubjectId) { mutableStateOf(initialSubjectId) }
    var searchQuery by remember { mutableStateOf("") }
    var onlyImportantOrPyq by remember { mutableStateOf(false) }

    val filteredChapters = remember(state.chapters, selectedTab, selectedClassId, selectedSubjectId, searchQuery, onlyImportantOrPyq) {
        state.chapters.filter { ch ->
            val matchesClass = if (selectedTab == 0 && selectedClassId != null) ch.classId == selectedClassId else true
            val matchesSubject = if (selectedSubjectId != null) ch.subjectId == selectedSubjectId else true
            val matchesPyq = if (onlyImportantOrPyq) ch.isImportantQuestionSet || !ch.pyqExamTag.isNullOrBlank() else true
            val q = searchQuery.trim().lowercase()
            val matchesQuery = if (q.isBlank()) true else {
                ch.titleEn.lowercase().contains(q) ||
                    ch.titleHi.lowercase().contains(q) ||
                    ch.topicNotes.lowercase().contains(q) ||
                    ch.importantFacts.lowercase().contains(q) ||
                    ch.datesAndEvents.lowercase().contains(q) ||
                    ch.examPoints.lowercase().contains(q)
            }
            matchesClass && matchesSubject && matchesPyq && matchesQuery
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize()
        ) {
            Surface(color = MaterialTheme.colorScheme.surface, tonalElevation = 2.dp) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Study Material & GS Library",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LanguageSelectorChips(selected = state.studyLanguage, onSelect = onChangeLanguage)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search topics, dates, articles, science...") },
                        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search") },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("study_search_input")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    TabRow(selectedTabIndex = selectedTab) {
                        Tab(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0; onlyImportantOrPyq = false },
                            text = { Text("Class 6–12") }
                        )
                        Tab(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1; selectedClassId = null; onlyImportantOrPyq = false },
                            text = { Text("20 GS Subjects") }
                        )
                        Tab(
                            selected = selectedTab == 2,
                            onClick = { selectedTab = 2; selectedClassId = null; selectedSubjectId = null; onlyImportantOrPyq = true },
                            text = { Text("PYQ & Imp.") }
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (selectedTab == 0) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedClassId == null,
                                    onClick = { selectedClassId = null },
                                    label = { Text("All Classes") }
                                )
                            }
                            items(state.classes, key = { it.id }) { cls ->
                                FilterChip(
                                    selected = selectedClassId == cls.id,
                                    onClick = { selectedClassId = cls.id },
                                    label = { Text("${cls.nameEn} (${cls.nameHi})") }
                                )
                            }
                        }
                    }
                }

                if (selectedTab == 1) {
                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            item {
                                FilterChip(
                                    selected = selectedSubjectId == null,
                                    onClick = { selectedSubjectId = null },
                                    label = { Text("All 20 Subjects") }
                                )
                            }
                            items(state.subjects, key = { it.id }) { subject: SubjectEntity ->
                                val selected = selectedSubjectId == subject.id
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedSubjectId = if (selected) null else subject.id },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = subjectIconForKey(subject.iconKey),
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    },
                                    label = { Text(subject.nameEn) }
                                )
                            }
                        }
                    }

                    if (selectedSubjectId == null && searchQuery.isBlank()) {
                        items(state.subjects, key = { "subj_card_${it.id}" }) { subject ->
                            val accent = Color(subject.accentColorHex)
                            val chCount = state.chapters.count { it.subjectId == subject.id }
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .testTag("subject_list_card_${subject.id}")
                                    .clickable { selectedSubjectId = subject.id },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(46.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(accent.copy(alpha = 0.14f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = subjectIconForKey(subject.iconKey),
                                            contentDescription = subject.nameEn,
                                            tint = accent
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = bilingualTitle(subject.nameEn, subject.nameHi, state.studyLanguage),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = subject.descriptionBilingual,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    AssistChip(onClick = { selectedSubjectId = subject.id }, label = { Text("$chCount Ch") })
                                }
                            }
                        }
                    }
                }

                if (selectedTab != 1 || selectedSubjectId != null || searchQuery.isNotBlank()) {
                    if (filteredChapters.isEmpty()) {
                        item {
                            EmptyStateCard(
                                icon = Icons.Filled.Search,
                                title = "No matching chapters found",
                                description = "Try clearing filters or searching another GS keyword."
                            )
                        }
                    } else {
                        items(filteredChapters, key = { it.id }) { chapter: ChapterEntity ->
                            val cls = state.classes.find { it.id == chapter.classId }
                            val subj = state.subjects.find { it.id == chapter.subjectId }
                            val isBookmarked = chapter.id in state.bookmarkedChapterIds
                            val isCompleted = chapter.id in state.completedChapterIds

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .testTag("chapter_card_${chapter.id}")
                                    .clickable { onOpenChapter(chapter.id) },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Surface(
                                                color = MaterialTheme.colorScheme.primaryContainer,
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Text(
                                                    text = "${cls?.nameEn ?: "GS"} • ${subj?.nameEn ?: ""}",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                )
                                            }
                                            if (isCompleted) {
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Icon(
                                                    imageVector = Icons.Filled.CheckCircle,
                                                    contentDescription = "Completed",
                                                    tint = SuccessEmerald,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                        IconButton(
                                            onClick = { onToggleBookmark(chapter.id) },
                                            modifier = Modifier.testTag("bookmark_btn_${chapter.id}")
                                        ) {
                                            Icon(
                                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                                contentDescription = "Bookmark chapter",
                                                tint = if (isBookmarked) SaffronGold else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    Text(
                                        text = bilingualTitle(chapter.titleEn, chapter.titleHi, state.studyLanguage),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = chapter.introduction,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    if (!chapter.pyqExamTag.isNullOrBlank()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "Exam Relevance: ${chapter.pyqExamTag}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.tertiary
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
