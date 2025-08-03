
import java.util.HashSet;
import java.util.Set;

class Solution4 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            // Remove element that is out of the sliding window
            if (i > k) {
                set.remove(nums[i - k - 1]);
            }

            // Check for duplicate in current window
            if (!set.add(nums[i])) {
                return true;
            }
        }

        return false;
    }
}

/* class Solution4 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>(); // value -> index

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int prevIndex = map.get(nums[i]);
                if (i - prevIndex <= k) {
                    return true;
                }
            }
            // Always update with the latest index
            map.put(nums[i], i);
        }

        return false;
    }
}
 */



/* class Solution4 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] == nums[j] && Math.abs(i-j) <= k) {
                    return true;
                }
            }
        }
        return false;
    }
} */