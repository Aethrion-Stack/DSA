
 // LeetCode 992 – Subarrays with K Different Integers
import java.util.HashMap;

class Solution5 {
    public int countSubstring(String s, int k) {
        return atMostKDistinct(s, k) - atMostKDistinct(s, k - 1);
    }

    private int atMostKDistinct(String s, int k) {
        if (k == 0) return 0;

        int left = 0, right = 0, count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        while (right < s.length()) {
            char rightChar = s.charAt(right);
            map.put(rightChar, map.getOrDefault(rightChar, 0) + 1);
            right++;

            while (map.size() > k) {
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                left++;
            }

            count += right - left;
        }

        return count;
    }
}
