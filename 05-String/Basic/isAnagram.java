class Solution7 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] freq = new int[26]; // For lowercase English letters

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;  // Increase count for char in s
            freq[t.charAt(i) - 'a']--;  // Decrease count for char in t
        }

        for (int count : freq) {
            if (count != 0) return false; // Mismatched frequency means not an anagram
        }

        return true; // All character counts match
    }
    public static void main(String[] args) {
        Solution7 solution = new Solution7();

        // Test cases
        System.out.println(solution.isAnagram("listen", "silent"));   // true
        System.out.println(solution.isAnagram("rat", "car"));         // false
        System.out.println(solution.isAnagram("anagram", "nagaram")); // true
        System.out.println(solution.isAnagram("abc", "ab"));          // false
        System.out.println(solution.isAnagram("aabbcc", "baccab"));   // true
    }
}
// public class IsAnagram {
    
// }


/* 
import java.util.Arrays;

class Solution7 {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        // Convert to char arrays and sort them
        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();
        
        Arrays.sort(s1);
        Arrays.sort(s2);

        // Compare sorted versions
        return Arrays.equals(s1, s2);
    }
}

public class isAnagram {
    public static void main(String[] args) {
        Solution7 solution = new Solution7();
        
        // Test cases
        System.out.println(solution.isAnagram("listen", "silent")); // true
        System.out.println(solution.isAnagram("rat", "car"));       // false
        System.out.println(solution.isAnagram("anagram", "nagaram")); // true
    }
}
*/