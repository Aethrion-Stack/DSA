class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class loopLength {
    public static void main(String[] args) {
        // Creating the Nodes of LinkedList
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);
        Node n7 = new Node(7);
        Node n8 = new Node(8);

        // Linking the nodes
        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = n7;
        n7.next = n8;

        // Creating a cycle
        n8.next = n3;

        // Find loop length
        int length = loopLength(head);
        System.out.println("Length of the loop: " + length);
    }

    public static int loopLength(Node head) {
        Node slow = head;
        Node fast = head;

        // Detect loop using Floyd’s Cycle-Finding Algorithm
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // Cycle detected
            if (slow == fast) {
                int count = 1;
                fast = fast.next;

                // Count the length of the cycle
                while (fast != slow) {
                    count++;
                    fast = fast.next;
                }
                return count;
            }
        }
        // No loop found
        return 0;
    }
}
