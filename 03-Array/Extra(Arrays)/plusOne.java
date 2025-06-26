class Solution2 {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        // Traverse the array from the last digit
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) { 
                digits[i]++; // If the digit is not 9, just increment and return
                return digits;
            }
            digits[i] = 0; // If digit is 9, set to 0 and continue (carry over)
        }

        // If all digits were 9, we need a new array (e.g., 999 → 1000)
        int[] newNumber = new int[n + 1];
        newNumber[0] = 1;
        return newNumber;
    }
}
