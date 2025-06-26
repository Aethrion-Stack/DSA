
// Note: pop() and push() functions are Important
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class stackUsingLL {
    private Node top;

    // Push operation
    public void push(int data) {
        Node n1 = new Node(data); // Creation of Node n1
        n1.next = top;
        top = n1;
        System.out.println("Pushed: " + data);
    }

    // Pop operation
    public void pop() {
        if (top == null) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.println("Popped: " + top.data);
            top = top.next;
        }
    }

    // Peek operation
    public void peek() {
        if (top == null) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.println("Top element: " + top.data);
        }
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        stackUsingLL stack = new stackUsingLL();

        while (true) {
            System.out.println("\n1) Push");
            System.out.println("2) Pop");
            System.out.println("3) Peek");
            System.out.println("4) Check if Empty");
            System.out.println("5) Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = sc.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.peek();
                    break;
                case 4:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is Empty!");
                    } else {
                        System.out.println("Stack is not Empty!");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
