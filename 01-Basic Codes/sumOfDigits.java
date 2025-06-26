import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Get user input
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        int sum = 0;

        // Loop to sum the digits
        while (num != 0) {
            sum += num % 10;  // Get the last digit
            num /= 10;  // Remove the last digit
        }

        // Print the result
        System.out.println("Sum of digits: " + sum);
        
        sc.close();
    }
}
