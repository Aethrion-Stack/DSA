class Solution {
 // TC O(n)
    public int myAtoi(String s) {
        /*
         ✅ Approach: Implementing ATOI (ASCII to Integer) function
         1️⃣ Step 1: Trim the input string to remove any leading/trailing whitespaces
         2️⃣ Step 2: Handle optional '+' or '-' sign
         3️⃣ Step 3: Convert numeric characters to integer while avoiding overflow
         4️⃣ Step 4: Stop when non-digit is found or number is out of range
         5️⃣ Step 5: Apply the sign and return result
         
         🔐 Edge Cases:
         - String has only whitespaces → return 0
         - Starts with letters → return 0
         - Out of 32-bit signed integer range → clamp to Integer.MIN or MAX
         */

        // Step 1: Trim leading/trailing whitespace
        s = s.trim();  // removes spaces from beginning and end of the string
        if (s.isEmpty()) return 0;  // if string is empty after trimming, return 0

        // Step 2: Initialize variables
        int sign = 1;    // to store the sign of number (positive or negative)
        int index = 0;   // index to iterate over the string
        int result = 0;  // to build the final integer

        // Step 3: Handle sign
        // Check if the first character is '+' or '-' and set the sign accordingly
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            sign = (s.charAt(0) == '-') ? -1 : 1;
            index++; // move to next character
        }

        // Step 4: Convert digits and handle overflow
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            int digit = s.charAt(index) - '0'; // convert character digit to integer
                                             // '0' has an ASCII value of 48.
                                             // By subtracting '0', we map the character directly to its numeric value:
                                             //'3' - '0' = 51 - 48 = 3
                                             // e.g. '7' - '0' = 55 - 48 = 7

            // Check for overflow:
            // Before adding the digit, ensure result will not exceed Integer.MAX_VALUE
            // result * 10 + digit > Integer.MAX_VALUE
            // Rearranged to avoid overflow: result > (MAX - digit) / 10
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            // Add digit to the result and update index
            result = result * 10 + digit;
            index++;
        }

        // Step 5: Apply sign and return result
        return result * sign;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        // Test cases
        System.out.println(sol.myAtoi("42"));             // Output: 42
        System.out.println(sol.myAtoi("   -42"));         // Output: -42
        System.out.println(sol.myAtoi("4193 with words"));// Output: 4193
        System.out.println(sol.myAtoi("words and 987"));  // Output: 0
        System.out.println(sol.myAtoi("-91283472332"));   // Output: -2147483648 (Integer.MIN_VALUE)
    }
}
