import java.util.Arrays;

class Solution02 {
    public double fractionalKnapsack(int[] val, int[] wt, long cap) {

        double[][] arr = new double[val.length][3];

        // Fill value, weight, ratio
        for (int i = 0; i < val.length; i++) {
            arr[i][0] = val[i];         // value
            arr[i][1] = wt[i];          // weight
            arr[i][2] = (double) val[i] / wt[i];  // ratio
        }

        // Sort by ratio descending
        Arrays.sort(arr, (a, b) -> Double.compare(b[2], a[2]));

        double totalValue = 0.0;

        for (double[] item : arr) {
            double v = item[0];
            double w = item[1];

            if (cap == 0) break;

            if (cap >= w) {
                // take whole item
                totalValue += v;
                cap -= (long) w;
            } else {
                // take fraction
                double fraction = (double) cap / w;
                totalValue += v * fraction;
                cap = 0;
                break;
            }
        }

        return Double.parseDouble(String.format("%.6f", totalValue));
    }
}
