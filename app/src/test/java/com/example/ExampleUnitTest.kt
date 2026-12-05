package com.example

import com.example.data.model.AiMode
import com.example.data.model.StudyLanguage
import com.example.data.repository.PlaceholderAiTeacherRepository
import com.example.data.seed.ChaptersSeedData
import com.example.data.seed.CurriculumSeeder
import com.example.data.seed.QuizAndCurrentAffairsSeedData
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun curriculumSeedHasAllClassesSubjectsChaptersAndMcqs() {
        val classes = ChaptersSeedData.classes()
        val subjects = ChaptersSeedData.subjects()
        val chapters = ChaptersSeedData.chapters()
        val mcqs = QuizAndCurrentAffairsSeedData.mcqs()
        val affairs = QuizAndCurrentAffairsSeedData.currentAffairs()

        assertEquals(7, classes.size)
        assertEquals(20, subjects.size)
        assertTrue(chapters.size >= 21)
        assertTrue(mcqs.size >= 30)
        assertTrue(affairs.size >= 8)
        assertTrue(chapters.all { it.introduction.isNotBlank() && it.topicNotes.isNotBlank() && it.summary.isNotBlank() })
    }

    @Test
    fun passwordHashingIsDeterministic() {
        val h1 = CurriculumSeeder.hashPassword("Study@123")
        val h2 = CurriculumSeeder.hashPassword("Study@123")
        val h3 = CurriculumSeeder.hashPassword("Other@123")
        assertEquals(h1, h2)
        assertNotEquals(h1, h3)
    }

    @Test
    fun aiTeacherPlaceholderReturnsLabeledSampleResponses() = runTest {
        val ai = PlaceholderAiTeacherRepository()
        val res = ai.askAiTeacher("Explain Article 32", AiMode.ASK_DOUBT, StudyLanguage.BILINGUAL)
        assertTrue(res.isSuccess)
        val body = res.getOrNull().orEmpty()
        assertTrue(body.contains("[Sample AI Response — Firebase Required]"))
        assertTrue(body.contains("Fundamental Rights"))
    }
}
