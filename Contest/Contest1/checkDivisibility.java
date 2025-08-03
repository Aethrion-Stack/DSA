class Solution1 {
    public boolean checkDivisibility(int n) {
        char[] arr = String.valueOf(n).toCharArray();
        int totalSum = 0;
        int totalProduct = 1;

        for (int i = 0; i < arr.length; i++) {
            int digit = arr[i] - '0';
            totalSum += digit;
            totalProduct *= digit;
        }

        int total = totalSum + totalProduct;

        return n % total == 0;
    }
}
