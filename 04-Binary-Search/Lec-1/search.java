
/* 
      Approach 1
 * class Solution {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            
            if (nums[mid] == target) {
                return mid;
            }
            else if (target > nums[mid]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        
        return -1;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] a = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 6;

        
        int index = solution.search(a, target);
        if (index == -1) {
            System.out.println("The target is not present.");
        } else {
            System.out.println("The target is at index: " + index);
        }
    }
}

*/

/*
 * Approach 2
 * 
   class Solution {

    public int binarySearch(int[] nums, int low, int high, int target) {
        if (low > high) return -1;  

        int mid = (low + high) / 2;  

        if (nums[mid] == target) return mid;  

        else if (target > nums[mid])  // Search in the right half
            return binarySearch(nums, mid + 1, high, target);

        return binarySearch(nums, low, mid - 1, target);  
    }

    public int search(int[] nums, int target) {
        return binarySearch(nums, 0, nums.length - 1, target);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] a = {3, 4, 6, 7, 9, 12, 16, 17};
        int target = 6;

        int index = solution.search(a, target);
        if (index == -1) {
            System.out.println("The target is not present.");
        } else {
            System.out.println("The target is at index: " + index);
        }
    }
}


 */
