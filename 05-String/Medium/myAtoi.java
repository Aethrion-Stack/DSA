class Solution4 {
    public int myAtoi(String s) {
        // Step 1: Trim leading/trailing whitespace
        s = s.trim();
        if (s.isEmpty()) return 0;

        // Step 2: Initialize variables
        int sign = 1, index = 0, result = 0;

        // Step 3: Handle sign
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            sign = (s.charAt(0) == '-') ? -1 : 1;
            index++;
        }

        // Step 4: Convert digits and handle overflow
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            int digit = s.charAt(index) - '0';// '0' has an ASCII value of 48.
                                             // By subtracting '0', we map the character directly to its numeric value:
                                             //'3' - '0' = 51 - 48 = 3
                                            //'7' - '0' = 55 - 48 = 7

            // Check for overflow
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            index++;
        }

        // Step 5: Apply sign and return result
        return result * sign;
    }

    public static void main(String[] args) {
        Solution4 sol = new Solution4();
        
        // Test cases
        System.out.println(sol.myAtoi("42"));            // Output: 42
        System.out.println(sol.myAtoi("   -42"));        // Output: -42
        System.out.println(sol.myAtoi("4193 with words"));// Output: 4193
        System.out.println(sol.myAtoi("words and 987")); // Output: 0
        System.out.println(sol.myAtoi("-91283472332"));  // Output: -2147483648 (Integer.MIN_VALUE)
    }
}






























