import java.util.HashMap;

/*
Problem: 387. First Unique Character in a String (Easy)

Given a string s, find the first non-repeating character in it 
and return its index. If it does not exist, return -1.

Example 1:
Input: s = "leetcode"
Output: 0
Explanation: The character 'l' at index 0 is the first character 
that does not occur at any other index.

Example 2:
Input: s = "loveleetcode"
Output: 2

Example 3:
Input: s = "aabb"
Output: -1
*/


class Solution11 {
    public int firstUniqChar(String s) {
        HashMap<Character, Integer> freqMap = new HashMap<>();
        // Store the frequency of each character
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Find first character with frequency 1
        for (int i = 0; i < s.length(); i++) {
            if (freqMap.get(s.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }
}

