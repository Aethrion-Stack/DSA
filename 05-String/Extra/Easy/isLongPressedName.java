/**
 * 925. Long Pressed Name
 * Easy
 * 
 * Your friend is typing his name into a keyboard. Sometimes, when typing a character c,
 * the key might get long pressed, and the character will be typed 1 or more times.
 * 
 * You examine the typed characters of the keyboard. Return true if it is possible that 
 * it was your friend's name, with some characters (possibly none) being long pressed.
 * 
 * Example 1:
 * Input: name = "alex", typed = "aaleex"
 * Output: true
 * Explanation: 'a' and 'e' in 'alex' were long pressed.
 * 
 * Example 2:
 * Input: name = "saeed", typed = "ssaaedd"
 * Output: false
 * Explanation: 'e' must have been pressed twice, but it was not in the typed output.
 */


class Solution22 {
    public boolean isLongPressedName(String name, String typed) {
        int i = 0; // pointer for name
        int j = 0; // pointer for typed

        while (j < typed.length()) {
            if (i < name.length() && name.charAt(i) == typed.charAt(j)) {
                // Normal match: characters are the same, move both pointers
                i++;
                j++;
            } else if (j > 0 && typed.charAt(j) == typed.charAt(j - 1)) {
                // Long press case: current typed char is same as previous, move typed pointer only
                // If typed[j] does not match name[i], check if it is the same as the previous typed character
                //  -> If yes → it’s a long press, so we just move the typed pointer forward
                //  -> i does not move because we haven’t matched the next character in name yet
                j++;
            } else {
                // Mismatch that is not a long press → invalid

                // If typed[j] is different from both name[i] and typed[j-1], it violates the long-press rule.
                // In this case, return false immediately
                return false;
            }
        }

        // Check if all characters in name were matched
        return i == name.length();
    }
}
