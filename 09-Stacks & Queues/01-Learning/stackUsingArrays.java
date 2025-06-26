
import java.util.Scanner;

public class stackUsingArrays {
   private int top = -1;
   private int n;
   private int[] arr;

   public void initializeStack(int size) {
       n = size;
       arr = new int[n];
   }

   public void push(int i) {
       if (top == n - 1) {
           System.out.println("Stack is Full!");
       } else {
           top++;
           arr[top] = i;
           System.out.println("Pushed element: " + i);
       }
   }

   public void pop() {
       if (top == -1) {
           System.out.println("Stack is Empty!");
       } else {
           int poppedElement = arr[top];
           top--;
           System.out.println("Popped element is " + poppedElement);
       }
   }

   public void peek() {
       if (top == -1) {
           System.out.println("Stack is Empty!");
       } else {
           int peekElement = arr[top];
           System.out.println("Peek element is " + peekElement);
       }
   }

   public void isFull() {
       if (top == n - 1) {
           System.out.println("Stack is Full");
       } else {
           System.out.println("Stack is not Full");
       }
   }

   public void isEmpty() {
       if (top == -1) {
           System.out.println("Stack is Empty");
       } else {
           System.out.println("Stack is not Empty");
       }
   }

   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       stackUsingArrays op = new stackUsingArrays();

       System.out.print("Enter the size of the stack: ");
       int size = sc.nextInt();

       op.initializeStack(size);

       int choice;
       do {
           // Display menu
           System.out.println("\n1) push()");
           System.out.println("2) pop()");
           System.out.println("3) peek()");
           System.out.println("4) isFull()");
           System.out.println("5) isEmpty()");
           System.out.println("6) Exit");

           System.out.print("Enter the Choice: ");
           choice = sc.nextInt();

           // Handle the user's choice
           switch (choice) {
               case 1:
                   System.out.print("Enter the element to push: ");
                   int element = sc.nextInt();
                   op.push(element);
                   break;

               case 2:
                   op.pop();
                   break;

               case 3:
                   op.peek();
                   break;

               case 4:
                   op.isFull();
                   break;

               case 5:
                   op.isEmpty();
                   break;

               case 6:
                   System.out.println("Exiting...");
                   break;

               default:
                   System.out.println("Invalid Choice!!");
                   break;
           }
       } while (choice != 6); // Repeat until the user chooses to exit

       sc.close();
   }
}
