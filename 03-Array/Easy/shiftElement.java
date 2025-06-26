/* This is Correct Code */
class Solution {
     
        public static void solve(int arr[], int n) {
              int temp = arr[0]; // storing the first element of array in a variable
              for (int i = 0; i < n - 1; i++) {
                arr[i] = arr[i + 1];
              }
              arr[n - 1] = temp; // assigned the value of variable at the last index
              for (int i = 0; i < n; i++) {
                System.out.print(arr[i]+" ");
              }
    }
}public class shiftElement {
    public static void main(String[] args) {
       // Solution sol = new Solution();
        int[] arr ={1,2,3,4,5,6,7};

        Solution.solve(arr, 7);
    }
}


