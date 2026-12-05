package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.ClinicalReferenceData
import com.example.data.FlashcardBankData
import com.example.model.Subject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Med Mastery Pro", appName)
    }

    @Test
    fun `all 10 subjects have equal QBank and Flashcard depth`() {
        val questions = ClinicalReferenceData.allQuestions
        val flashcards = FlashcardBankData.cards

        assertEquals(30, questions.size)
        assertEquals(30, flashcards.size)

        Subject.entries.forEach { subject ->
            val qCount = questions.count { it.subject == subject }
            val fcCount = flashcards.count { it.subject == subject }
            assertEquals("Expected 3 Qs for ${subject.name}", 3, qCount)
            assertEquals("Expected 3 flashcards for ${subject.name}", 3, fcCount)
        }

        questions.forEach { q ->
            assertEquals(5, q.options.size)
            assertEquals(5, q.explanation.phase3Audit.size)
            assertTrue(q.correctIndex in 0..4)
            assertTrue(q.explanation.phase1Probe.isNotBlank())
            assertTrue(q.explanation.phase2Solve.isNotBlank())
            assertTrue(q.explanation.phase4Pearl.isNotBlank())
            assertTrue(q.explanation.phase5Synapses.isNotBlank())
        }
    }
}
