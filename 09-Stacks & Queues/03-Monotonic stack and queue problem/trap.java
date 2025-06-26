
// This code was written by me and minor errors were corrected by AI
// Code acccepted by leetcode
class Solution6 {
    int n;

    public int trap(int[] height) {
        n = height.length;  // Initialize n with the length of the height array
        if (n < 3) return 0;  // If less than 3 elements, no water can be trapped
        
        // Get prefixMax and suffixMax arrays
        int[] prefixMax = prefixMax(height);
        int[] suffixMax = suffixMax(height);

        int total = 0;

        // Calculate trapped water for each element
        for (int i = 0; i < n; i++) {
            total += Math.min(prefixMax[i], suffixMax[i]) - height[i];
        }
        
        return total;
    }

    // Function to calculate the maximum height from the left for each index
    public int[] prefixMax(int[] height) {
        int[] prefix = new int[n];  
        prefix[0] = height[0];
        for (int i = 1; i < n; i++) {  
            prefix[i] = Math.max(prefix[i - 1], height[i]);
        }
        return prefix;
    }

    // Function to calculate the maximum height from the right for each index
    public int[] suffixMax(int[] height) {
        int[] suffix = new int[n];  
        suffix[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {  
            suffix[i] = Math.max(suffix[i + 1], height[i]);
        }
        return suffix;
    }

    public static void main(String[] args) {
        Solution6 solution = new Solution6();
        
        // Example input
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        
        // Output the result
        int result = solution.trap(height);
        System.out.println("Total water trapped: " + result);
    }
}
