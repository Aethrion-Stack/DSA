
import java.util.Stack;

class Solution4{
    public int[] prevSmaller(int a[]){
      Stack<Integer>s = new Stack<>();
      int size = a.length;
      int[] result = new int[size];

      for (int i = 0; i < size; i++) {
      
        while (!s.isEmpty() && s.peek() >= a[i]) {
            s.pop();
        }
        if (s.isEmpty()) {
            result[i] = -1;
        }else{
            result[i] = s.peek();
        }
        s.push(a[i]);
    }
       return result; 
    }
    public static void main(String[] args) {
        int[] arr = {4, 10, 5, 8, 20, 15 , 3 ,12};

        Solution4 solution = new Solution4();
        int[] result = solution.prevSmaller(arr);

        System.out.println("Input Array: ");
        for (int val : arr) {
            System.out.print(val + " ");
        }

        System.out.println("\nOutput Array: ");
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}
/*
  // Same code logic Only Arraylist is used
 * import java.util.ArrayList;
import java.util.Stack;

public class Solution {
    public ArrayList<Integer> prevSmaller(ArrayList<Integer> A) {
        Stack<Integer> s = new Stack<>();
        int size = A.size();
        ArrayList<Integer> result = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            // Remove elements from the stack that are not smaller
            while (!s.isEmpty() && s.peek() >= A.get(i)) {
                s.pop();
            }

            // Assign the previous smaller element or -1 if no such element exists
            if (s.isEmpty()) {
                result.add(-1);
            } else {
                result.add(s.peek());
            }

            // Push the current element onto the stack
            s.push(A.get(i));
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>();
        A.add(4);
        A.add(10);
        A.add(5);
        A.add(8);
        A.add(20);
        A.add(15);
        A.add(3);
        A.add(12);

        Solution solution = new Solution();
        ArrayList<Integer> result = solution.prevSmaller(A);

        // Print input ArrayList
        System.out.print("Input Array: ");
        System.out.println(A);

        // Print result ArrayList
        System.out.print("Output Array: ");
        System.out.println(result);
    }
}

 */