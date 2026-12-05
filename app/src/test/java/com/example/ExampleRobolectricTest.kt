package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.GyanSankalpDatabase
import com.example.data.local.UserPreferences
import com.example.data.model.AiMode
import com.example.data.model.StudyLanguage
import com.example.data.repository.EducationRepository
import com.example.data.repository.PlaceholderAiTeacherRepository
import com.example.data.seed.CurriculumSeeder
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    private lateinit var context: Context
    private lateinit var db: GyanSankalpDatabase

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, GyanSankalpDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun appNameMatchesGyanSankalp() {
        val appName = context.getString(R.string.app_name)
        assertEquals("Gyan Sankalp", appName)
    }

    @Test
    fun curriculumSeederPopulatesClassesSubjectsChaptersMcqsAndCurrentAffairs() = runTest {
        CurriculumSeeder.ensureSeeded(db)
        assertEquals(7, db.schoolClassDao().count())
        assertEquals(20, db.subjectDao().count())
        assertTrue(db.chapterDao().count() >= 20)
        assertTrue(db.mcqDao().count() >= 30)
        assertTrue(db.currentAffairsDao().count() >= 8)
    }

    @Test
    fun studentRegistrationAndLoginFlowWorks() = runTest {
        CurriculumSeeder.ensureSeeded(db)
        val repo = EducationRepository(db, UserPreferences(context))

        val regResult = repo.registerStudent(
            fullName = "Priya Verma",
            email = "priya@test.in",
            password = "Password123",
            selectedClassId = 5,
            targetExam = "UPSC",
            language = StudyLanguage.BILINGUAL
        )
        assertTrue(regResult.isSuccess)

        repo.logout()
        val badLogin = repo.login("priya@test.in", "wrong")
        assertTrue(badLogin.isFailure)

        val goodLogin = repo.login("priya@test.in", "Password123")
        assertTrue(goodLogin.isSuccess)
        assertEquals("Priya Verma", goodLogin.getOrNull()?.fullName)

        val classes = repo.classes.first()
        assertEquals(7, classes.size)
    }

    @Test
    fun aiTeacherPlaceholderReturnsLabeledSampleResponse() = runTest {
        val aiRepo = PlaceholderAiTeacherRepository()
        val result = aiRepo.askAiTeacher("Explain Article 32", AiMode.ASK_DOUBT, StudyLanguage.BILINGUAL)
        assertTrue(result.isSuccess)
        val text = result.getOrNull().orEmpty()
        assertTrue(text.contains("[Sample AI Response — Firebase Required]"))
        assertTrue(text.contains("Fundamental Rights"))
    }
}
