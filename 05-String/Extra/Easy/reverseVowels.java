package Easy;
/**
 * 345. Reverse Vowels of a String
 *
 * Given a string s, reverse only all the vowels in the string and return it.
 *
 * The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower
 * and upper cases, more than once.
 *
 * Example 1:
 * Input: s = "IceCreAm"
 * Output: "AceCreIm"
 * Explanation:
 * The vowels in s are ['I', 'e', 'e', 'A']. On reversing the vowels, s becomes
 * "AceCreIm".
 *
 * Example 2:
 * Input: s = "leetcode"
 * Output: "leotcede"
 */

class Solution06 {

    // Checks if the given character 'c' is a vowel (both lowercase and uppercase)
    private boolean isVowel(char c) {
        // "aeiouAEIOU" is a string containing all vowels (lowercase and uppercase)
        // .indexOf(c) looks for the character c in that string
        // If c is present, it returns the index (0 or more)
        // If c is not present, it returns -1
        // '!= -1' means: "Is the character found?"
        // true if the character is a vowel, false if it’s not a vowel
        return "aeiouAEIOU".indexOf(c) != -1;
    }

    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] arr = s.toCharArray();

        while (left < right) {
            // move left pointer until you find a vowel
            while (left < right && !isVowel(arr[left])) {
                left++;
            }
            // move right pointer until you find a vowel
            while (left < right && !isVowel(arr[right])) {
                right--;
            }

            // now arr[left] and arr[right] are vowels, swap them
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
        // return new string
        return new String(arr);
    }
}