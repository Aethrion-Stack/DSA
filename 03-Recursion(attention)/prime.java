import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n;
        System.out.println("Enter the number: ");
        n = sc.nextLong();
        int count = 0;
        
        for (long i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;
            }
        }
        
        if (count == 2) {
            System.out.println(n + " is a Prime number");
        } else {
            System.out.println(n + " is not a Prime number");
        }
    }
}