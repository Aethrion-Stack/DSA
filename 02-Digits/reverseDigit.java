import java.util.Scanner;
public class reverseDigit {
	public static int reverseNum(int n) {
		int reverse=0;
		while (n>0) {
			int mod = n%10;
              n=n/10;
			  reverse = (reverse*10)+mod;
		}
		
      return reverse;
	}
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
		System.out.print("Number in Reverse order is : "+ reverseNum(14000));
    }
}


