/*
Approach: Merge Two Sorted Arrays (In-place from the end)

🔸 Problem:
- Given two sorted arrays:
    - nums1 has size m + n, where the first m elements are valid.
    - nums2 has n elements.
- Merge nums2 into nums1 so that the final array is also sorted.

🔸 Key Idea:
- Start merging from the **end** to avoid overwriting elements in nums1.

🔸 Steps:
1. Initialize three pointers:
   - i = m - 1 → last valid element in nums1
   - j = n - 1 → last element in nums2
   - k = m + n - 1 → last index of nums1

2. Compare elements from the end:
   - If nums1[i] > nums2[j], place nums1[i] at nums1[k] and decrement i and k.
   - Else, place nums2[j] at nums1[k] and decrement j and k.

3. After the loop:
   - If any elements remain in nums2 (i.e., j >= 0), copy them into nums1.
   - No need to copy from nums1 because they are already in place.

🔸 Time Complexity: O(m + n)
🔸 Space Complexity: O(1) – In-place merge
*/

/* Both Codes are optimal */

//  Optimal Solution

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Set pointers for nums1 and nums2
        int i = m - 1; // Last element of nums1's original part
        int j = n - 1; // Last element of nums2
        int k = m + n - 1; // Last position in nums1 (space to accommodate both arrays)

        // Merge nums2 into nums1 starting from the end
        // This below loop is placing larger elements from both the array at last position
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--]; //Place the current nums1[i] into position k in nums1, then move both pointers one step left
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        // If there are remaining elements in nums2, copy them
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        
        int[] nums1 = {1, 4, 8, 10, 0, 0, 0}; // nums1 has extra space to hold nums2
        int[] nums2 = {2, 3, 9};
        int m = 4, n = 3;

        solution.merge(nums1, m, nums2, n);

        System.out.println("The merged arrays are:");
        System.out.print("nums1[] = ");
        for (int i = 0; i < m + n; i++) {
            System.out.print(nums1[i] + " ");
        }
        System.out.println();
    }
}




/*
     Brute Force
 * class Solution {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // Set pointers for nums1 and nums2
        int left = 0; // Pointer for nums1
        int right = 0; // Pointer for nums2
        int index = 0; // Pointer for the new array

        // Create a temporary array to store the result
        int[] nums3 = new int[m + n];

        // Merge both arrays into nums3
        while (left < m && right < n) {
            if (nums1[left] <= nums2[right]) {
                nums3[index++] = nums1[left++];
            } else {
                nums3[index++] = nums2[right++];
            }
        }

        // Copy any remaining elements from nums1
        while (left < m) {
            nums3[index++] = nums1[left++];
        }

        // Copy any remaining elements from nums2
        while (right < n) {
            nums3[index++] = nums2[right++];
        }

        // Copy the result back to nums1
        for (int i = 0; i < m + n; i++) {
            nums1[i] = nums3[i];
        }
    }
}

public class mergeArray {
    public static void main(String[] args) {
        // Define arrays and their sizes
        int[] arr1 = {1, 4, 8, 10, 0, 0, 0}; // Extra space for merging nums2
        int[] arr2 = {2, 3, 9};
        int m = 4, n = 3; // m: size of actual elements in arr1, n: size of arr2

        // Merge the arrays
        Solution.merge(arr1, m, arr2, n);

        // Print the merged result
        System.out.println("The merged arrays are:");
        System.out.print("arr1[] = ");
        for (int i = 0; i < m + n; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();
    }
}

 */