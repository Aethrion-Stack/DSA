
class Solution7 {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;

        // Step 1: Compute total sum of the array
        for (int point : cardPoints) {
            totalSum += point;
        }

        // Step 2: Sliding window to find the minimum sum of subarray with length n - k
        int windowSize = n - k;
        int minWindowSum = Integer.MAX_VALUE;
        int windowSum = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            windowSum += cardPoints[right];

            // Maintain the window of size n - k
            if (right - left + 1 > windowSize) {
                windowSum -= cardPoints[left];
                left++;
            }

            // When window is exactly of required size, update minWindowSum
            if (right - left + 1 == windowSize) {
                minWindowSum = Math.min(minWindowSum, windowSum);
            }
        }

        // If k == n, we take all cards, so minWindowSum = 0
        if (k == n) return totalSum;

        return totalSum - minWindowSum;
    }
}



// class Solution7 {
//     public int maxScore(int[] cardPoints, int k) {
//         int left = 0;
//         int right = 0;
//         int rSum = 0;
//         int lSum = 0;
//         int maxSum = 0;

//         for (int i = 0; i < k; i++) {
//             lSum += cardPoints[i];
//             maxSum = lSum;
//         }
//         int rIndex = cardPoints.length - 1;
//         for (int i = k - 1; i >= 0; i--) {
//             lSum = lSum - cardPoints[i];
//             rSum = rSum + cardPoints[rIndex];
//             rIndex--;
//             maxSum = Math.max(maxSum, lSum + rSum);
//         }
//         return maxSum;
//     }
//     public static void main(String[] args) {
//         Solution7 sol = new Solution7();
//         int[] arr = {1,2,3,4,5,6,1};
//         System.out.println("The max Score is " + sol.maxScore(arr, 3));
//     }
// }