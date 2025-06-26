class Solution {

    // Function to count reverse pairs where arr[i] > 2 * arr[j]
    public static long inversionCount(long arr[]) {
        int n = arr.length;

        // Count the number of reverse pairs:
        long cnt = 0;  // Use long to handle large results
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > 2 * arr[j]) {
                    cnt++;
                }
            }
        }
        return cnt;  // Return the count of reverse pairs
    }
}

public class countInversion {
    public static void main(String[] args) {
        long[] arr = {4, 1, 2, 3, 1};  // Test array
        long cnt = Solution.inversionCount(arr);
        System.out.println("The number of reverse pairs is: " + cnt);
    }
}
