package com.example

import com.example.ai.MedAiService
import com.example.data.ClinicalReferenceData
import com.example.data.FlashcardBankData
import com.example.model.Subject
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun allSubjectsHaveEqualQBankAndFlashcardDepth() {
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

    @Test
    fun validateFreeApiKeyRejectsShortKeys() = runBlocking {
        val result = MedAiService().validateFreeApiKey("   short  ")
        assertTrue(result.isFailure)
    }
}
