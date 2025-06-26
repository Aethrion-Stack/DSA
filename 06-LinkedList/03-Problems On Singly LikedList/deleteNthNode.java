class Node {
    int data; 
    Node next; 

    Node(int data) {
        this.data = data;
    }
}

public class deleteNthNode {
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);

        Node head = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        int N = 3;

        System.out.println("Original Linked List:");
        printLinkedList(head);

        head = deleteNthNode(head, N);

        System.out.println("Linked List after deleting " + N + "-th node from the end:");
        printLinkedList(head);
    }

    public static Node deleteNthNode(Node head, int N) {
        // Calculate the size of the linked list
        Node cur = head;
        int count = 0;
        while (cur != null) {
            count++;
            cur = cur.next;
        }

        System.out.println("The size of the Linked List: " + count);

        // If the node to be deleted is the head
        if (N > count) {
            System.out.println("Invalid N, greater than the size of the list");
            return head;
        }
        if (N == count) {
            return head.next; // Remove the head node
        }

        // Find the node before the one to be deleted
        int target = count - N; // Position from the start
        cur = head;
        for (int i = 1; i < target; i++) {
            cur = cur.next;
        }

        // Delete the target node
        cur.next = cur.next.next;

        return head;
    }

    public static void printLinkedList(Node head) {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + " -> ");
            cur = cur.next;
        }
        System.out.println("null");
    }
}


/*
   class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        ListNode temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int pos = count - n + 1;

        // If the node to remove is the head
        if (pos == 1) return head.next;

        ListNode cur = head;

        // Move cur to the node just before the one to delete
        for (int i = 1; i < pos - 1; i++) {
            cur = cur.next;
        }

        // Remove the nth node from end
        cur.next = cur.next.next;

        return head;
    }
}

 */