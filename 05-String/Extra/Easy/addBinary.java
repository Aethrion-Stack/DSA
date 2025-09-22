/*
LeetCode 67. Add Binary
-----------------------
Given two binary strings a and b, return their sum as a binary string.

A binary string is a string consisting only of '0' and '1'.

Example 1:
Input: a = "11", b = "1"
Output: "100"

Example 2:
Input: a = "1010", b = "1011"
Output: "10101"
*/



class Solution02 {
    public String addBinary(String a, String b) {
        // Start from the last index (rightmost bit) of both strings
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0; // carry from previous addition

        StringBuilder sb = new StringBuilder(); // to build the result bits

        // Loop until we’ve processed all bits of both strings and there’s no carry left
        for (; i >= 0 || j >= 0 || carry != 0; i--, j--) {
            int sum = carry; // begin sum with carry from previous iteration

            // If a still has bits left, add its current bit value (convert char to int by -'0')
            if (i >= 0) sum += a.charAt(i) - '0';

            // If b still has bits left, add its current bit value
            if (j >= 0) sum += b.charAt(j) - '0';

            // sum can be 0, 1, 2 or 3:
            // 0: 0+0+carry0
            // 1: one 1 among them
            // 2: two 1’s → write 0 carry 1
            // 3: three 1’s → write 1 carry 1

            sb.append(sum % 2); // the current bit to append = remainder when sum divided by 2

            carry = sum / 2;    // new carry = integer division of sum by 2 (0 or 1)
            // (this is like in binary addition: 1+1=10 → write 0 carry 1)
        }

        // We built the answer from least significant bit to most, so reverse at the end
        return sb.reverse().toString();
    }
}
/*
What `sum % 2` does?
- In binary, each digit can only be 0 or 1.
- When adding two binary digits plus a carry, `sum` can be 0, 1, 2, or 3.
- `sum % 2` gives the current bit to write in the result.

Examples:
- If sum = 0 → sum % 2 = 0  → 0 + 0 + 0 → write 0
- If sum = 1 → sum % 2 = 1  → 1 + 0 + 0 → write 1
- If sum = 2 → sum % 2 = 0  → 1 + 1 + 0 → write 0, carry 1
- If sum = 3 → sum % 2 = 1  → 1 + 1 + 1 → write 1, carry 1

Why it works:
- Binary numbers are base 2, so each digit is 0 or 1.
- `% 2` gives the remainder when dividing by 2, which is the current bit:
    - remainder 0 → bit 0
    - remainder 1 → bit 1
- `/ 2` gives the carry for the next higher bit.
*/


/* 
Why Carry = Sum / 2 ?
When adding two binary digits (bits), each bit can be either 0 or 1.
So when adding two bits along with a carry from the previous addition,
----------------------------------------------------------------------
In each step we compute:
- sum = current bit of a + current bit of b + carry

The possible sum values and what to do:
sum = 0 → write 0, carry 0
sum = 1 → write 1, carry 0
sum = 2 → write 0, carry 1  (because 1+1 = 10 in binary)
sum = 3 → write 1, carry 1  (because 1+1+1 = 11 in binary)

This is exactly why:
- the bit to append is sum % 2  (remainder when divided by 2)
- the carry for the next step is sum / 2 (integer division)

Example:
1 + 1 = 10 → we append 0 and carry 1
1 + 1 + carry 1 = 11 → we append 1 and carry 1
*/