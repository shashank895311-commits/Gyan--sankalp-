package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.TestSeriesType
import com.example.data.model.UserRole
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.CurrentAffairsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ProgressAndBookmarksScreen
import com.example.ui.screens.StudyExplorerScreen
import com.example.ui.screens.TestSeriesScreen
import com.example.ui.theme.GyanSankalpTheme
import com.example.ui.viewmodel.MainViewModel

enum class MainTab(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("Home", Icons.Filled.Home, Icons.Outlined.Home),
    STUDY("Study", Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook),
    AI_TEACHER("AI Guru", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome),
    TESTS("Tests", Icons.Filled.Quiz, Icons.Outlined.Quiz),
    AFFAIRS("News", Icons.Filled.Newspaper, Icons.Outlined.Newspaper),
    PROFILE("Profile", Icons.Filled.Person, Icons.Outlined.Person)
}

@Composable
fun GyanSankalpApp(
    viewModel: MainViewModel = viewModel()
) {
    val state by viewModel.appState.collectAsStateWithLifecycle()
    val authUiState by viewModel.authUiState.collectAsStateWithLifecycle()
    val aiMessages by viewModel.aiMessages.collectAsStateWithLifecycle()
    val isAiLoading by viewModel.isAiLoading.collectAsStateWithLifecycle()
    val aiError by viewModel.aiError.collectAsStateWithLifecycle()
    val activeTest by viewModel.activeTest.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var activeChapterId by remember { mutableStateOf<Int?>(null) }
    var showProgressHub by remember { mutableStateOf(false) }
    var progressHubInitialTab by remember { mutableIntStateOf(0) }
    var showAdminPanel by remember { mutableStateOf(false) }

    var studyInitialClassId by remember { mutableStateOf<Int?>(null) }
    var studyInitialSubjectId by remember { mutableStateOf<Int?>(null) }
    var studyFocusSearch by remember { mutableStateOf(false) }
    var testFilterType by remember { mutableStateOf<TestSeriesType?>(null) }
    var aiTopicPrompt by remember { mutableStateOf<String?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusBanner()
        }
    }

    GyanSankalpTheme(darkTheme = state.isDarkMode) {
        if (!state.isReady) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@GyanSankalpTheme
        }

        val currentStudent = state.currentStudent
        if (currentStudent == null) {
            AuthScreen(
                classes = state.classes,
                authUiState = authUiState,
                onLogin = viewModel::login,
                onRegister = viewModel::registerStudent,
                onClearError = viewModel::clearAuthError
            )
            return@GyanSankalpTheme
        }

        // Sub-screen 1: Admin Panel (role-gated)
        if (showAdminPanel && currentStudent.role == UserRole.ADMIN.name) {
            AdminPanelScreen(
                state = state,
                onAddClass = viewModel::adminAddClass,
                onAddSubject = viewModel::adminAddSubject,
                onSaveChapter = viewModel::adminSaveChapter,
                onDeleteChapter = viewModel::adminDeleteChapter,
                onAddMcq = viewModel::adminAddMcq,
                onDeleteMcq = viewModel::adminDeleteMcq,
                onSaveCurrentAffairs = viewModel::adminSaveCurrentAffairs,
                onDeleteCurrentAffairs = viewModel::adminDeleteCurrentAffairs,
                onDeleteStudent = viewModel::adminDeleteStudent,
                onBack = { showAdminPanel = false }
            )
            return@GyanSankalpTheme
        }

        // Sub-screen 2: Chapter Bilingual Notes Detail
        val openChapter = activeChapterId?.let { id -> state.chapters.find { it.id == id } }
        if (openChapter != null && activeTest == null) {
            val subjName = state.subjects.find { it.id == openChapter.subjectId }?.nameEn ?: "GS"
            val clsName = state.classes.find { it.id == openChapter.classId }?.nameEn ?: "Class"
            val mcqCount = state.mcqs.count { it.chapterId == openChapter.id }.let { if (it > 0) it else 10 }

            ChapterDetailScreen(
                chapter = openChapter,
                subjectName = subjName,
                className = clsName,
                mcqCount = mcqCount,
                isBookmarked = openChapter.id in state.bookmarkedChapterIds,
                isCompleted = openChapter.id in state.completedChapterIds,
                studyLanguage = state.studyLanguage,
                onChangeLanguage = viewModel::setStudyLanguage,
                onToggleBookmark = { viewModel.toggleBookmark(openChapter.id) },
                onToggleCompleted = { viewModel.toggleChapterCompleted(openChapter.id) },
                onAskAiAboutChapter = { topic ->
                    activeChapterId = null
                    aiTopicPrompt = "Explain $topic simply with key exam points"
                    currentTab = MainTab.AI_TEACHER
                },
                onStartChapterMcqTest = {
                    viewModel.startTestSession(
                        title = "${openChapter.titleEn} Quiz",
                        testType = TestSeriesType.CHAPTER_TEST,
                        chapterId = openChapter.id,
                        subjectId = openChapter.subjectId
                    )
                    currentTab = MainTab.TESTS
                },
                onBack = { activeChapterId = null }
            )
            return@GyanSankalpTheme
        }

        // Sub-screen 3: Progress & Bookmarks Dashboard (with BackHandler inside or via bottom/profile)
        if (showProgressHub) {
            androidx.activity.compose.BackHandler { showProgressHub = false }
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    ProgressAndBookmarksScreen(
                        state = state,
                        initialTab = progressHubInitialTab,
                        onOpenChapter = { id ->
                            showProgressHub = false
                            activeChapterId = id
                        },
                        onToggleBookmark = viewModel::toggleBookmark
                    )
                }
            }
            return@GyanSankalpTheme
        }

        // Main Adaptive Navigation (Bottom NavigationBar on Compact, NavigationRail on Medium/Expanded)
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 680.dp

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (!useRail && activeTest == null) {
                        NavigationBar(
                            modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            MainTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        currentTab = tab
                                        showProgressHub = false
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = tab.label,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag("nav_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail && activeTest == null) {
                        NavigationRail {
                            MainTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        currentTab = tab
                                        showProgressHub = false
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = { Text(tab.label, maxLines = 1) },
                                    modifier = Modifier.testTag("rail_${tab.name.lowercase()}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        when (currentTab) {
                            MainTab.HOME -> HomeDashboardScreen(
                                state = state,
                                onOpenSearch = {
                                    studyInitialClassId = null
                                    studyInitialSubjectId = null
                                    studyFocusSearch = true
                                    currentTab = MainTab.STUDY
                                },
                                onOpenClassMaterial = { clsId ->
                                    studyInitialClassId = clsId
                                    studyInitialSubjectId = null
                                    studyFocusSearch = false
                                    currentTab = MainTab.STUDY
                                },
                                onOpenSubject = { subjId ->
                                    studyInitialClassId = null
                                    studyInitialSubjectId = subjId
                                    studyFocusSearch = false
                                    currentTab = MainTab.STUDY
                                },
                                onOpenChapter = { chId -> activeChapterId = chId },
                                onOpenAiTeacher = { currentTab = MainTab.AI_TEACHER },
                                onOpenTestSeries = { type ->
                                    testFilterType = type
                                    currentTab = MainTab.TESTS
                                },
                                onStartDailyQuiz = {
                                    viewModel.startTestSession(
                                        title = TestSeriesType.DAILY_QUIZ.titleEn,
                                        testType = TestSeriesType.DAILY_QUIZ
                                    )
                                    currentTab = MainTab.TESTS
                                },
                                onOpenCurrentAffairs = { currentTab = MainTab.AFFAIRS },
                                onOpenProgress = {
                                    progressHubInitialTab = 0
                                    showProgressHub = true
                                },
                                onOpenBookmarks = {
                                    progressHubInitialTab = 1
                                    showProgressHub = true
                                },
                                onOpenAdminPanel = { showAdminPanel = true },
                                onToggleDarkMode = viewModel::toggleDarkMode
                            )

                            MainTab.STUDY -> StudyExplorerScreen(
                                state = state,
                                initialClassId = studyInitialClassId,
                                initialSubjectId = studyInitialSubjectId,
                                initialFocusSearch = studyFocusSearch,
                                onOpenChapter = { chId -> activeChapterId = chId },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onChangeLanguage = viewModel::setStudyLanguage
                            )

                            MainTab.AI_TEACHER -> AiTeacherScreen(
                                messages = aiMessages,
                                isLoading = isAiLoading,
                                errorMessage = aiError,
                                firebaseNotice = viewModel.aiFirebaseNotice,
                                studyLanguage = state.studyLanguage,
                                initialTopicPrompt = aiTopicPrompt,
                                onChangeLanguage = viewModel::setStudyLanguage,
                                onSendPrompt = viewModel::askAiTeacher,
                                onClearError = viewModel::clearAiError
                            )

                            MainTab.TESTS -> TestSeriesScreen(
                                state = state,
                                activeTest = activeTest,
                                initialFilterType = testFilterType,
                                onStartTest = { title, type, chId, subjId ->
                                    viewModel.startTestSession(title, type, chId, subjId)
                                },
                                onSelectAnswer = viewModel::selectAnswer,
                                onJumpToQuestion = viewModel::jumpToQuestion,
                                onTickTimer = viewModel::tickTestTimer,
                                onSubmitTest = viewModel::submitActiveTest,
                                onCloseTest = viewModel::closeActiveTest,
                                onChangeLanguage = viewModel::setStudyLanguage
                            )

                            MainTab.AFFAIRS -> CurrentAffairsScreen(
                                itemsList = state.currentAffairs,
                                studyLanguage = state.studyLanguage
                            )

                            MainTab.PROFILE -> ProfileScreen(
                                state = state,
                                onUpdateProfile = viewModel::updateStudentProfile,
                                onToggleDarkMode = viewModel::toggleDarkMode,
                                onOpenAdminPanel = { showAdminPanel = true },
                                onLogout = viewModel::logout
                            )
                        }
                    }
                }
            }
        }
    }
}
