import java.util.Arrays;


 /*
       // 9 ms TC 
     * class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode cur = head;
        int count = 0;

        // Step 1: Count the number of nodes
        while (cur != null) {
            count++;
            cur = cur.next;
        }

        // Step 2: Copy values to array
        int[] arr = new int[count];
        cur = head;
        for (int i = 0; i < count; i++) {
            arr[i] = cur.val;
            cur = cur.next;
        }

        // Step 3: Sort the array
        Arrays.sort(arr);

        // Step 4: Copy sorted values back to linked list
        cur = head;
        for (int i = 0; i < count; i++) {
            cur.val = arr[i];
            cur = cur.next;
        }

        return head;
    }
}

     */

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class sortLL {
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(4);
        Node n3 = new Node(2);
        Node n4 = new Node(5);

        Node head = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        System.out.println("Original Linked List:");
        printLL(head);

        head = sortLL(head);

        System.out.println("Sorted Linked List:");
        printLL(head);
    }

    public static Node sortLL(Node head) {
        
        if (head == null || head.next == null) {
            return head; // No sorting needed for empty or single-node list
        }

        // Count the number of nodes in the linked list
        Node cur = head;
        int count = 0;

        while (cur != null) {
            count++;
            cur = cur.next;
        }

        // Create an array to store the data from the linked list
        int[] arr = new int[count];
        cur = head;

        for (int i = 0; i < count; i++) {
            arr[i] = cur.data;
            cur = cur.next;
        }

        // Sort the array
        Arrays.sort(arr);

        // Copy the sorted data back to the linked list
        cur = head;
        for (int i = 0; i < count; i++) {
            cur.data = arr[i];
            cur = cur.next;
        }

        return head;
    }

    public static void printLL(Node head) {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data);
            if (cur.next != null) {
                System.out.print("->");
            }
            cur = cur.next;
        }
        System.out.println();
    }
}
