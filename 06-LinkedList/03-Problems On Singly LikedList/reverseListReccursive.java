class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class reverseListReccursive {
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

        // Reversing the list recursively
        head = reverseLinkedlist(head);

        System.out.print("Reversed List: ");
        printLinkedList(head);
    }

    // Recursive function to reverse the linked list
    public static Node reverseLinkedlist(Node head) {
        // Base case: empty list or last node
        if (head == null || head.next == null) {
            return head;
        }

        // Recursive call to reverse the rest of the list
        Node newHead = reverseLinkedlist(head.next);

        // Reverse the current node
        head.next.next = head;
        head.next = null;

        return newHead;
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


/*
//  
//  * Definition for singly-linked list.
//  * public class ListNode {
//  *     int val;
//  *     ListNode next;
//  *     ListNode() {}
//  *     ListNode(int val) { this.val = val; }
//  *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//  * }
//  
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;

        if(head == null || head.next == null){
            return head;
        }
        ListNode newHead = reverseList(head.next);
        ListNode front = head.next;
        front.next = head;
        head.next = null;

     return newHead;

    }
}
 */
