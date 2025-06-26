
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        
        while (low <= high) {
            int mid = (low + high) / 2;

            if (nums[mid] == target) {
                return mid; 
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1; 
            }
        }
        
        // Target is not present, return the position where it would be inserted
        return low;
    }
}

public class searchInsert {
    public static void main(String[] args) {
        Solution sol=new Solution();
        int[] arr = {1, 2, 4, 7};
       
        int ind =sol.searchInsert(arr, 6);
        System.out.println("The index is: " + ind);
    }
}
