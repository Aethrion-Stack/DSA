
/**
 * 680. Valid Palindrome II
 * Easy
 * 
 * Given a string s, return true if s can be a palindrome after deleting at most one character.
 * 
 * Example 1:
 * Input: s = "aba"
 * Output: true
 * 
 * Example 2:
 * Input: s = "abca"
 * Output: true
 * Explanation: You could delete the character 'c'.
 * 
 * Example 3:
 * Input: s = "abc"
 * Output: false
 */

class Solution21 {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        // Step 1: Use two pointers starting from both ends of the string
        while (left < right) {
            // Step 2: Compare characters at left and right pointers
            if (s.charAt(left) != s.charAt(right)) {
                // Step 3: If mismatch occurs, we have one chance to skip a character
                // Check if skipping the left character OR skipping the right character

                // If either substring is a palindrome, the expression evaluates to true
                // If both substrings are NOT palindromes, the expression evaluates to false

                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
            // Step 4: If characters match, move pointers toward the center
            left++;
            right--;
        }

        // Step 5: If we reached here, all characters matched (or only one deletion was
        // enough)
        return true;
    }

    // Helper function to check if a substring is a palindrome
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right))
                return false; // mismatch found
            left++;
            right--;
        }
        return true; // no mismatches found, substring is palindrome
    }
}
