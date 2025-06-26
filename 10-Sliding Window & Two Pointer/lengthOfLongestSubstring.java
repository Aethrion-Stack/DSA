import java.util.HashSet;
// This code is done
class Solution1 {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If duplicate is found, remove characters from the left until it's no longer in the set
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        Solution1 sol = new Solution1();
        String str = "abca";
        int result = sol.lengthOfLongestSubstring(str);
        System.out.println("The length of the longest substring is: " + result);
    }
}

/*
 * import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        int left = 0, right = 0;
        int n = s.length();
        int len = 0;

        while (right < n) {
            if (mpp.containsKey(s.charAt(right))) {
                left = Math.max(mpp.get(s.charAt(right)) + 1, left);
            }

            mpp.put(s.charAt(right), right);
            len = Math.max(len, right - left + 1);
            right++;
        }
        return len;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String str = "takeUforward";
        System.out.println("The length of the longest substring without repeating characters is " + sol.lengthOfLongestSubstring(str));
    }
}

 */

// class Solution1 {
//     public int lengthOfLongestSubstring(String s) {
//         int[] hash = new int[256]; // Array to track character frequency
//         int maxLen = 0;

//         for (int i = 0; i < s.length(); i++) {
//             // Reset the hash array for each new starting point
//             for (int k = 0; k < 256; k++) {
//                 hash[k] = 0;
//             }

//             for (int j = i; j < s.length(); j++) {
//                 char currentChar = s.charAt(j);

//                 // If the character is already seen, break the inner loop
//                 if (hash[currentChar] == 1) {
//                     break;
//                 }

//                 // Mark the character as seen
//                 hash[currentChar] = 1;

//                 // Update the maximum length
//                 int len = j - i + 1;
//                 maxLen = Math.max(maxLen, len);
//             }
//         }

//         return maxLen;
//     }

//     public static void main(String[] args) {
//         Solution1 sol = new Solution1();
//         String str = "abca";
//         int result = sol.lengthOfLongestSubstring(str);
//         System.out.println("The length of the longest substring is: " + result);
//     }
// }