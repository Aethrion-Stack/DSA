package Easy;
/**
 * 28. Find the Index of the First Occurrence in a String
 *
 * Problem:
 * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack,
 * or -1 if needle is not part of haystack.
 *
 * Examples:
 *
 * Example 1:
 * Input: haystack = "sadbutsad", needle = "sad"
 * Output: 0
 * Explanation: "sad" occurs at index 0 and 6.
 * The first occurrence is at index 0, so we return 0.
 *
 * Example 2:
 * Input: haystack = "leetcode", needle = "leeto"
 * Output: -1
 * Explanation: "leeto" did not occur in "leetcode", so we return -1.
 */
class Solution03 {
    public int strStr(String haystack, String needle) {
        if (needle.isEmpty()) return 0; // If needle is empty, return 0 as per LeetCode
        if (haystack.contains(needle)) {
            return haystack.indexOf(needle); // Return index of first occurrence
        }
        return -1; // Return -1 if needle not found
    }
}
