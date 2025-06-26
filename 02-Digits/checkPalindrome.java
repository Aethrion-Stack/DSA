import java.util.*;

public class checkPalindrome {

    static class Solution {  // Make this static so it can be accessed in the static context
        int x,n;
        public boolean isPalindrome(int x) {
            x =(int) n;
            // If the number is negative, it cannot be a palindrome
            if (n < 0) {
                return false;
            }

             n = x;  // Use n to store the original number
            int reverse = 0;
            
            System.out.print("Reversed number = ");
            while (n >0) {
                int mod = n % 10;
                reverse = reverse * 10 + mod;  // Build the reversed number
                n = n / 10;
            }

            System.out.println(reverse);
            
            // Check if the original number is the same as the reversed number
            if (x== reverse) {
                return true;  // It's a palindrome
            } else {
                return false;  // It's not a palindrome
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        x=sc.nextInt();
        Solution soln = new Solution();
        System.out.println(soln.isPalindrome(131));  // Output true
    }
}
