import java.util.Arrays;

class Solution07 {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        if (intervals.length == 0) {
            return 0;
        }

        // sort by end time
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int finishTime = intervals[0][1];   // correct initialization
        int count = 0;

        for (int i = 1; i < intervals.length; i++) {

            int startTime = intervals[i][0];
            int endTime = intervals[i][1];

            // no overlap
            if (startTime >= finishTime) {
                finishTime = endTime;    // update finish time
            }
            else {
                // overlap, remove this interval
                count++;
                // since sorted by end, we keep the earlier ending interval implicitly
            }
        }

        return count;
    }
}
