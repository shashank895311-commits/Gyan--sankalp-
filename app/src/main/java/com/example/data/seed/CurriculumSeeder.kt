package com.example.data.seed

import com.example.data.local.GyanSankalpDatabase
import com.example.data.local.StudentEntity
import java.security.MessageDigest

object CurriculumSeeder {

    fun hashPassword(raw: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(raw.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }

    suspend fun ensureSeeded(db: GyanSankalpDatabase) {
        if (db.schoolClassDao().count() == 0) {
            db.schoolClassDao().insertAll(ChaptersSeedData.classes())
        }
        if (db.subjectDao().count() == 0) {
            db.subjectDao().insertAll(ChaptersSeedData.subjects())
        }
        if (db.chapterDao().count() == 0) {
            db.chapterDao().insertAll(ChaptersSeedData.chapters())
        }
        if (db.mcqDao().count() == 0) {
            db.mcqDao().insertAll(QuizAndCurrentAffairsSeedData.mcqs())
        }
        if (db.currentAffairsDao().count() == 0) {
            db.currentAffairsDao().insertAll(QuizAndCurrentAffairsSeedData.currentAffairs())
        }
        if (db.studentDao().count() == 0) {
            db.studentDao().insert(
                StudentEntity(
                    fullName = "Aarav Sharma",
                    email = "student@gyansankalp.in",
                    passwordHash = hashPassword("Study@123"),
                    selectedClassId = 5,
                    targetExam = "SSC",
                    preferredLanguage = "BILINGUAL",
                    role = "STUDENT"
                )
            )
            db.studentDao().insert(
                StudentEntity(
                    fullName = "Dr. Ananya Verma (Admin)",
                    email = "admin@gyansankalp.in",
                    passwordHash = hashPassword("Admin@123"),
                    selectedClassId = 7,
                    targetExam = "UPSC",
                    preferredLanguage = "BILINGUAL",
                    role = "ADMIN"
                )
            )
        }
    }
}
