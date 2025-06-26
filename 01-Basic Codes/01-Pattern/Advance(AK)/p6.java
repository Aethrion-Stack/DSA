public class p6 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            // Printing leading spaces
            for (int j = n - i; j > 0; j--) {
                System.out.print(" ");
            }
            // Printing the first and last row as solid
            if (i == 1 || i == n) {
                System.out.print("*****");
            } else {
                System.out.print("*");
                for (int j = 1; j <= 3; j++) {  // Corrected inner spaces
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
