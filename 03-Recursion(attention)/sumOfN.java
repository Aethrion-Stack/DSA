public class sumOfN {
    void sum(int n,int sum){
        
        if(n<1)
         {
            System.out.println("The sum of N is "+sum);
        }
        else{
            sum(n-1,sum+n);
        System.out.println(sum);

        }
    }
    public static void main(String[] args) {
        sumOfN s = new sumOfN();
        s.sum(5,0);
    }
}
