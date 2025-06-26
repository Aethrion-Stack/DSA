

class Solution {
    public int countNonEmptySubstrings(String s) {
        int n = s.length();
        // n * (n + 1) / 2 gives the total number of non-empty substrings in any string of length n.
        return n * (n + 1) / 2;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countNonEmptySubstrings("abcde")); // Output: 15
    }
}
