import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int n1,n2;
        System.out.print("Enter the Numbers: ");
         n1 = sc.nextInt();
         n2 = sc.nextInt();
        int gcd = 1;
        
        for (int i = 1; i<= n1; i++) {
            if(n1 % i == 0 && n2 % i == 0 && i <=n1){
             gcd = i; 
            }
    }
        System.out.println("The GCD is "+gcd);
    }
}
// continuation ......................