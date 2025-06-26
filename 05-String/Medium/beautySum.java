class Solution {
    public int beautySum(String s) {
        int totalBeauty = 0;            // To store the sum of beauty values of all substrings
        int n = s.length();             // Length of the input string

        // Outer loop picks the start index of the substring
        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];  // Frequency array for characters 'a' to 'z'
            // Every time the outer loop (i from 0 to n-1) starts a new iteration,
            // a new frequency array freq is created with all values initialized to 0
            
            // Inner loop picks the end index of the substring starting at i
            for (int j = i; j < n; j++) {
                // Increase frequency count for current character s.charAt(j)
                freq[s.charAt(j) - 'a']++;

                int maxFreq = 0;             // Max frequency in current substring
                int minFreq = Integer.MAX_VALUE;  // Min frequency in current substring (initialize large)
                
                // Check frequency array to find max and min frequencies (excluding zero freq)
                for (int f : freq) {
                    if (f > 0) {
                        maxFreq = Math.max(maxFreq, f);   // Update max frequency
                        minFreq = Math.min(minFreq, f);   // Update min frequency
                    }
                }

                // Beauty of current substring = maxFreq - minFreq
                totalBeauty += (maxFreq - minFreq); 
            }
        }
        
        // Return the sum of beauty values for all substrings
        return totalBeauty;
    }

    public static void main(String[] args) {
    Solution sol = new Solution();

    String test1 = "abaacc"; // Expected output: 5
    String test2 = "aabcb";  // Expected output: 5
    String test3 = "abcdef"; // Expected output: 0 (all unique characters)

    System.out.println("Beauty sum of \"" + test1 + "\": " + sol.beautySum(test1));
    System.out.println("Beauty sum of \"" + test2 + "\": " + sol.beautySum(test2));
    System.out.println("Beauty sum of \"" + test3 + "\": " + sol.beautySum(test3));
}

}
