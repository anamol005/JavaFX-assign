package assign_8_2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    @Test
    void testIsPalindrome() {
        PalindromeChecker checker = new PalindromeChecker();

        // Palindrome words
        assertTrue(checker.isPalindrome("radar"));
        assertTrue(checker.isPalindrome("level"));

        // Palindrome sentence
        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));

        // Not palindrome
        assertFalse(checker.isPalindrome("hello"));
        assertFalse(checker.isPalindrome("openai"));
    }
}
