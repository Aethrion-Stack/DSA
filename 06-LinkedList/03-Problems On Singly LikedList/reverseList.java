class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class reverseList {
    public static void main(String[] args) {
        // Creating the Nodes of LinkedList
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        // Linking the nodes
        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        System.out.print("Original List: ");
        printLinkedList(head);

        // Reversing the list
        head = reverseLinkedlist(head);

        System.out.print("Reversed List: ");
        printLinkedList(head);
    }

    // Function to reverse the linked list
    public static Node reverseLinkedlist(Node head) {
        Node temp = head;
        Node prev = null;

        while (temp != null) {
            Node front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;  // Return the new head of the reversed list
    }

    // Utility function to print the linked list
    public static void printLinkedList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

/* Brute Force Approach
  class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class reverseList {
    public static void main(String[] args) {
        // Creating the Nodes of LinkedList
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);

        // Linking the nodes
        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // Printing original list
        System.out.print("Original List: ");
        printLinkedList(head);

        // Reversing the list
        reverseLinkedlist(head);

        // Printing reversed list
        System.out.print("Reversed List: ");
        printLinkedList(head);
    }

    public static void reverseLinkedlist(Node head) {
        Node temp = head;
        Stack<Integer> stack = new Stack<>();

        // Push all node data onto the stack
        while (temp != null) {
            stack.push(temp.data);
            temp = temp.next;
        }

        // Pop the stack and assign data back to the nodes
        temp = head;
        while (temp != null) {
            temp.data = stack.pop();
            temp = temp.next;
        }
    }

    public static void printLinkedList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}*/
