package com.example.data.repository

import com.example.data.local.BookmarkEntity
import com.example.data.local.ChapterEntity
import com.example.data.local.CurrentAffairsEntity
import com.example.data.local.GyanSankalpDatabase
import com.example.data.local.McqEntity
import com.example.data.local.ProgressEntity
import com.example.data.local.SchoolClassEntity
import com.example.data.local.StudentEntity
import com.example.data.local.SubjectEntity
import com.example.data.local.TestAttemptEntity
import com.example.data.local.UserPreferences
import com.example.data.model.StudyLanguage
import com.example.data.seed.CurriculumSeeder
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf

class EducationRepository(
    private val db: GyanSankalpDatabase,
    private val prefs: UserPreferences
) {
    val classes: Flow<List<SchoolClassEntity>> = db.schoolClassDao().observeAll()
    val subjects: Flow<List<SubjectEntity>> = db.subjectDao().observeAll()
    val chapters: Flow<List<ChapterEntity>> = db.chapterDao().observeAll()
    val mcqs: Flow<List<McqEntity>> = db.mcqDao().observeAll()
    val currentAffairs: Flow<List<CurrentAffairsEntity>> = db.currentAffairsDao().observeAll()
    val allStudents: Flow<List<StudentEntity>> = db.studentDao().observeAll()

    val loggedInStudentId: Flow<Int?> = prefs.loggedInStudentId
    val isDarkMode: Flow<Boolean> = prefs.isDarkMode
    val studyLanguage: Flow<StudyLanguage> = prefs.studyLanguage

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentStudent: Flow<StudentEntity?> = prefs.loggedInStudentId.flatMapLatest { id ->
        if (id == null) flowOf(null) else db.studentDao().observeById(id)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentBookmarks: Flow<List<BookmarkEntity>> = prefs.loggedInStudentId.flatMapLatest { id ->
        if (id == null) flowOf(emptyList()) else db.bookmarkDao().observeForStudent(id)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentProgress: Flow<List<ProgressEntity>> = prefs.loggedInStudentId.flatMapLatest { id ->
        if (id == null) flowOf(emptyList()) else db.progressDao().observeForStudent(id)
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val currentTestAttempts: Flow<List<TestAttemptEntity>> = prefs.loggedInStudentId.flatMapLatest { id ->
        if (id == null) flowOf(emptyList()) else db.testAttemptDao().observeForStudent(id)
    }

    suspend fun initializeCurriculum() {
        CurriculumSeeder.ensureSeeded(db)
    }

    suspend fun setDarkMode(enabled: Boolean) = prefs.setDarkMode(enabled)

    suspend fun setStudyLanguage(language: StudyLanguage) = prefs.setStudyLanguage(language)

    suspend fun login(email: String, password: String): Result<StudentEntity> {
        val trimmedEmail = email.trim()
        if (trimmedEmail.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Email and password are required."))
        }
        val student = db.studentDao().findByEmail(trimmedEmail)
            ?: return Result.failure(IllegalArgumentException("No account found with this email."))
        val expectedHash = CurriculumSeeder.hashPassword(password)
        if (student.passwordHash != expectedHash) {
            return Result.failure(IllegalArgumentException("Incorrect password. Please try again."))
        }
        prefs.setLoggedInStudentId(student.id)
        val lang = StudyLanguage.entries.firstOrNull { it.name == student.preferredLanguage }
            ?: StudyLanguage.BILINGUAL
        prefs.setStudyLanguage(lang)
        return Result.success(student)
    }

    suspend fun registerStudent(
        fullName: String,
        email: String,
        password: String,
        selectedClassId: Int,
        targetExam: String,
        language: StudyLanguage
    ): Result<StudentEntity> {
        val cleanName = fullName.trim()
        val cleanEmail = email.trim()
        if (cleanName.length < 2) return Result.failure(IllegalArgumentException("Enter your full name."))
        if (!cleanEmail.contains("@")) return Result.failure(IllegalArgumentException("Enter a valid email address."))
        if (password.length < 6) return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
        val existing = db.studentDao().findByEmail(cleanEmail)
        if (existing != null) {
            return Result.failure(IllegalArgumentException("An account with this email already exists."))
        }
        val entity = StudentEntity(
            fullName = cleanName,
            email = cleanEmail,
            passwordHash = CurriculumSeeder.hashPassword(password),
            selectedClassId = selectedClassId,
            targetExam = targetExam,
            preferredLanguage = language.name,
            role = "STUDENT"
        )
        val newId = db.studentDao().insert(entity).toInt()
        val saved = entity.copy(id = newId)
        prefs.setLoggedInStudentId(newId)
        prefs.setStudyLanguage(language)
        return Result.success(saved)
    }

    suspend fun logout() {
        prefs.setLoggedInStudentId(null)
    }

    suspend fun updateStudentProfile(student: StudentEntity) {
        db.studentDao().update(student)
        val lang = StudyLanguage.entries.firstOrNull { it.name == student.preferredLanguage }
        if (lang != null) prefs.setStudyLanguage(lang)
    }

    suspend fun toggleBookmark(studentId: Int, chapterId: Int, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            db.bookmarkDao().remove(studentId, chapterId)
        } else {
            db.bookmarkDao().insert(BookmarkEntity(studentId = studentId, chapterId = chapterId))
        }
    }

    suspend fun setChapterCompleted(studentId: Int, chapterId: Int, completed: Boolean) {
        if (completed) {
            db.progressDao().insert(ProgressEntity(studentId = studentId, chapterId = chapterId, completed = true))
        } else {
            db.progressDao().remove(studentId, chapterId)
        }
    }

    suspend fun saveTestAttempt(attempt: TestAttemptEntity) {
        db.testAttemptDao().insert(attempt)
    }

    // --- Admin CRUD Operations ---
    suspend fun addClass(nameEn: String, nameHi: String, orderIndex: Int) {
        db.schoolClassDao().insert(SchoolClassEntity(nameEn = nameEn.trim(), nameHi = nameHi.trim(), orderIndex = orderIndex))
    }

    suspend fun addSubject(nameEn: String, nameHi: String, category: String, description: String) {
        db.subjectDao().insert(
            SubjectEntity(
                nameEn = nameEn.trim(),
                nameHi = nameHi.trim(),
                category = category,
                iconKey = "menu_book",
                accentColorHex = 0xFF1D4ED8,
                descriptionBilingual = description.trim()
            )
        )
    }

    suspend fun saveChapter(chapter: ChapterEntity) {
        db.chapterDao().insert(chapter)
    }

    suspend fun deleteChapter(chapterId: Int) {
        db.chapterDao().deleteById(chapterId)
    }

    suspend fun addMcq(mcq: McqEntity) {
        db.mcqDao().insert(mcq)
    }

    suspend fun deleteMcq(mcqId: Int) {
        db.mcqDao().deleteById(mcqId)
    }

    suspend fun saveCurrentAffairs(item: CurrentAffairsEntity) {
        db.currentAffairsDao().insert(item)
    }

    suspend fun deleteCurrentAffairs(id: Int) {
        db.currentAffairsDao().deleteById(id)
    }

    suspend fun deleteStudent(id: Int) {
        db.studentDao().deleteById(id)
    }
}
