class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class addOne {
    public static void main(String[] args) {
        // Create the linked list: 1 -> 2 -> 3 -> null
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);

        Node head = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = null;

        // Print the original linked list
        System.out.println("The Original Linked List:");
        print(head);

        // Add 1 to the last node
        head = addOne(head);

        // Print the updated linked list
        System.out.println("The Updated Linked List:");
        print(head);
    }

    public static Node addOne(Node head) {
        // Traverse to the last node
        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }

        // Increment the data of the last node
        cur.data = cur.data + 1;

        return head; // Return the updated head
    }

    public static void print(Node head) {
        // Traverse and print the linked list
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + " -> ");
            cur = cur.next;
        }
        System.out.println("null");
    }
}


/*
 * class Solution {
    // Helper to reverse a linked list
    private ListNode reverse(ListNode head) {
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }

    public ListNode addOne(ListNode head) {
        // Step 1: Reverse the list
        head = reverse(head);

        // Step 2: Add 1 to the reversed list
        ListNode curr = head;
        int carry = 1;

        while (curr != null) {
            int sum = curr.val + carry;
            curr.val = sum % 10;
            carry = sum / 10;

            // If no carry, we can stop early
            if (carry == 0) break;

            // If we're at the end and carry is still left, add a new node
            if (curr.next == null && carry > 0) {
                curr.next = new ListNode(0); // dummy for loop
            }

            curr = curr.next;
        }

        // Step 3: Reverse back and return
        return reverse(head);
    }
}

 */
