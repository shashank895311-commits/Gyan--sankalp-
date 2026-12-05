package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ChapterEntity
import com.example.data.local.CurrentAffairsEntity
import com.example.data.local.GyanSankalpDatabase
import com.example.data.local.McqEntity
import com.example.data.local.SchoolClassEntity
import com.example.data.local.StudentEntity
import com.example.data.local.SubjectEntity
import com.example.data.local.TestAttemptEntity
import com.example.data.local.UserPreferences
import com.example.data.model.AiMode
import com.example.data.model.StudyLanguage
import com.example.data.model.TestSeriesType
import com.example.data.repository.AiTeacherRepository
import com.example.data.repository.EducationRepository
import com.example.data.repository.PlaceholderAiTeacherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AiChatMessage(
    val id: Long = System.currentTimeMillis(),
    val isUser: Boolean,
    val mode: AiMode,
    val text: String
)

data class ActiveTestSession(
    val title: String,
    val testType: TestSeriesType,
    val subjectId: Int? = null,
    val questions: List<McqEntity>,
    val selectedAnswers: Map<Int, Int> = emptyMap(),
    val currentIndex: Int = 0,
    val remainingSeconds: Int = 900,
    val isSubmitted: Boolean = false,
    val startedAtMillis: Long = System.currentTimeMillis()
)

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

data class MainDashboardState(
    val isReady: Boolean = false,
    val currentStudent: StudentEntity? = null,
    val classes: List<SchoolClassEntity> = emptyList(),
    val subjects: List<SubjectEntity> = emptyList(),
    val chapters: List<ChapterEntity> = emptyList(),
    val mcqs: List<McqEntity> = emptyList(),
    val currentAffairs: List<CurrentAffairsEntity> = emptyList(),
    val allStudents: List<StudentEntity> = emptyList(),
    val bookmarkedChapterIds: Set<Int> = emptySet(),
    val completedChapterIds: Set<Int> = emptySet(),
    val testAttempts: List<TestAttemptEntity> = emptyList(),
    val isDarkMode: Boolean = false,
    val studyLanguage: StudyLanguage = StudyLanguage.BILINGUAL
)

