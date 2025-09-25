/**
 * 859. Buddy Strings
 * Easy
 * 
 * Given two strings s and goal, return true if you can swap two letters in s 
 * so the result is equal to goal, otherwise, return false.
 * 
 * Swapping letters is defined as taking two indices i and j (0-indexed) 
 * such that i != j and swapping the characters at s[i] and s[j].
 * 
 * For example, swapping at indices 0 and 2 in "abcd" results in "cbad".
 * 
 * Example 1:
 * Input: s = "ab", goal = "ba"
 * Output: true
 * Explanation: You can swap s[0] = 'a' and s[1] = 'b' to get "ba", which is equal to goal.
 * 
 * Example 2:
 * Input: s = "ab", goal = "ab"
 * Output: false
 * Explanation: The only letters you can swap are s[0] = 'a' and s[1] = 'b', which results in "ba" != goal.
 * 
 * Example 3:
 * Input: s = "aa", goal = "aa"
 * Output: true
 * Explanation: You can swap s[0] = 'a' and s[1] = 'a' to get "aa", which is equal to goal.
 */

 // ✅ Explanation:
// Step 1: Ensure both strings are the same length.
// Step 2: If strings are identical, check for duplicates to allow a swap.
// Step 3: If strings differ, collect mismatched indices.
// Only exactly 2 mismatches can be corrected by swapping.
// Verify that swapping those two characters in s equals goal.


import java.util.ArrayList;
import java.util.List;

class Solution23 {
    public boolean buddyStrings(String s, String goal) {
        // Step 1: Strings must be of equal length
        if (s.length() != goal.length()) return false;

        // Step 2: Strings are already equal
        if (s.equals(goal)) {
            // Check if there is at least one duplicate character
            int[] freq = new int[26];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
                if (freq[s.charAt(i) - 'a'] > 1) return true; // duplicate found
            }
            return false; // all characters unique
        }

        // Step 3: Handle the case when strings are not equal
        List<Integer> diff = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != goal.charAt(i)) {
                diff.add(i); // store index of mismatch
            }
        }

        // There must be exactly 2 mismatched positions for a valid swap
        if (diff.size() != 2) return false;

        // Check if swapping the two characters in s makes it equal to goal
        int i1 = diff.get(0);
        int i2 = diff.get(1);
        return s.charAt(i1) == goal.charAt(i2) && s.charAt(i2) == goal.charAt(i1);
    }
}
