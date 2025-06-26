import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution8 {
    public int[] asteroidCollision(int[] asteroids) {
        List<Integer> st = new ArrayList<>(); // Corrected instantiation of List

        int n = asteroids.length;

        for (int i = 0; i < n; i++) {
            if (asteroids[i] > 0) {
                st.add(asteroids[i]); // Add positive asteroid to the list
            } else {
                while (!st.isEmpty() && st.get(st.size() - 1) > 0 && st.get(st.size() - 1) < Math.abs(asteroids[i])) {
                    st.remove(st.size() - 1); // Remove the smaller positive asteroid
                }
                if (!st.isEmpty() && st.get(st.size() - 1) == Math.abs(asteroids[i])) {
                    st.remove(st.size() - 1); // Remove both asteroids if equal in size
                } else if (st.isEmpty() || st.get(st.size() - 1) < 0) {
                    st.add(asteroids[i]); // Add the negative asteroid if no collision
                }
            }
        }

        // Convert the list to an array
        int[] result = new int[st.size()];
        for (int i = 0; i < st.size(); i++) {
            result[i] = st.get(i);
        }

        return result;
    }

    public static void main(String[] args) {
        int arr[] = {4, 7, 1, 1, 2, -3, -7, 17, 15, -18, -19};
        Solution8 sol = new Solution8();

        int[] result = sol.asteroidCollision(arr); 
        System.out.println(Arrays.toString(result)); 
    }
}
