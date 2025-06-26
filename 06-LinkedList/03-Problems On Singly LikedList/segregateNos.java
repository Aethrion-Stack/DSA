class Node {
    int data; // Data stored in the node
    Node next; // Pointer to the next node

    // Constructor to initialize a node with given data
    Node(int data) {
        this.data = data;
       // this.next = null; // By default, the next pointer is null
    }
}

public class segregateNos {
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n6 = new Node(6);

        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = null;

        head = segregateNos(head);
        printList(head);
    }

    public static Node segregateNos(Node head) {
        if (head == null) {
            return null;
        }

        Node evenHead = null, evenTail = null;
        Node oddHead = null, oddTail = null;
        Node current = head;

        // Separate odd and even numbers into two linked lists
        while (current != null) {
            if (current.data % 2 == 0) { // Even number
                if (evenHead == null) {
                    evenHead = current;
                    evenTail = current;
                } else {
                    evenTail.next = current;
                    evenTail = evenTail.next;
                }
            } else { // Odd number
                if (oddHead == null) {
                    oddHead = current;
                    oddTail = current;
                } else {
                    oddTail.next = current;
                    oddTail = oddTail.next;
                }
            }
            current = current.next;
        }

        // If no even numbers, return odd list
        if (evenHead == null) {
            return oddHead;
        }

        // If no odd numbers, return even list
        if (oddHead == null) {
            return evenHead;
        }

        // Combine even and odd lists
        evenTail.next = oddHead;
        oddTail.next = null;

        return evenHead; // The head of the new list is the even list
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + "-> ");
            current = current.next;
        }
        System.out.println("null");
    }
}



/*
 * class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;  // To connect at the end of odd list

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        // Connect the even list at the end of odd list
        odd.next = evenHead;

        return head;
    }
}

 */
