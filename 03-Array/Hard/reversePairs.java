
class Solution {

    /**
     * ✅ Approach: Merge Sort + Modified Count
     * ------------------------------------------------
     * 🔹 Problem: Count the number of reverse pairs (i < j and nums[i] > 2 * nums[j])
     * 🔹 Brute Force: O(n^2) → Too slow for large inputs.
     * 🔹 Optimized: Use Merge Sort technique
     * 
     * ✨ Steps:
     * 1. Use Merge Sort to divide the array.
     * 2. Before merging, count reverse pairs between left and right halves.
     * 3. Merge the two halves in sorted order.
     * 
     * 🔄 This reduces time complexity to O(n log n)
     */
    // TC O(nlogn) OPtimised Approach
    public int reversePairs(int[] nums) {
        // Start recursive merge sort with counting
        return mergeSort(nums, 0, nums.length - 1);
    }

    /*
     * 🔁 Recursively divide the array and count reverse pairs
     */
    private int mergeSort(int[] nums, int low, int high) {
        if (low >= high) return 0; // Base case: only one element

        int mid = (low + high) / 2;
        
        // Count reverse pairs in left and right subarrays
        int count = mergeSort(nums, low, mid);
        count += mergeSort(nums, mid + 1, high);
        
        // Count cross pairs (between left and right)
        count += countPairs(nums, low, mid, high);
        
        // Merge both halves in sorted order
        merge(nums, low, mid, high);
        
        return count;
    }

    /**
     * 🔍 Count the number of reverse pairs where nums[i] > 2 * nums[j]
     * i in [low, mid], j in [mid+1, high]
     */
    private int countPairs(int[] nums, int low, int mid, int high) {
        int count = 0;
        int j = mid + 1;

        for (int i = low; i <= mid; i++) {
            // Move j while nums[i] > 2 * nums[j]
            while (j <= high && (long) nums[i] > 2L * nums[j]) {
                j++;
            }
            count += (j - (mid + 1)); // Number of valid j's for current i
        }

        return count;
    }

    /**
     * 🧩 Merge function to merge two sorted halves
     */
    public void merge(int[] nums, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int i = low, j = mid + 1, k = 0;

        // Merge two sorted parts into temp[]
        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        // Copy remaining elements from left half
        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        // Copy remaining elements from right half
        while (j <= high) {
            temp[k++] = nums[j++];
        }

        // Copy sorted elements back into original array
        for (int x = 0; x < temp.length; x++) {
            nums[low + x] = temp[x];
        }
    }
}

/* 
class Solution {
    public int reversePairs(int[] nums) {
        int n = nums.length;

        // Count the number of reverse pairs:
        int cnt = 0;  // Use int unless very large array is expected
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] > 2L * nums[j]) { 
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
// Use 2L instead of 2 to perform long multiplication.
// This prevents integer overflow when nums[j] is large,
// because 2 * nums[j] might exceed Integer.MAX_VALUE.
// 2L * nums[j] promotes the result to long and keeps it safe.

 */