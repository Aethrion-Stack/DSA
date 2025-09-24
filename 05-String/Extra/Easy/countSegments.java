/**
 * 434. Number of Segments in a String
 * Easy
 * Topics: String, Counting
 * Companies: Common Interview Problem
 *
 * Given a string s, return the number of segments in the string.
 *
 * A segment is defined as a contiguous sequence of non-space characters.
 */


class Solution19 {
    public int countSegments(String s) {
        if (s == null || s.trim().isEmpty()) {
            return 0;
        }
        // split the trimmed string on one or more spaces
        String[] arr = s.trim().split("\\s+");
        return arr.length; // number of segments
    }
}
