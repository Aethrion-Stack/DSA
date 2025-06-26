/* This is Correct Code */

import java.util.ArrayList;

class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // Handle cases where k is greater than the length of the array
        
        // Temporary array to store first k elements
        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            temp.add(nums[i]);
        }

        // Shift the remaining elements to the left by k positions
        for (int i = 0; i < n - k; i++) {
            nums[i] = nums[i + k];
        }

        // Place the first k elements at the end of the array
        for (int i = 0; i < k; i++) {
            nums[n - k + i] = temp.get(i);
        }
    }
}

public class rotate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5}; // Array to be rotated
        int k = 2; // Number of positions to rotate
        
        Solution sol = new Solution();
        sol.rotate(nums, k);

        // Output the rotated array
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

/*
 * class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // Normalize k in case k > n

        int[] rotated = new int[n];
        int j = 0;

        // Copy last k elements to the beginning
        for (int i = n - k; i < n; i++) {
            rotated[j] = nums[i];
            j++;
        }

        // Copy the first n-k elements after that
        for (int i = 0; i < n - k; i++) {
            rotated[j] = nums[i];
            j++;
        }

        // Copy rotated array back to original nums array
        for (int i = 0; i < n; i++) {
            nums[i] = rotated[i];
        }
    }
}

 */
/*
 * class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // Normalize k

        // Step 1: Reverse the whole array
        reverse(nums, 0, n - 1);

        // Step 2: Reverse the first k elements
        reverse(nums, 0, k - 1);

        // Step 3: Reverse the remaining n-k elements
        reverse(nums, k, n - 1);
    }

    // Helper function to reverse elements in the array
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            // Swap nums[start] and nums[end]
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
 */