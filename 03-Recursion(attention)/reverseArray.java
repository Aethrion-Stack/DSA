
import java.util.Scanner;

public class reverseArray {
   static int[] arr ;
   static int n;
    static int reverse(int i){
        
        if (i>=n/2) {
            return ;
        }
        int temp = arr[i];
        arr[i]=arr[n-(i+1)];
        arr[n-(i+1)]=temp;
        //swap(arr[i],arr[n-(i+1)]);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    //int[n] arr = new int[n];
    int n= sc.nextInt();
    }
}
