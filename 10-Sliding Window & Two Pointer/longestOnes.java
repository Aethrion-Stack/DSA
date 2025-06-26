
// 3ms TC
class Solution2 {
    public int longestOnes(int[] nums, int k) {
        int maxLen = 0;
        int left = 0;

        int n = nums.length;
        for (int right = 0; right < n; right++) {
            // Decrease k if the current element is 0
            if (nums[right] == 0) {
                k--;
            }

            // If k becomes negative, shrink the window from the left
            while (k < 0) {
                if (nums[left] == 0) {
                    k++;
                }
                left++;
            }

            // Update the maximum length of the window
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        int[] arr = {1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0};
        int result = sol.longestOnes(arr, 2);
        System.out.println(result); // Expected output: 9
    }
}

/*
 * class Solution2 {
    public int longestOnes(int[] nums, int k) {
        int maxLen = 0;
        int left = 0;
        int zerosCount = 0; // To keep track of the number of zeros in the window

        for (int right = 0; right < nums.length; right++) {
            // Increment zerosCount if the current number is 0
            if (nums[right] == 0) {
                zerosCount++;
            }

            // If zerosCount exceeds k, shrink the window from the left
            while (zerosCount > k) {
                if (nums[left] == 0) {
                    zerosCount--;
                }
                left++;
            }

            // Update maxLen
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        int[] arr = {1, 1, 1, 0, 0, 1, 1, 1, 1, 0, 0};
        int result = sol.longestOnes(arr, 2);
        System.out.println(result); // Expected output: 9
    }
}

 */
