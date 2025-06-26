public class p1 {
    public static void main(String[] args) {
        int n = 4;
        
        // Upper half of the butterfly
        for (int i = 1; i <= n; i++) {
            // Print first part of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            // Print spaces in the middle
            for (int k = 1; k <= 2 * (n - i); k++) {
                System.out.print(" ");
            }
            
            // Print second part of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            // Move to the next line
            System.out.println();
        }

        // Lower half of the butterfly
        for (int i = n; i >= 1; i--) {
            // Print first part of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            // Print spaces in the middle
            for (int k = 1; k <= 2 * (n - i); k++) {
                System.out.print(" ");
            }
            
            // Print second part of the butterfly
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            
            // Move to the next line
            System.out.println();
        }
    }
}
