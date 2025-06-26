class Solution9 {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int largest = nums[i];
            int smallest = nums[i];
            for (int j = i + 1; j < n; j++) {
                largest = Math.max(largest, nums[j]);
                smallest = Math.min(smallest, nums[j]);

                sum += (largest - smallest);
            }
        }
        return sum; 
    }

    public static void main(String[] args) {
        Solution9 sol = new Solution9();

        int[] nums = {1, 2, 3};
        long result = sol.subArrayRanges(nums);

        System.out.println(result); // Output: 4
    }
}
