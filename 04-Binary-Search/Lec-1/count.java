
/* Yes, absolutely — this problem can and should be solved efficiently using the first and 
last occurrence method via binary search, and then calculating the count of occurrences as:

                      count=lastIndex−firstIndex+1
 */
class Solution {

    public int findFirst(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int first = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                first = mid;
                high = mid - 1; // look left
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    public int findLast(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int last = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                last = mid;
                low = mid + 1; // look right
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return last;
    }

    public int countOccurrences(int[] nums, int target) {
        int first = findFirst(nums, target);
        if (first == -1) return 0; // target not found
        int last = findLast(nums, target);
        return last - first + 1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {1, 2, 2, 2, 3, 4};
        int target = 2;
        int count = sol.countOccurrences(nums, target);
        System.out.println("Occurrences of " + target + ": " + count); // Output: 3
    }
}


 /* 
class Solution {
    public static int firstOccurence(int arr[], int n, int x) {
        int low = 0;
        int high = n - 1;
        int result = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (x == arr[mid]) {
                result = mid;
                high = mid - 1;
            } else if (x < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static int lastOccurence(int arr[], int n, int x) {
        int low = 0;
        int high = n - 1;
        int result = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (x == arr[mid]) {
                result = mid;
                low = mid + 1;
            } else if (x < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static int count(int arr[], int n, int x) {
        int first = firstOccurence(arr, n, x);
        if (first == -1)
            return 0;
        int last = lastOccurence(arr, n, x);
        return (last - first + 1);
    }
}

public class count {
    public static void main(String[] args) {
        int nums[] = { 2, 2, 3, 3, 3, 3, 4 };
        int Answer = Solution.count(nums, 7, 3);
        System.out.println("The number of Occurence is " + Answer);
    }
}
*/