class Solution3 {
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int left = 0;
        int[] count = new int[26]; // Array to count frequency of each character
        int maxCount = 0; // Maximum frequency of any character in the current window

        for (int right = 0; right < s.length(); right++) {
            // Increment the frequency of the current character
            count[s.charAt(right) - 'A']++;

            // Update the maxCount to the highest frequency of any character in the window
            // maxCount holds the count of element that is freq appearing in the string
            maxCount = Math.max(maxCount, count[s.charAt(right) - 'A']);

            // If the window size minus the maxCount character's count exceeds k, shrink the window
            // right - left + 1 = length(window), length(window) - maxCount ---> Gives no of replacements needed 
            // If the (no of replacements needed)  > k , then the string is invalid,hence inc the left
            if (right - left + 1 - maxCount > k) {
                count[s.charAt(left) - 'A']--; // Decrease the frequency of the character at left
                left++; // Shrink the window from the left
            }

            // Update maxLen with the current valid window size
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;

    }

    public static void main(String[] args) {
        Solution3 sol = new Solution3();
        String str = "ABAB";
        int result = sol.characterReplacement(str, 2);
        System.out.println(result); // Expected output: 4
    }
}





















/* 
       
         */