package Easy;
/**
 * 383. Ransom Note
 *
 * Given two strings ransomNote and magazine, return true if ransomNote can be constructed 
 * by using the letters from magazine and false otherwise.
 *
 * Each letter in magazine can only be used once in ransomNote.
 *
 * Examples:
 * Input: ransomNote = "a", magazine = "b"
 * Output: false
 *
 * Input: ransomNote = "aa", magazine = "ab"
 * Output: false
 *
 * Input: ransomNote = "aa", magazine = "aab"
 * Output: true
 */



import java.util.HashMap;

class Solution05 {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char c : magazine.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char it : ransomNote.toCharArray()) {
            if (!map.containsKey(it) || map.get(it) == 0) {
                return false;
            }
            map.put(it, map.get(it) - 1);
        }

        return true;
    }
}
