class Solution {
    public int[] findErrorNums(int[] nums) {
       Map<Integer, Integer> freq = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int missing = -1, repeating = -1;

        for (int i = 1; i <= n; i++) {
            if (!freq.containsKey(i)) {
                missing = i;
            } else if (freq.get(i) > 1) {
                repeating = i;
            }
        }
        return new int[]{repeating, missing};   
    }
}