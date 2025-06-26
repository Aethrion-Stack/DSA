class Solution7 {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int MOD = 1_000_000_007;
        long result = 0; // Use long to avoid overflow during calculations

        for (int i = 0; i < n; i++) {
            int min = arr[i];
            for (int j = i; j < n; j++) {
                min = Math.min(min, arr[j]);
                result = (result + min) % MOD;
            }
        }

        return (int) result;
    }

    public static void main(String[] args) {
        Solution7 solution = new Solution7();

        // Example input
        int[] arr = {3, 1, 2, 4};

        // Call the method and print the output
        int result = solution.sumSubarrayMins(arr);
        System.out.println("Sum of Subarray Minimums: " + result);
    }
}
