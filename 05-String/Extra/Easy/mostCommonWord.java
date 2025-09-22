package Easy;

import java.util.HashMap;
import java.util.HashSet;

/**
 * 819. Most Common Word
 * Easy
 * 
 * Topics: premium lock icon, Companies
 * 
 * Given a string paragraph and a string array of the banned words banned,
 * return the most frequent word that is not banned.
 * It is guaranteed there is at least one word that is not banned, and that the
 * answer is unique.
 * 
 * The words in paragraph are case-insensitive and the answer should be returned
 * in lowercase.
 * 
 * Note that words can not contain punctuation symbols.
 * 
 * Example 1:
 * Input: paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.",
 * banned = ["hit"]
 * Output: "ball"
 * Explanation:
 * "hit" occurs 3 times, but it is a banned word.
 * "ball" occurs twice (and no other word does), so it is the most frequent
 * non-banned word in the paragraph.
 * Note that words in the paragraph are not case sensitive,
 * that punctuation is ignored (even if adjacent to words, such as "ball,"),
 * and "hit" isn't the answer even though it occurs more because it is banned.
 * 
 * Example 2:
 * Input: paragraph = "a.", banned = []
 * Output: "a"
 **/

class Solution10 {
    public String mostCommonWord(String paragraph, String[] banned) {

        // Convert paragraph to lowercase and replace punctuation with spaces
        String normalized = paragraph.toLowerCase().replaceAll("[^a-z ]", " ");
        String[] words = normalized.split("\\s+"); // split by whitespace

        // Store banned words in a set for quick lookup
        HashSet<String> bannedSet = new HashSet<>();
        for (String word : banned) {
            bannedSet.add(word.toLowerCase());
        }

        // Count frequencies of non-banned words
        HashMap<String, Integer> freqMap = new HashMap<>();
        for (String word : words) {
            if (!bannedSet.contains(word) && !word.isEmpty()) {
                freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
            }
        }

        // Find the word with the maximum frequency
        String result = "";
        int maxFreq = 0;
        for (String word : freqMap.keySet()) {
            if (freqMap.get(word) > maxFreq) {
                maxFreq = freqMap.get(word);
                result = word;
            }
        }

        return result;
    }
}