class Solution02 {
    public boolean canJump(int[] nums) {
        // Tracks the maximum index you can reach so far
        int farthest = 0;
        
        // Iterate through every index
        for (int i = 0; i < nums.length; i++) {
            
            // If your current position is beyond the farthest point reachable,
            // you are stuck before reaching this index
            if (i > farthest) return false;
            
            // Update the farthest point using the current jump range
            farthest = Math.max(farthest, i + nums[i]);
        }
        
        // If the loop never returns false, the last index is reachable
        return true;
    }
}
