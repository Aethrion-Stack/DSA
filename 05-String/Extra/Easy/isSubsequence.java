package Easy;
/*
392. Is Subsequence

Given two strings s and t, return true if s is a subsequence of t, or false otherwise.

A subsequence of a string is a new string formed from the original string
by deleting some (can be none) of the characters without disturbing the
relative positions of the remaining characters.

Example:
Input: s = "abc", t = "ahbgdc"
Output: true
Explanation: "abc" is a subsequence of "ahbgdc"
*/

class Solution08 {
    public boolean isSubsequence(String s, String t) {
        int i = 0; // pointer for s
        int j = 0; // pointer for t

        // go through t and try to match all characters of s in order
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++; // move in s if match found
            }
            j++; // always move in t
        }

        // if we've matched all characters in s, it's a subsequence
        return i == s.length();
    }
}
