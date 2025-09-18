
class Solution2 {
    public boolean isPalindrome(int x) {
        String s = String.valueOf(x);
        int n = s.length();

        for (int i = 0; i < n / 2; i++) {
            if (s.charAt(i) != s.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }
}
/* 
class Solution2 {
    public boolean isPalindrome(int x) {
        if (x < 0) return false; // negatives can't be palindrome

        int original = x;
        int reversed = 0;
        while (x != 0) {
            int digit = x % 10;
            x = x / 10;
            reversed = reversed * 10 + digit;
        }
        return original == reversed;
    }
}

 */
// Problem: Palindrome Number
// Given an integer x, return true if x is a palindrome, false otherwise.
// A palindrome number reads the same backward as forward.
