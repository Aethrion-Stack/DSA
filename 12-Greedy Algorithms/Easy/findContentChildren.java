import java.util.*;

class Solution01 {
    public int findContentChildren(int[] g, int[] s) {

        // Sort the greed factors so we start satisfying the smallest-greed child first
        Arrays.sort(g);

        // Sort cookie sizes so we can give the smallest possible cookie to a child
        Arrays.sort(s);

        // i = pointer for children
        // j = pointer for cookies
        int i = 0;
        int j = 0;

        // count tracks how many children we successfully satisfy
        int count = 0;

        // Greedy approach
        // Move through both arrays
        // If the current cookie can satisfy the current child's greed,
        // we match them and move both pointers
        // Otherwise, we try the next larger cookie
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                // Cookie is big enough for child
                count++;
                i++;   // move to next child
                j++;   // move to next cookie
            } else {
                // Cookie too small, try next bigger cookie
                j++;
            }
        }

        // Return how many children got satisfied
        return count;
    }
}
