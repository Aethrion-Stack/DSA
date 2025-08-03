// Required imports
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> merged = new ArrayList<>();

        // Step 1: Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // Step 2: Iterate and merge
        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            // If overlapping
            if (intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);  // Merge by extending end
            } else {
                merged.add(new int[]{start, end});  // No overlap, save previous
                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        // Don't forget to add the last interval
        merged.add(new int[]{start, end});

        // Step 3: Convert to int[][]
        return merged.toArray(new int[merged.size()][]);
    }
}


public class Main {
    public static void main(String[] args) {
        // Example input
        int[][] intervals = { {1, 3}, {8, 10}, {2, 6}, {15, 18} };

        // Create an instance of the Solution class
        Solution solution = new Solution();

        // Call the merge method to get the result
        int[][] mergedIntervals = solution.merge(intervals);

        // Print the resulting merged intervals
        System.out.print("The merged intervals are: \n");
        for (int[] interval : mergedIntervals) {
            System.out.print("[" + interval[0] + ", " + interval[1] + "] ");
        }
        System.out.println();
    }
}
