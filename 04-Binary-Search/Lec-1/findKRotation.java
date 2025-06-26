 
 class Solution {
    public static int findKRotation(int[] arr) {
        int low = 0, high = arr.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            //If middle element is greater than the last element,
            // then the minimum element lies in the right half (excluding mid)
            if (arr[mid] > arr[high]) {
                low = mid + 1;
            } else {
                high = mid;// Otherwise, the minimum element is at mid or in the left half
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr1 = {15, 18, 2, 3, 6, 12};
        int[] arr2 = {7, 9, 11, 12, 5};
        int[] arr3 = {1, 2, 3, 4, 5}; // No rotation

        System.out.println("Rotation count (arr1): " + findKRotation(arr1)); // Output: 2
        System.out.println("Rotation count (arr2): " + findKRotation(arr2)); // Output: 4
        System.out.println("Rotation count (arr3): " + findKRotation(arr3)); // Output: 0
    }
}

 
 /* 
 class Solution {
    public static int findKRotation(int[] arr) {
        int low = 0, high = arr.length - 1;
        int ans = Integer.MAX_VALUE;
        int index = -1;
        
        while (low <= high) {
            int mid = (low + high) / 2;

            // If the search space is already sorted
            // then arr[low] will always be the minimum in that search space
            if (arr[low] <= arr[high]) {
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }
                break;
            }

            // If left part is sorted
            if (arr[low] <= arr[mid]) {
                // Keep the minimum
                if (arr[low] < ans) {
                    index = low;
                    ans = arr[low];
                }

                // Eliminate left half
                low = mid + 1;
            } else { // If right part is sorted

                // Keep the minimum
                if (arr[mid] < ans) {
                    index = mid;
                    ans = arr[mid];
                }

                // Eliminate right half
                high = mid - 1;
            }
        }
        return index; // Index of minimum element is the rotation count
    }
 }
 public class findKRotation{
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2, 3};
        int ans = findKRotation(arr);
        System.out.println("The array is rotated " + ans + " times.");
    }
 }
*/