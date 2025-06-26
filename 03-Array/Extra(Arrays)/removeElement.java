import java.util.ArrayList;
import java.util.List;

class Solution1 {
    public int removeElement(int[] nums, int val) {
        List<Integer> resultSet = new ArrayList<>();

        // Add non-val elements to resultSet
        for (int num : nums) {
            if (num != val) {
                resultSet.add(num);
            }
        }

        // Copy resultSet back to nums to modify it in-place
        for (int i = 0; i < resultSet.size(); i++) {
            nums[i] = resultSet.get(i);
        }

        // Return the new length
        return resultSet.size();
    }
}
