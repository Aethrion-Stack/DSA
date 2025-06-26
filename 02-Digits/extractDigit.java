import java.util.Scanner;
import java.util.*;

public class extractDigit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        
        while (n>0) {
            int digit = n %10;
             n=n/10;
        System.out.println("Extracted digit is: "+ digit);

        }
    }
}