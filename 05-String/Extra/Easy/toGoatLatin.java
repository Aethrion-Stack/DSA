
/**
 * 824. Goat Latin
 * Easy
 * 
 * You are given a string sentence that consists of words separated by spaces.
 * Each word consists of lowercase and uppercase letters only.
 * 
 * We would like to convert the sentence to "Goat Latin" (a made-up language
 * similar to Pig Latin).
 * The rules of Goat Latin are as follows:
 * 
 * 1. If a word begins with a vowel ('a', 'e', 'i', 'o', or 'u'), append "ma" to
 * the end of the word.
 * For example, the word "apple" becomes "applema".
 * 
 * 2. If a word begins with a consonant (i.e., not a vowel), remove the first
 * letter and append it to the end, then add "ma".
 * For example, the word "goat" becomes "oatgma".
 * 
 * 3. Add one letter 'a' to the end of each word per its word index in the
 * sentence, starting with 1.
 * For example, the first word gets "a" added to the end, the second word gets
 * "aa" added to the end, and so on.
 * 
 * Return the final sentence representing the conversion from sentence to Goat
 * Latin.
 * 
 * Example 1:
 * Input: sentence = "I speak Goat Latin"
 * Output: "Imaa peaksmaaa oatGmaaaa atinLmaaaaa"
 * 
 * Example 2:
 * Input: sentence = "The quick brown fox jumped over the lazy dog"
 * Output: "heTmaa uickqmaaa rownbmaaaa oxfmaaaaa umpedjmaaaaaa overmaaaaaaa
 * hetmaaaaaaaa azylmaaaaaaaaa ogdmaaaaaaaaaa"
 */

import java.util.Set;

class Solution20 {
    public String toGoatLatin(String sentence) {
        StringBuilder sb = new StringBuilder();
        Set<Character> vowels = Set.of('a','e','i','o','u','A','E','I','O','U');

        String[] words = sentence.split(" "); // split sentence into words
        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (vowels.contains(word.charAt(0))) {
                // Word starts with vowel
                sb.append(word).append("ma");
            } else {
                // Word starts with consonant
                sb.append(word.substring(1)).append(word.charAt(0)).append("ma");
            }

            // Append 'a' i+1 times
            sb.append("a".repeat(i + 1));

            // Add space between words except the last
            if (i != words.length - 1) {
                sb.append(' ');
            }
        }

        return sb.toString();
    }
}

/**
 * "aeiouAEIOU" → a string containing all vowels, both lowercase and uppercase.
 * word.charAt(0) → gets the first character of the word.
 * .indexOf(char) → returns the position of the character in the string, or -1 if it’s not found.
 * != -1 → means the character was found, i.e., it’s a vowel.
 * 
 * ✅ So this condition checks if the first letter of the word is a vowel.
 *
 *      if ("aeiouAEIOU".indexOf(word.charAt(0)) != -1) {
 *        // first letter is a vowel
 *     }
 */


