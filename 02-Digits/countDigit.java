import java.util.Scanner;

public class countDigit {
    public static int countDigits(int n) {
        int count = 0;
        int originalNumber = n;  // Store the original value of n

        while (n > 0) {
            int digit = n % 10;  // Get the last digit of the number
            if (digit != 0 && originalNumber % digit == 0) {  // Check if digit divides originalNumber
                count++;  // Increment the count if the condition is true
            }
            n = n / 10;  // Remove the last digit from the number
        }
        
        return count;  // Return the total count of digits that divide n evenly
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        
        int result = countDigits(n);  // Call the countDigits method
        System.out.println("The number of digits that evenly divide the number is: " + result);
    
    }
}
