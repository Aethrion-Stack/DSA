class Solution64 {
    public int countHomogenous(String s) {
        int mod = 1000000007;    // Large prime number for modulo to avoid overflow
        long ans = 0;            // To store the final count of homogeneous substrings
        int n = s.length();      // Length of the input string

        int i = 0;               // Pointer to iterate through the string
        while (i < n) {
            char c = s.charAt(i);  // Current character to count consecutive occurrences
            long count = 0;        // Count of consecutive characters equal to c

            // Count how many times character c repeats consecutively starting at index i
            while (i < n && s.charAt(i) == c) {
                count++;          // Increase count for each matching character
                i++;              // Move to the next character
            }

            // Calculate the number of homogeneous substrings from this group
            // Formula for number of substrings from consecutive identical chars:
            // count * (count + 1) / 2
            // Apply modulo to keep number in range and add to the answer
            ans = (ans + (count * (count + 1) / 2) % mod) % mod;
        }

        // Return the total count modulo 1,000,000,007 as an integer
        return (int) ans;
    }
}
