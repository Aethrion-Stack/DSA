class Solution3 {
    public int countGoodNumbers(long n) {
        int MOD = 1_000_000_007;
        long evenChoices = 5; 
        long primeChoices = 4; 

        long result = 1;
        for (int i = 0; i < n; i++) {
            if (i%2 == 0) {
                result = result * evenChoices % MOD;
            }else{
                result = result * primeChoices % MOD;
            }
        }
        return (int) result;
    }
    public static void main(String[] args) {
        Solution3 sol = new Solution3();
        System.out.println("Good strings of length 1: " + sol.countGoodNumbers(1)); // 5
        System.out.println("Good strings of length 2: " + sol.countGoodNumbers(2)); // 20
        System.out.println("Good strings of length 3: " + sol.countGoodNumbers(3)); // 100
        System.out.println("Good strings of length 4: " + sol.countGoodNumbers(4)); //400
    }
}