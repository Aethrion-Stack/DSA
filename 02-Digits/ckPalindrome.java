import java.util.*;
import java.util.Scanner;

public class ckPalindrome {
    
    static class Solution {
        public boolean isPalindrome(int n) {
            if (n < 0) {
                return false;  // Negative numbers are not palindromes
            }

            int original = n;  // Store the original number
            int reverse = 0;

            while (n > 0) {
                int mod = n % 10;  // Extract the last digit
                reverse = reverse * 10 + mod;  // Build the reversed number
                n = n / 10;  // Remove the last digit
            }

            // Return true if original number matches the reversed number
            return original == reverse;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int x = sc.nextInt();  // Read input from user
        sc.close();  // Close scanner

        Solution soln = new Solution();
        if (soln.isPalindrome(x)) {
            System.out.println(x + " is a palindrome.");
        } else {
            System.out.println(x + " is not a palindrome.");
        }
    }
}





