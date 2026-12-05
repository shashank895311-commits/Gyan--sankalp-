package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "school_classes")
data class SchoolClassEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nameEn: String,
    val nameHi: String,
    val orderIndex: Int
)

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nameEn: String,
    val nameHi: String,
    val category: String,
    val iconKey: String,
    val accentColorHex: Long,
    val descriptionBilingual: String
)

@Entity(tableName = "chapters")
data class ChapterEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val classId: Int,
    val subjectId: Int,
    val titleEn: String,
    val titleHi: String,
    val introduction: String,
    val topicNotes: String,
    val importantFacts: String,
    val datesAndEvents: String,
    val definitions: String,
    val tablesAndComparisons: String,
    val examples: String,
    val examPoints: String,
    val summary: String,
    val pdfUri: String? = null,
    val pdfTitle: String? = null,
    val isImportantQuestionSet: Boolean = false,
    val pyqExamTag: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mcqs")
data class McqEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val chapterId: Int? = null,
    val subjectId: Int? = null,
    val testType: String,
    val questionEn: String,
    val questionHi: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanationBilingual: String,
    val examTag: String = "GS"
)

@Entity(tableName = "current_affairs")
data class CurrentAffairsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titleEn: String,
    val titleHi: String,
    val summaryBilingual: String,
    val category: String,
    val publishedDate: String,
    val verifiedSource: String,
    val isMonthlyDigestFeatured: Boolean = true
)

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val email: String,
    val passwordHash: String,
    val selectedClassId: Int = 1,
    val targetExam: String = "SSC",
    val preferredLanguage: String = "BILINGUAL",
    val role: String = "STUDENT",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks", primaryKeys = ["studentId", "chapterId"])
data class BookmarkEntity(
    val studentId: Int,
    val chapterId: Int,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "progress", primaryKeys = ["studentId", "chapterId"])
data class ProgressEntity(
    val studentId: Int,
    val chapterId: Int,
    val completed: Boolean = true,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "test_attempts")
data class TestAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val studentId: Int,
    val testTitle: String,
    val testType: String,
    val subjectId: Int? = null,
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val skippedCount: Int,
    val scorePercent: Int,
    val timeSpentSeconds: Int,
    val attemptedAt: Long = System.currentTimeMillis()
)
