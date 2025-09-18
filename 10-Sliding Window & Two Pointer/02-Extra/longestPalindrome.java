class Solution1 {
    public String longestPalindrome(String s) {
        // Edge case: empty string
        if (s == null || s.length() < 1) return "";

        int start = 0, end = 0; // indices of the longest palindrome found so far

        // Loop through each index as a possible center
        for (int i = 0; i < s.length(); i++) {
            // Length of palindrome with center at i (odd-length)
            int len1 = expandAroundCenter(s, i, i);
            // Length of palindrome with center between i and i+1 (even-length)
            int len2 = expandAroundCenter(s, i, i + 1);
            // Take the longer palindrome length
            int len = Math.max(len1, len2);

            // If this palindrome is longer than previous max, update start and end
            if (len > end - start) {
                // Calculate starting index of palindrome
                start = i - (len - 1) / 2;
                // Calculate ending index of palindrome
                end = i + len / 2;
            }
        }
        // Return the longest palindromic substring found
        return s.substring(start, end + 1);
    }

    // Expand outward from the given center indices and return length of palindrome
    public int expandAroundCenter(String s, int left, int right) {
        // Expand while characters at left and right match
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Length is right - left - 1 because loop stops one step past palindrome bounds
        return right - left - 1;
    }
}
