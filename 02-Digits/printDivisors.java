import java.util.Scanner;
public class printDivisors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        long n = sc.nextLong();
        int divisorCount = 0;
        int Sum =0 ;
        System.out.println("The divisors are: ");
        for (int i = 1; i<= n; i++) {
            if(n % i == 0){
                System.out.print(" "+ i);
                 Sum +=i;
                divisorCount++;
            }
        }
        System.out.println();
        System.out.println("Total number of divisors are :"+divisorCount);
        System.out.println("The Sum of Divisor is "+ Sum);

    }
}

