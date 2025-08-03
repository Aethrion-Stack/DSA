import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ✅ Quick Revision Summary for Four Sum Problem:
 * 
 * 1. Sort the array to use two-pointer technique effectively and simplify duplicate detection.
 * 
 * 2. Use nested loops to fix the first two elements (`i` and `j`).
 *    Then apply the two-pointer technique (`k` and `l`) to find the remaining two elements.
 * 
 * 3. Ensure uniqueness by skipping duplicates:
 *    - Skip same values for `i` if nums[i] == nums[i - 1]
 *    - Skip same values for `j` if nums[j] == nums[j - 1]
 *    - After finding a valid quadruplet, skip duplicates for both `k` and `l` pointers.
 */


class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ls = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums); // Step 1: Sort the array for two-pointer technique and duplicate handling

        // Step 2: Fix the first number using index 'i'
        for (int i = 0; i < n; i++) {
            // Skip duplicate values for index i
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Step 3: Fix the second number using index 'j'
            for (int j = i + 1; j < n; j++) {
                // Skip duplicate values for index j
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                // Step 4: Use two pointers for the remaining two numbers
                int k = j + 1; // Third element
                int l = n - 1; // Fourth element (from end)

                // Two-pointer approach
                while (k < l) {
                    // Calculate current sum, use long to avoid integer overflow
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if (sum == target) {
                        // Found a valid quadruplet
                        ls.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        k++;
                        l--;

                        // Skip duplicates for k
                        while (k < l && nums[k] == nums[k - 1]) k++;
                        // Skip duplicates for l
                        while (k < l && nums[l] == nums[l + 1]) l--;
                    } else if (sum < target) {
                        // Need a larger sum → move left pointer forward
                        k++;
                    } else {
                        // Need a smaller sum → move right pointer backward
                        l--;
                    }
                }
            }
        }

        return ls; // Return list of unique quadruplets
    }
}

public class fourSum {
    public static void main(String[] args) {
        int[] nums = {4, 3, 3, 4, 4, 2, 1, 2, 1, 1};
        int target = 9;

        // Create an instance of the Solution class (adjust class name if it's different)
        Solution solution = new Solution();

        // Call the fourSum method
        List<List<Integer>> ans = solution.fourSum(nums, target);

        // Print the resulting quadruplets
        System.out.println("The quadruplets are: ");
        for (List<Integer> it : ans) {
            System.out.print("[");
            for (int ele : it) {
                System.out.print(ele + " ");
            }
            System.out.print("] ");
        }
        System.out.println();
    }
}

/* // Optimised (TC 3ms) not learnt but similar to above
 import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> ls = new ArrayList<>();
        int n = nums.length;

        if (n < 4) return ls; // Edge case: not enough elements

        Arrays.sort(nums); // Sort to use two pointers

        for (int i = 0; i < n - 3; i++) {
            // Skip duplicates for i
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Early stopping: smallest possible sum > target
            if ((long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > target) break;
            // Early skipping: largest possible sum < target
            if ((long) nums[i] + nums[n - 1] + nums[n - 2] + nums[n - 3] < target) continue;

            for (int j = i + 1; j < n - 2; j++) {
                // Skip duplicates for j
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                // Early stopping
                if ((long) nums[i] + nums[j] + nums[j + 1] + nums[j + 2] > target) break;
                if ((long) nums[i] + nums[j] + nums[n - 1] + nums[n - 2] < target) continue;

                int k = j + 1;
                int l = n - 1;

                while (k < l) {
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if (sum == target) {
                        ls.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));
                        k++;
                        l--;

                        // Skip duplicates for k
                        while (k < l && nums[k] == nums[k - 1]) k++;
                        // Skip duplicates for l
                        while (k < l && nums[l] == nums[l + 1]) l--;
                    } else if (sum < target) {
                        k++;
                    } else {
                        l--;
                    }
                }
            }
        }

        return ls;
    }
}
 */