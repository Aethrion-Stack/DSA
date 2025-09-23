/*
Problem: 2047. Number of Valid Words in a Sentence (Easy)

A sentence consists of lowercase letters ('a' to 'z'), digits ('0' to '9'), 
hyphens ('-'), punctuation marks ('!', '.', and ','), and spaces (' ') only. 
Tokens in a sentence are separated by one or more spaces.

A token is a valid word if all the following conditions are satisfied:

1. It only contains lowercase letters, hyphens, and/or punctuation (no digits).
2. At most one hyphen '-'. If present, it must be surrounded by lowercase letters 
   (e.g., "a-b" is valid, "-ab" and "ab-" are invalid).
3. At most one punctuation mark. If present, it must appear at the **end** of the token 
   (e.g., "ab,", "cd!", "." are valid; "a!b" and "c.," are invalid).

Examples of valid words: "a-b.", "afad", "ba-c", "a!", "!"

Given a string `sentence`, return the number of valid words in the sentence.

Example 1:
Input: sentence = "cat and  dog"
Output: 3
Explanation: Valid words are "cat", "and", "dog".

Example 2:
Input: sentence = "!this  1-s b8d!"
Output: 0
Explanation: "!this" starts with punctuation, "1-s" and "b8d" contain digits → invalid.

Example 3:
Input: sentence = "alice and  bob are playing stone-game10"
Output: 5
Explanation: Valid words: "alice", "and", "bob", "are", "playing".
"stone-game10" is invalid because it contains digits.
*/

class Solution15 {
    public int countValidWords(String sentence) {
        String[] tokens = sentence.trim().split("\\s+");
        int validCount = 0;

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            if (isValid(token)) validCount++;
        }

        return validCount;
    }

    public boolean isValid(String token) {
        int hyphenCount = 0;
        int punctuationCount = 0;

        char[] chars = token.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];

            // 1. No digits
            if (Character.isDigit(c)) return false;

            // 2. Hyphen check
            if (c == '-') {
                hyphenCount++;
                if (hyphenCount > 1) return false;

                // Hyphen cannot be at start or end
                if (i == 0 || i == chars.length - 1) return false;

                // Must be surrounded by lowercase letters
                if (!Character.isLowerCase(chars[i - 1]) || 
                    !Character.isLowerCase(chars[i + 1])) return false;
            }

            // 3. Punctuation check
            if (c == '!' || c == '.' || c == ',') {
                // Must be at the end of token
                if (i != chars.length - 1) return false;
                punctuationCount++;
                if (punctuationCount > 1) return false;
            }
        }

        return true; // all checks passed
    }
}
