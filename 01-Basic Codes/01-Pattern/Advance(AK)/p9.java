public class p9 {
    public static void main(String[] args) {
        char arr[] = {'A', 'B', 'C', 'D', 'E'};
        int n = arr.length;
        for (int i = 0; i <= n; i++) {
            for (int j = i; j < arr.length; j++) {
                System.out.print(arr[j] + " ");
            }
            System.out.println();
        }
    }
}