class MainViewModel @JvmOverloads constructor(
    application: Application
) : AndroidViewModel(application) {

    private val db = GyanSankalpDatabase.getInstance(application)
    private val prefs = UserPreferences(application)
    private val repository = EducationRepository(db, prefs)
    private val aiRepository: AiTeacherRepository = PlaceholderAiTeacherRepository()

    val aiFirebaseNotice: String = aiRepository.requiresFirebaseNotice

    private val _isSeeded = MutableStateFlow(false)
    private val _authUiState = MutableStateFlow(AuthUiState())
    val authUiState: StateFlow<AuthUiState> = _authUiState.asStateFlow()

    private val _aiMessages = MutableStateFlow<List<AiChatMessage>>(
        listOf(
            AiChatMessage(
                id = 1L,
                isUser = false,
                mode = AiMode.ASK_DOUBT,
                text = "[Sample AI Response — Firebase Required]\nNamaste! Main aapka Gyan Sankalp AI Teacher hoon. Aap mujhse History, Geography, Polity, Constitution, Economy ya Science ke kisi bhi topic par Hindi ya English mein prashn pooch sakte hain, short notes banwa sakte hain, ya MCQs generate kar sakte hain."
            )
        )
    )
    val aiMessages: StateFlow<List<AiChatMessage>> = _aiMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    private val _aiError = MutableStateFlow<String?>(null)
    val aiError: StateFlow<String?> = _aiError.asStateFlow()

    private val _activeTest = MutableStateFlow<ActiveTestSession?>(null)
    val activeTest: StateFlow<ActiveTestSession?> = _activeTest.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    @Suppress("UNCHECKED_CAST")
    val appState: StateFlow<MainDashboardState> = combine(
        _isSeeded,
        repository.currentStudent,
        repository.classes,
        repository.subjects,
        repository.chapters,
        repository.mcqs,
        repository.currentAffairs,
        repository.allStudents,
        repository.currentBookmarks,
        repository.currentProgress,
        repository.currentTestAttempts,
        repository.isDarkMode,
        repository.studyLanguage
    ) { args ->
        val ready = args[0] as Boolean
        val student = args[1] as StudentEntity?
        val classes = args[2] as List<SchoolClassEntity>
        val subjects = args[3] as List<SubjectEntity>
        val chapters = args[4] as List<ChapterEntity>
        val mcqs = args[5] as List<McqEntity>
        val affairs = args[6] as List<CurrentAffairsEntity>
        val students = args[7] as List<StudentEntity>
        val bookmarks = args[8] as List<com.example.data.local.BookmarkEntity>
        val progress = args[9] as List<com.example.data.local.ProgressEntity>
        val attempts = args[10] as List<TestAttemptEntity>
        val dark = args[11] as Boolean
        val lang = args[12] as StudyLanguage

        MainDashboardState(
            isReady = ready,
            currentStudent = student,
            classes = classes,
            subjects = subjects,
            chapters = chapters,
            mcqs = mcqs,
            currentAffairs = affairs,
            allStudents = students,
            bookmarkedChapterIds = bookmarks.map { it.chapterId }.toSet(),
            completedChapterIds = progress.filter { it.completed }.map { it.chapterId }.toSet(),
            testAttempts = attempts,
            isDarkMode = dark,
            studyLanguage = lang
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = MainDashboardState()
    )

    init {
        viewModelScope.launch {
            repository.initializeCurriculum()
            _isSeeded.value = true
        }
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun clearAuthError() {
        _authUiState.value = _authUiState.value.copy(error = null)
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true, error = null)
            val result = repository.login(email, password)
            _authUiState.value = result.fold(
                onSuccess = { AuthUiState(isLoading = false, error = null) },
                onFailure = { AuthUiState(isLoading = false, error = it.message ?: "Login failed") }
            )
        }
    }

    fun registerStudent(
        fullName: String,
        email: String,
        password: String,
        selectedClassId: Int,
        targetExam: String,
        language: StudyLanguage
    ) {
        viewModelScope.launch {
            _authUiState.value = AuthUiState(isLoading = true, error = null)
            val result = repository.registerStudent(
                fullName = fullName,
                email = email,
                password = password,
                selectedClassId = selectedClassId,
                targetExam = targetExam,
                language = language
            )
            _authUiState.value = result.fold(
                onSuccess = { AuthUiState(isLoading = false, error = null) },
                onFailure = { AuthUiState(isLoading = false, error = it.message ?: "Registration failed") }
            )
        }
    }

    fun logout() {
        viewModelScope.launch {
            _activeTest.value = null
            repository.logout()
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch { repository.setDarkMode(enabled) }
    }

    fun setStudyLanguage(language: StudyLanguage) {
        viewModelScope.launch {
            repository.setStudyLanguage(language)
            appState.value.currentStudent?.let { student ->
                repository.updateStudentProfile(student.copy(preferredLanguage = language.name))
            }
        }
    }

    fun updateStudentProfile(fullName: String, classId: Int, targetExam: String, language: StudyLanguage) {
        val current = appState.value.currentStudent ?: return
        viewModelScope.launch {
            repository.updateStudentProfile(
                current.copy(
                    fullName = fullName.trim().ifBlank { current.fullName },
                    selectedClassId = classId,
                    targetExam = targetExam,
                    preferredLanguage = language.name
                )
            )
            _statusBanner.value = "Profile updated successfully"
        }
    }

    fun toggleBookmark(chapterId: Int) {
        val student = appState.value.currentStudent ?: return
        val currently = chapterId in appState.value.bookmarkedChapterIds
        viewModelScope.launch {
            repository.toggleBookmark(student.id, chapterId, currently)
            _statusBanner.value = if (currently) "Removed from Saved Notes" else "Saved to Bookmarks"
        }
    }

    fun toggleChapterCompleted(chapterId: Int) {
        val student = appState.value.currentStudent ?: return
        val currently = chapterId in appState.value.completedChapterIds
        viewModelScope.launch {
            repository.setChapterCompleted(student.id, chapterId, !currently)
            _statusBanner.value = if (!currently) "Chapter marked as Completed!" else "Chapter marked as In Progress"
        }
    }

    // --- AI Teacher ---
    fun askAiTeacher(query: String, mode: AiMode, topicContext: String? = null) {
        val clean = query.trim()
        if (clean.isBlank()) {
            _aiError.value = "Please enter a question or topic."
            return
        }
        _aiError.value = null
        val userMsg = AiChatMessage(isUser = true, mode = mode, text = clean)
        _aiMessages.value = _aiMessages.value + userMsg
        _isAiLoading.value = true

        viewModelScope.launch {
            val result = aiRepository.askAiTeacher(
                query = clean,
                mode = mode,
                language = appState.value.studyLanguage,
                topicContext = topicContext
            )
            _isAiLoading.value = false
            result.fold(
                onSuccess = { reply ->
                    _aiMessages.value = _aiMessages.value + AiChatMessage(
                        id = System.currentTimeMillis() + 1,
                        isUser = false,
                        mode = mode,
                        text = reply
                    )
                },
                onFailure = { err ->
                    _aiError.value = err.message ?: "Unable to generate AI response."
                }
            )
        }
    }

    fun clearAiError() {
        _aiError.value = null
    }

    // --- Test Series & Quiz Engine ---
    fun startTestSession(
        title: String,
        testType: TestSeriesType,
        chapterId: Int? = null,
        subjectId: Int? = null
    ) {
        val allMcqs = appState.value.mcqs
        val filtered = when {
            chapterId != null -> {
                val chapterSpecific = allMcqs.filter { it.chapterId == chapterId }
                if (chapterSpecific.isNotEmpty()) chapterSpecific else allMcqs.take(10)
            }
            subjectId != null -> {
                val subjectSpecific = allMcqs.filter { it.subjectId == subjectId }
                if (subjectSpecific.isNotEmpty()) subjectSpecific else allMcqs.take(10)
            }
            testType == TestSeriesType.DAILY_QUIZ -> {
                val daily = allMcqs.filter { it.testType == TestSeriesType.DAILY_QUIZ.name }
                if (daily.size >= 20) daily.take(20) else (daily + allMcqs).distinctBy { it.id }.take(20)
            }
            else -> {
                val typeMatched = allMcqs.filter { it.testType == testType.name }
                (typeMatched + allMcqs).distinctBy { it.id }.take(15)
            }
        }
        if (filtered.isEmpty()) {
            _statusBanner.value = "No questions available yet for this test."
            return
        }
        _activeTest.value = ActiveTestSession(
            title = title,
            testType = testType,
            subjectId = subjectId,
            questions = filtered,
            remainingSeconds = testType.durationMinutes * 60
        )
    }

    fun selectAnswer(questionIndex: Int, optionIndex: Int) {
        val session = _activeTest.value ?: return
        if (session.isSubmitted) return
        val updated = session.selectedAnswers.toMutableMap().apply { put(questionIndex, optionIndex) }
        _activeTest.value = session.copy(selectedAnswers = updated)
    }

    fun jumpToQuestion(index: Int) {
        val session = _activeTest.value ?: return
        if (index in session.questions.indices) {
            _activeTest.value = session.copy(currentIndex = index)
        }
    }

    fun tickTestTimer() {
        val session = _activeTest.value ?: return
        if (session.isSubmitted) return
        if (session.remainingSeconds > 1) {
            _activeTest.value = session.copy(remainingSeconds = session.remainingSeconds - 1)
        } else {
            submitActiveTest()
        }
    }

    fun submitActiveTest() {
        val session = _activeTest.value ?: return
        if (session.isSubmitted) return
        var correct = 0
        var wrong = 0
        var skipped = 0
        session.questions.forEachIndexed { idx, q ->
            val ans = session.selectedAnswers[idx]
            when {
                ans == null -> skipped++
                ans == q.correctIndex -> correct++
                else -> wrong++
            }
        }
        val total = session.questions.size
        val scorePercent = if (total > 0) (correct * 100) / total else 0
        val spent = ((System.currentTimeMillis() - session.startedAtMillis) / 1000L).toInt().coerceAtLeast(1)

        _activeTest.value = session.copy(isSubmitted = true)

        val student = appState.value.currentStudent ?: return
        viewModelScope.launch {
            repository.saveTestAttempt(
                TestAttemptEntity(
                    studentId = student.id,
                    testTitle = session.title,
                    testType = session.testType.name,
                    subjectId = session.subjectId,
                    totalQuestions = total,
                    correctCount = correct,
                    wrongCount = wrong,
                    skippedCount = skipped,
                    scorePercent = scorePercent,
                    timeSpentSeconds = spent
                )
            )
        }
    }

    fun closeActiveTest() {
        _activeTest.value = null
    }

    // --- Admin Actions ---
    fun adminAddClass(nameEn: String, nameHi: String, orderIndex: Int) {
        viewModelScope.launch {
            repository.addClass(nameEn, nameHi, orderIndex)
            _statusBanner.value = "Class added: $nameEn"
        }
    }

    fun adminAddSubject(nameEn: String, nameHi: String, category: String, description: String) {
        viewModelScope.launch {
            repository.addSubject(nameEn, nameHi, category, description)
            _statusBanner.value = "Subject added: $nameEn"
        }
    }

    fun adminSaveChapter(chapter: ChapterEntity) {
        viewModelScope.launch {
            repository.saveChapter(chapter)
            _statusBanner.value = "Chapter saved: ${chapter.titleEn}"
        }
    }

    fun adminDeleteChapter(chapterId: Int) {
        viewModelScope.launch {
            repository.deleteChapter(chapterId)
            _statusBanner.value = "Chapter deleted"
        }
    }

    fun adminAddMcq(mcq: McqEntity) {
        viewModelScope.launch {
            repository.addMcq(mcq)
            _statusBanner.value = "MCQ added to bank"
        }
    }

    fun adminDeleteMcq(mcqId: Int) {
        viewModelScope.launch {
            repository.deleteMcq(mcqId)
            _statusBanner.value = "MCQ deleted"
        }
    }

    fun adminSaveCurrentAffairs(item: CurrentAffairsEntity) {
        viewModelScope.launch {
            repository.saveCurrentAffairs(item)
            _statusBanner.value = "Current Affairs published"
        }
    }

    fun adminDeleteCurrentAffairs(id: Int) {
        viewModelScope.launch {
            repository.deleteCurrentAffairs(id)
            _statusBanner.value = "Current Affairs item removed"
        }
    }

    fun adminDeleteStudent(id: Int) {
        val currentId = appState.value.currentStudent?.id
        if (id == currentId) {
            _statusBanner.value = "Cannot delete the currently active admin account"
            return
        }
        viewModelScope.launch {
            repository.deleteStudent(id)
            _statusBanner.value = "Student removed"
        }
    }
}
