import java.util.Arrays;

class Solution05 {
    public int[] jobScheduling(int[][] Jobs) {

        // sort jobs by profit in descending order
        Arrays.sort(Jobs, (a, b) -> b[2] - a[2]);

        // find maximum deadline 
        int maxDeadline = 0;
        for (int[] job : Jobs) {
            maxDeadline = Math.max(maxDeadline, job[1]);
        }

        // create slot array
        int[] slot = new int[maxDeadline];
        Arrays.fill(slot, -1);

        int count = 0;
        int maxProfit = 0;

        // greedy scheduling
        for (int[] job : Jobs) {

            int deadline = job[1] - 1;  // convert to zero based

            // try to place job at latest available slot
            for (int t = deadline; t >= 0; t--) {

                if (slot[t] == -1) {
                    slot[t] = job[0]; // store job id
                    count++;
                    maxProfit += job[2];
                    break;
                }
            }
        }

        return new int[]{count, maxProfit};
    }
}
