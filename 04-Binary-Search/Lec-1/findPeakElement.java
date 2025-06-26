
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0, high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // Compare mid element with its next neighbor
            if (nums[mid] > nums[mid + 1]) {
                // Peak is on the left half (including mid)
                high = mid;
            } else {
                // Peak is on the right half
                low = mid + 1;
            }
        }

        // low == high → pointing to a peak
        return low;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        
        int[] nums = {1, 2, 3, 1};
        int peakIndex = solution.findPeakElement(nums);
        System.out.println("The peak element is at index: " + peakIndex);
    }
}



/* 
//    Brute-Force Approach (Complexity of O(n))
class Solution {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        
        // Iterate through the array using a for loop
        for (int i = 0; i < n; i++) {
            // Check if the current element is greater than its neighbors
            if ((i == 0 || nums[i] > nums[i - 1]) && (i == n - 1 || nums[i] > nums[i + 1])) {
                return i; // Return the index of the peak element
            }
        }
        return -1; // If no peak is found, though in the given problem constraints a peak always exists.
    }
}

public class findPeakElement {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {1, 2, 3, 1}; // Example array
        int peakIndex = solution.findPeakElement(nums);
        System.out.println("The peak element is at index: " + peakIndex);
    }
}

*/
