import java.util.ArrayList;
import java.util.List;

class Solution6 {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;

        List<Integer> ls = new ArrayList<>();
        for (int i = 1; i <= nums.length; i++) {
            
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] != i) {
                    break;
                }else{
                    ls.add(i);
                }
            }
        }
        return ls;
    }
}


/* 448. Find All Numbers Disappeared in an Array
Given an array nums of n integers where nums[i] is in the range [1, n],
 return an array of all the integers in the range [1, n] that do not appear in nums. */