class Solution2 {
    public double myPow(double x, int n) {
        double ans = 1.0;
        long power = n; // Use long to handle edge case of Integer.MIN_VALUE
        
        if (power < 0) {
            power = -power;
            x = 1 / x;  // x^-2 = 1/x^2 
            
        }
        
        for (int i = 0; i < power; i++) {
            ans *= x;
        }
        
        return ans;
    }
    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        System.out.println("The Power is "+ sol.myPow(2.00000, 3));
        System.out.println("The Power is " + sol.myPow(2.00000, -3)); 
        System.out.println("The Power is " + sol.myPow(2.00000, 0));  
    }
}