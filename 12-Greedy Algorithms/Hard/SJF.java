import java.util.Arrays;

class Solution01 {
    public long solve(int[] bt) {
        int n = bt.length;

        // step 1
        int wtTime = 0;      // total waiting time
        int time = 0;        // cumulative burst time of completed jobs

        // step 2
        Arrays.sort(bt);

        // step 3
        for (int i = 0; i < n; i++) {
            wtTime += time;   // current job waits for all previous jobs
            time += bt[i];    // update cumulative time
        }

        // floor of average waiting time
        return wtTime / n;
    }
}
