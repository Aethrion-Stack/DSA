
import java.util.*;
 
class Solution3 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        generateSubset(nums, 0, new ArrayList<>(), result);
        return result;
    }

    public void generateSubset(int[] nums, int index, List<Integer> current, List<List<Integer>> result) {
        // Add the current subset to the result list
        result.add(new ArrayList<>(current));

        // Recursively generate subsets
        for (int i = index; i < nums.length; i++) {
            // Include nums[i] in the current subset
            current.add(nums[i]);
            // Recur with the next index
            generateSubset(nums, i + 1, current, result);
            // Backtrack: remove the last element to explore other subsets
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        Solution3 solution = new Solution3();
        int[] nums = {1, 2, 3};
        System.out.println(solution.subsets(nums));
    }
}