import java.util.*;

public class armstrongNum {
    static class Solution {
        public boolean isArmstrong(int n) {
            int originalNum = n;
            int ANum = 0;
            int numDigits = String.valueOf(n).length();  // Calculate the number of digits
            
            while (n > 0) {
                int modNum = n % 10;
                ANum += (int) Math.pow(modNum, numDigits);  // Raise the digit to the power of numDigits
                n = n / 10;
            }

            // Check if the sum of powers of digits is equal to the original number
            return originalNum == ANum;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();  // Read input
        
        Solution sol = new Solution();
        boolean result = sol.isArmstrong(n);
        
        if (result) {
            System.out.println(n + " is an Armstrong number.");
        } else {
            System.out.println(n + " is not an Armstrong number.");
        }
        
        sc.close();  // Close the scanner
    }
}