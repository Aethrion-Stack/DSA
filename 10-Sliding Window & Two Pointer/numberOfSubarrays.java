class Solution5 {
    // 10ms TC
    public int numberOfSubarrays(int[] nums, int goal){
        return countSubarray(nums, goal) - countSubarray(nums, goal - 1);
    }
    public int countSubarray(int[] nums, int k) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int count = 0;

        if (k < 0) return 0;

        while (right < nums.length) {
            sum += nums[right] % 2; // Add current element
            
            while (sum > k) { // Reduce window if sum exceeds goal
                sum -= nums[left] % 2;
                left++;
            } 
            
            count += right - left + 1; // Count subarrays ending at 'right'
            right++; // Move right pointer
        }
        
        return count; // Return final count
    }
    public static void main(String[] args) {
        Solution5 sol = new Solution5();
        int[] arr = {1,1,2,1,1};
        int[] arr1 = {2,4,6};
        System.out.println("The number of Sub-Arrays is : " + sol.numberOfSubarrays(arr, 3));
        System.out.println("The number of Sub-Arrays is : " + sol.numberOfSubarrays(arr1, 1));
    }
}

