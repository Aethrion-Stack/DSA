
class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // If mid element is greater than the rightmost element,
            // the min must be in the right half
            if (nums[mid] > nums[high]) {
                low = mid + 1;
            } else {
                high = mid; // min is in the left half including mid
            }
        }

        return nums[low]; // or nums[high], since low == high
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {4, 5, 6, 7, 0, 1, 2, 3};
        int ans = sol.findMin(arr);
        System.out.println("The minimum element is: " + ans);
    }
}


/* 
// Both code use the Similar logic
class Solution {
    public int findMin(int[] nums) {
        int low = 0, high = nums.length - 1;
        int ans = Integer.MAX_VALUE;
        
        while (low <= high) {
            int mid = (low + high) / 2;

            // If the search space is already sorted, nums[low] will be the minimum
            if (nums[low] <= nums[high]) {
                ans = Math.min(ans, nums[low]);
                break;
            }

            // If the left part is sorted:
            if (nums[low] <= nums[mid]) {
                // Keep the minimum:
                ans = Math.min(ans, nums[low]);

                // Eliminate the left half:
                low = mid + 1;
            } else { 
                // If the right part is sorted:

                // Keep the minimum:
                ans = Math.min(ans, nums[mid]);

                // Eliminate the right half:
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {4, 5, 6, 7, 0, 1, 2, 3};
        int ans = sol.findMin(arr);
        System.out.println("The minimum element is: " + ans);
    }
}
*/

/*
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int low = 0, high = n - 1;
        int result = Integer.MAX_VALUE;
        
        while (low <= high) {
            // If the array is already sorted, return the lowest element.
            if (nums[low] <= nums[high]) {
                result = Math.min(result, nums[low]);
                break;
            }
            
            int mid = (low + high) / 2;
            
            // Update result with the minimum value at mid.
            result = Math.min(result, nums[mid]);
            
            // If the left half is sorted, move to the right half.
            if (nums[low] <= nums[mid]) {
                low = mid + 1;
            } else {
                // If the right half is sorted, move to the left half.
                high = mid - 1;
            }
        }
        
        return result;
    }
}

public class findMin {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {4, 5, 6, 7, 0, 1, 2, 3};
        int ans = sol.findMin(arr);
        System.out.println("The minimum element is: " + ans);
    }
}
*/