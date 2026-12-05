package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ChapterEntity
import com.example.data.local.SchoolClassEntity
import com.example.data.local.SubjectEntity
import com.example.data.model.StudyLanguage
import com.example.data.model.TestSeriesType
import com.example.data.model.UserRole
import com.example.ui.components.MetricPill
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.bilingualTitle
import com.example.ui.components.subjectIconForKey
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.RoyalBlue
import com.example.ui.theme.SaffronGold
import com.example.ui.theme.SuccessEmerald
import com.example.ui.viewmodel.MainDashboardState

private data class QuickModuleItem(
    val tag: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Color,
    val onClick: () -> Unit
)

@Composable
fun HomeDashboardScreen(
    state: MainDashboardState,
    onOpenSearch: () -> Unit,
    onOpenClassMaterial: (Int?) -> Unit,
    onOpenSubject: (Int) -> Unit,
    onOpenChapter: (Int) -> Unit,
    onOpenAiTeacher: () -> Unit,
    onOpenTestSeries: (TestSeriesType?) -> Unit,
    onStartDailyQuiz: () -> Unit,
    onOpenCurrentAffairs: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenAdminPanel: () -> Unit,
    onToggleDarkMode: (Boolean) -> Unit
) {
    val student = state.currentStudent
    val isAdmin = student?.role == UserRole.ADMIN.name
    val avgScore = if (state.testAttempts.isEmpty()) 0 else state.testAttempts.map { it.scorePercent }.average().toInt()
    val completedCount = state.completedChapterIds.size
    val totalChapters = state.chapters.size.coerceAtLeast(1)

    val quickModules = buildList {
        add(QuickModuleItem("grid_class_6_12", "Class 6–12", "कक्षा 6 से 12", Icons.Filled.School, RoyalBlue) { onOpenClassMaterial(student?.selectedClassId) })
        add(QuickModuleItem("grid_gs_notes", "Complete GS", "संपूर्ण GS नोट्स", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF0284C7)) { onOpenClassMaterial(null) })
        add(QuickModuleItem("grid_ai_teacher", "AI Teacher", "AI शिक्षक", Icons.Filled.AutoAwesome, SaffronGold, onOpenAiTeacher))
        add(QuickModuleItem("grid_chapter_mcq", "Chapter MCQs", "अध्याय क्विज़", Icons.Filled.Quiz, Color(0xFF4338CA)) { onOpenTestSeries(TestSeriesType.CHAPTER_TEST) })
        add(QuickModuleItem("grid_current_affairs", "Current Affairs", "समसामयिकी", Icons.Filled.Newspaper, SuccessEmerald, onOpenCurrentAffairs))
        add(QuickModuleItem("grid_mock_tests", "Mock Tests", "मॉक टेस्ट", Icons.AutoMirrored.Filled.Assignment, Color(0xFF0369A1)) { onOpenTestSeries(TestSeriesType.MONTHLY_MOCK) })
        add(QuickModuleItem("grid_pyq", "PYQ Papers", "पिछले प्रश्न", Icons.Filled.History, Color(0xFF7C3AED)) { onOpenTestSeries(TestSeriesType.PYQ_TEST) })
        add(QuickModuleItem("grid_important_q", "Important Qs", "महत्वपूर्ण प्रश्न", Icons.Filled.Star, Color(0xFFBE123C)) { onOpenTestSeries(TestSeriesType.IMPORTANT_TEST) })
        add(QuickModuleItem("grid_progress", "My Progress", "प्रगति डैशबोर्ड", Icons.Filled.TrendingUp, SuccessEmerald, onOpenProgress))
        add(QuickModuleItem("grid_bookmarks", "Saved Notes", "बुकमार्क", Icons.Filled.Bookmark, SaffronGold, onOpenBookmarks))
        if (isAdmin) {
            add(QuickModuleItem("grid_admin", "Admin Panel", "एडमिन पैनल", Icons.Filled.AdminPanelSettings, NavyPrimary, onOpenAdminPanel))
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Navy Banner Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(NavyPrimary, RoyalBlue))
                        )
                        .padding(horizontal = 16.dp, vertical = 18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Namaste, ${student?.fullName ?: "Learner"}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "GYAN SANKALP • ${student?.targetExam ?: "SSC / UPSC"} Prep",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                            }
                            IconButton(
                                onClick = { onToggleDarkMode(!state.isDarkMode) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.14f))
                                    .testTag("toggle_theme_button")
                            ) {
                                Icon(
                                    imageVector = if (state.isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                    contentDescription = "Toggle Dark or Light Mode",
                                    tint = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Search Bar Pill
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .testTag("dashboard_search_bar")
                                .clickable(onClick = onOpenSearch)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 14.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Search,
                                    contentDescription = "Search notes and topics",
                                    tint = NavyPrimary
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Search GS notes, dates, articles, PYQs...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF64748B),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Image(
                            painter = painterResource(id = R.drawable.img_hero_banner),
                            contentDescription = "Gyan Sankalp learning illustration",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                    }
                }
            }

            // Student Snapshot Metrics
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricPill(
                        label = "Chapters Done",
                        value = "$completedCount/$totalChapters",
                        accent = RoyalBlue,
                        modifier = Modifier.weight(1f)
                    )
                    MetricPill(
                        label = "Avg Score",
                        value = "$avgScore%",
                        accent = SuccessEmerald,
                        modifier = Modifier.weight(1f)
                    )
                    MetricPill(
                        label = "Saved",
                        value = "${state.bookmarkedChapterIds.size}",
                        accent = SaffronGold,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Daily 20-Q Quiz CTA
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(18.dp)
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
                                text = "Daily 20-Question GS Quiz",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "SSC, Railway, UPSC & Police pattern • Bilingual with explanations",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = onStartDailyQuiz,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("start_daily_quiz_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                        ) {
                            Text("Start")
                        }
                    }
                }
            }

            // Class 6-12 Quick Switcher
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeaderRow(
                        title = "Class 6 to 12 Study Material",
                        subtitle = "कक्षा 6 से कक्षा 12 तक संपूर्ण पाठ्यक्रम",
                        actionText = "View All",
                        onActionClick = { onOpenClassMaterial(null) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(state.classes, key = { it.id }) { cls: SchoolClassEntity ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (cls.id == student?.selectedClassId) RoyalBlue else MaterialTheme.colorScheme.surface,
                                tonalElevation = 2.dp,
                                modifier = Modifier
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .testTag("class_pill_${cls.orderIndex}")
                                    .clickable { onOpenClassMaterial(cls.id) }
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                ) {
                                    Text(
                                        text = bilingualTitle(cls.nameEn, cls.nameHi, state.studyLanguage),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (cls.id == student?.selectedClassId) Color.White else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // All 12 Core Features Quick Grid (2-column clean cards)
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeaderRow(
                        title = "Explore Platform Sections",
                        subtitle = "All study, AI, test & progress tools"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    quickModules.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { mod ->
                                Card(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .testTag(mod.tag)
                                        .clickable(onClick = mod.onClick),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(42.dp)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(mod.tint.copy(alpha = 0.14f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = mod.icon,
                                                contentDescription = mod.title,
                                                tint = mod.tint
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = mod.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = mod.subtitle,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            // Featured GS Subjects Row
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeaderRow(
                        title = "20 Complete GS Subjects",
                        subtitle = "History, Geography, Polity, Science & GK",
                        actionText = "See All 20",
                        onActionClick = { onOpenClassMaterial(null) }
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(state.subjects.take(10), key = { it.id }) { subject: SubjectEntity ->
                            val accent = Color(subject.accentColorHex)
                            Card(
                                modifier = Modifier
                                    .width(175.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .testTag("featured_subject_${subject.id}")
                                    .clickable { onOpenSubject(subject.id) },
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(accent.copy(alpha = 0.14f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = subjectIconForKey(subject.iconKey),
                                            contentDescription = subject.nameEn,
                                            tint = accent
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = subject.nameEn,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = subject.nameHi,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Recommended Chapters
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    SectionHeaderRow(
                        title = "High-Yield GS Chapters",
                        subtitle = "NCERT + Competitive Exam Format"
                    )
                }
            }

            items(state.chapters.take(5), key = { it.id }) { chapter: ChapterEntity ->
                val subj = state.subjects.find { it.id == chapter.subjectId }
                val cls = state.classes.find { it.id == chapter.classId }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .testTag("home_chapter_card_${chapter.id}")
                        .clickable { onOpenChapter(chapter.id) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${cls?.nameEn ?: "GS"} • ${subj?.nameEn ?: ""}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (chapter.id in state.completedChapterIds) {
                                Text(
                                    text = "Completed",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SuccessEmerald
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = bilingualTitle(chapter.titleEn, chapter.titleHi, state.studyLanguage),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = chapter.introduction,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}
