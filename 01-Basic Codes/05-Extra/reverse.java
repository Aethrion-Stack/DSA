class Solution1 {
    public int reverse(int x) {
        int reversed = 0;  // will hold the reversed number

        while (x != 0) {
            // extract the last digit of x
            int digit = x % 10;
            // remove the last digit from x
            x = x / 10;

            // --- overflow check ---
            // if reversed is already greater than max/10, multiplying by 10 will overflow
            // if reversed equals max/10, then adding a digit > 7 would overflow (2147483647 ends with 7)
            if (reversed > Integer.MAX_VALUE / 10 ||
                (reversed == Integer.MAX_VALUE / 10 && digit > 7)) return 0;

            // same check for negative side
            // if reversed is less than min/10, multiplying by 10 will overflow
            // if reversed equals min/10, then adding a digit < -8 would overflow (-2147483648 ends with -8)
            if (reversed < Integer.MIN_VALUE / 10 ||
                (reversed == Integer.MIN_VALUE / 10 && digit < -8)) return 0;

            // append the digit to reversed
            reversed = reversed * 10 + digit;
        }

        // return the reversed number (or 0 if overflow occurred)
        return reversed;
    }
}
