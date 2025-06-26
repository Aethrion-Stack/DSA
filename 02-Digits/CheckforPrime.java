import java.util.*;
public class CheckforPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int n = sc.nextInt();
        int divisorCount = 0;
        System.out.println("The divisors are: ");
        for (int i = 1; i<= n; i++) {
            if(n % i == 0){
                System.out.print(" "+ i);
                divisorCount++;
            }
           // 
        }
        System.out.println(); 
        if (divisorCount == 2) 
        System.out.println("True,it is a Palindrome");
    else
        System.out.println("False,its not a Palindrome");
    }
}
