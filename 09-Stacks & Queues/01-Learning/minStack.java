import java.util.Stack;

public class minStack {
    static class MinStack {
        Stack<Long> st;
        Long min;

        /** initialize your data structure here. */
        public MinStack() {
            st = new Stack<>();
            min = Long.MAX_VALUE;
        }

        public void push(int value) {
            Long val = Long.valueOf(value); // Convert int to Long
            if (st.isEmpty()) {
                min = val;
                st.push(val);
            } else {
                if (val < min) {
                    st.push(2 * val - min);
                    min = val;
                } else {
                    st.push(val);
                }
            }
        }
        

        public void pop() {
            if (st.isEmpty()) return;

            Long val = st.pop();
            if (val < min) {
                min = 2 * min - val;
            }
        }

        public int top() {
            Long val = st.peek();
            if (val < min) {
                return min.intValue();
            }
            return val.intValue();
        }

        public int getMin() {
            return min.intValue();
        }
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(3);
        minStack.push(5);
        System.out.println(minStack.getMin()); // Output: 3
        minStack.push(2);
        minStack.push(1);
        System.out.println(minStack.getMin()); // Output: 1
        minStack.pop();
        System.out.println(minStack.getMin()); // Output: 2
        minStack.pop();
        System.out.println(minStack.top());    // Output: 5
        System.out.println(minStack.getMin()); // Output: 3
    }
}
