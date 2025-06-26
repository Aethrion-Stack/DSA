import java.util.Stack;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class isPalindriome {
    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(2);
        Node n4 = new Node(1);

        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        boolean result = isPalindriome(head);
        System.out.println("Is the linked list a palindrome? " + result);
    }

    public static boolean isPalindriome(Node head) {
        Stack<Integer> st = new Stack<>();  // LIFO
        Node temp = head;

        // Push all elements of the linked list into the stack
        while (temp != null) {
            st.push(temp.data);
            temp = temp.next;
        }

        // Reset temp to head to iterate the list again
        temp = head;

        // Compare each node's data with the top of the stack
        while (temp != null) {
            if (temp.data != st.pop()) {
                return false; // Not a palindrome
            }
            temp = temp.next;
        }

        return true; // If all elements match, it's a palindrome
    }
}

/*
 * class Solution {
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        // Step 1: Find the middle of the list
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half
        ListNode secondHalfHead = reverse(slow);

        // Step 3: Compare both halves
        ListNode firstHalf = head;
        ListNode secondHalf = secondHalfHead;
        while (secondHalf != null) {
            if (firstHalf.val != secondHalf.val) {
                return false;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        // (Optional) Step 4: Restore the original list by reversing again
        // reverse(secondHalfHead);

        return true;
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        return prev; // New head after reversing
    }
}

 */