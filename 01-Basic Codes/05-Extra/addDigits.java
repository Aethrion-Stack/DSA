class Solution04 {
    public int addDigits(int num) {
        while (num >= 10) {                // while num has more than 1 digit
            int sum = 0;
            while (num > 0) {              // sum its digits
                sum += num % 10;
                num /= 10;
            }
            num = sum;                     // repeat with the sum
        }
        return num;                        // now single digit
    }
}
