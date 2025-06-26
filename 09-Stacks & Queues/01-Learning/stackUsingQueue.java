import java.util.*;

public class stackUsingQueue {

    public static void main(String[] args) {
        Stack s = new Stack();
        s.Push(3);
        s.Push(2);
        s.Push(4);
        s.Push(1);
        System.out.println("Top of the stack: " + s.Top());
        System.out.println("Size of the stack before removing element: " + s.Size());
        System.out.println("The deleted element is: " + s.Pop());
        System.out.println("Top of the stack after removing element: " + s.Top());
        System.out.println("Size of the stack after removing element: " + s.Size());
    }

}

class Stack {
    Queue<Integer> Q = new LinkedList<>();

    void Push(int x) {
        Q.add(x);
        for (int i = 0; i < Q.size()-1; i++) {
            Q.add(Q.remove());
        }
    }

    int Pop() {
        return Q.remove();
    }

    int Top() {
        return Q.peek();
    }

    int Size() {
        return Q.size();
    }
}
