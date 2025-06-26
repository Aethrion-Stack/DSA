

/*// 4ms TC (Written by me)
  class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if(head == null || head.next == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow;
        ListNode prev = head;
        while(prev.next != mid){
            prev = prev.next;
        }
        prev.next = mid.next;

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

public class deleteMidNode {
    
    // Function to delete the middle node of a linked list
    // Brute Force Approach
 /*    public static Node deleteMiddle(Node head) {
        // Initialize a temporary node to traverse the linked list
        Node temp = head;
        int n = 0;

        // Count the number of nodes in the linked list
        while (temp != null) {
            n++;
            temp = temp.next;
        }

        // Calculate the index of the middle node
        int res = n / 2;

        // Reset the temporary node to the beginning of the linked list
        temp = head;

        // Traverse the list to find the middle node to delete
        while (temp != null) {
            res--;

            // If the middle node is found
            if (res == 0) {
                // Skip the middle node
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
*/
 // OPTIMAL APPROACH
   public static Node deleteMiddle(Node head){
        Node slow = head;
        Node fast = head;

        if (head == null || head.next == null) {
            return null;
        }

        fast = fast.next.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;

        return head;
  }
    // Helper function to print the linked list
    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Creating a sample linked list
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // Display the original linked list
        System.out.print("Original Linked List: ");
        printLL(head);

        // Deleting the middle node
        head = deleteMiddle(head);

        // Displaying the updated linked list
        System.out.print("Updated Linked List: ");
        printLL(head);
    }
}

