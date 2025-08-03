
// ✅ Problem: Count the number of inversions in an array.
// Two elements a[i] and a[j] form an inversion if a[i] > a[j] and i < j.

// ✅ Approach (Optimized - O(n log n)):
// 1. Use Modified Merge Sort.
// 2. Divide the array recursively into two halves.
// 3. Count inversions in the left half, right half, and cross-inversions while merging.
// 4. During merge, if arr[i] > arr[j], then all elements from i to mid will form inversion with arr[j].
// 5. Sum up all inversion counts during merge steps.

// Time Complexity: O(n log n)
// Space Complexity: O(n) – for the temporary array used in merging


// TC O(nlogn) Learn this approach
class Solution {
    // Main function to count inversions
    public int countInversions(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    // Recursive merge sort function that returns inversion count
    private int mergeSort(int[] arr, int low, int high) {
        int count = 0;
        if (low < high) {
            int mid = (low + high) / 2;
            
            // Recursively count inversions in left half
            count += mergeSort(arr, low, mid);
            
            // Recursively count inversions in right half
            count += mergeSort(arr, mid + 1, high);
            
            // Count cross-inversions during merge
            count += merge(arr, low, mid, high);
        }
        return count;
    }

    // Merge two sorted halves and count cross-inversions
    private int merge(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1]; // Temp array to store merged result
        int i = low, j = mid + 1, k = 0;
        int invCount = 0;

        // Merge two sorted arrays and count inversions
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];  // No inversion
            } else {
                temp[k++] = arr[j++];  // arr[i] > arr[j] → inversion
                invCount += (mid - i + 1); // All remaining elements from i to mid are greater than arr[j]
            }
        }

        // Copy any remaining elements from left half
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy any remaining elements from right half
        while (j <= high) {
            temp[k++] = arr[j++];
        }

        // Copy merged elements back to original array
        for (i = low, k = 0; i <= high; i++, k++) {
            arr[i] = temp[k];
        }

        return invCount;
    }
}


/* // TC O(n2)
class Solution {
    public int countInversions(int[] nums) {
        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] > nums[j]) {
                    count++;
                }
            }
        }

        return count;
    }
}

public class countInversion {
    public static void main(String[] args) {
        long[] arr = {4, 1, 2, 3, 1};  // Test array
        long cnt = Solution.countInversions(arr);
        System.out.println("The number of reverse pairs is: " + cnt);
    }
} */
