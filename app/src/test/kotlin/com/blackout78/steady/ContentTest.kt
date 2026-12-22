package com.blackout78.steady

import com.blackout78.steady.core.Content
import org.junit.Assert.*
import org.junit.Test

class ContentTest {
    @Test fun everyWordHasMeaningAndSwap() {
        assertEquals(12, Content.words.size)
        assertTrue(Content.words.all { it.word.isNotBlank() && it.meaning.isNotBlank() && it.insteadOf.isNotBlank() })
        assertFalse(Content.words.any { it.word == "Roger" })
    }
    @Test fun everyPhraseIsLabeled() = assertTrue(Content.phrases.all { it.meaning.isNotBlank() && it.label.isNotBlank() })
    @Test fun everySituationHasFiveStepsAndWarning() =
        assertTrue(Content.situations.all { it.steps.size == 5 && it.warning.isNotBlank() })
}
