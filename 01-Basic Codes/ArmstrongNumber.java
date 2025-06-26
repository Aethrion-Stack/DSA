import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        // Create a scanner object to take user input
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        
        // Store the original number for comparison
        int originalNum = num;

        // Find the number of digits in the number
        int numOfDigits = String.valueOf(num).length();
        
        int sum = 0;
        
        // Extract each digit, raise it to the power of numOfDigits, and sum it
        while (num != 0) {
            int digit = num % 10;  // Get the last digit
            sum += Math.pow(digit, numOfDigits); // Add the digit raised to the power of numOfDigits
            num /= 10;  // Remove the last digit
        }

        // Check if the sum equals the original number
        if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }

        // Close the scanner
        sc.close();
    }
}
