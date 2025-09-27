/**
 * 91. Decode Ways
 * 
 * You have intercepted a secret message encoded as a string of numbers.
 * The message is decoded via the following mapping:
 * "1" -> 'A', "2" -> 'B', ..., "26" -> 'Z'.
 * 
 * You need to find the total number of ways to decode the given string.
 * 
 * Note:
 * - Some codes are contained in other codes (e.g., "2" and "26").
 * - Leading zeros are invalid (e.g., "06" is not valid).
 * 
 * Example 1:
 * Input: s = "12"
 * Output: 2
 * Explanation: "AB" (1,2) or "L" (12)
 * 
 * Example 2:
 * Input: s = "226"
 * Output: 3
 * Explanation: "BZ" (2,26), "VF" (22,6), "BBF" (2,2,6)
 * 
 * Constraints:
 * 1 <= s.length <= 100
 * s contains only digits and may contain leading zero(s)
 */



class Solution04 {
    public int numDecodings(String s) {
        /**
         * Concept:
         * This is a 1D Dynamic Programming problem.
         * We want to find the number of ways to decode a string of digits into letters.
         * 
         * We use dp[i] to represent the number of ways to decode the first i characters
         * of the string.
         * 
         * At each position i:
         * - If the last single digit s[i-1] is valid (1-9), we can extend all decodings
         * ending at i-1.
         * - If the last two digits s[i-2..i-1] form a valid number (10-26), we can
         * extend all decodings ending at i-2.
         *
         * Recurrence relation:
         * dp[i] = 0
         * if(s[i-1] != '0') dp[i] += dp[i-1] // valid single digit
         * if(10 <= Integer(s[i-2..i-1]) <= 26) dp[i] += dp[i-2] // valid two-digit
         * number
         * 
         * Base cases:
         * dp[0] = 1 → empty string has 1 way
         * dp[1] = 1 → first character is valid (not '0')
         */

        /**
         * Recurrence relation:
         * ways(i) = ways(i-1) (if single digit s[i-1] is valid)
         * + ways(i-2) (if two digits s[i-2..i-1] form a valid number 10-26)
         */
        if (s.length() == 0 || s.charAt(0) == '0') {
            return 0; // empty string or starting with '0' → 0 ways
        }

        int n = s.length();
        int[] dp = new int[n + 1];

        dp[0] = 1; // empty string
        dp[1] = 1; // first character is valid

        for (int i = 2; i <= n; i++) {
            // Check last single digit
            if (s.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            }

            // Check last two digits
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}
