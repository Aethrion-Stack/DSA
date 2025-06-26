// Required imports
import java.util.Arrays;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length; // size of the array

        // Sort the given intervals:
        Arrays.sort(intervals, new Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                return a[0] - b[0]; // Compare the starting points
            }
        });

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) { // Select an interval
            int start = intervals[i][0];
            int end = intervals[i][1];

            // Skip all the merged intervals:
            if (!ans.isEmpty() && end <= ans.get(ans.size() - 1)[1]) {
                continue;
            }

            // Check the rest of the intervals:
            for (int j = i + 1; j < n; j++) {
                if (intervals[j][0] <= end) {
                    end = Math.max(end, intervals[j][1]);
                } else {
                    break;
                }
            }

            ans.add(new int[]{start, end});
        }

        // Convert the list of intervals to a 2D array
        return ans.toArray(new int[ans.size()][]);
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
