
/*
   // 1 ms TC (Written by me) same logic as below
 * class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy node to simplify result list creation
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        // Variable to store carry from each digit addition
        int carry = 0;

        // Traverse both lists until all digits are processed
        while (l1 != null || l2 != null) {
            // Initialize sum with previous carry
            int sum = carry;

            // Add value from l1 if available
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            // Add value from l2 if available
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            // Update carry for next iteration
            carry = sum / 10;

            // Create new node with the unit digit of sum
            sum = sum % 10;
            temp.next = new ListNode(sum);

            // Move to the next position in the result list
            temp = temp.next;
        }

        // If carry is remaining after full traversal, create an extra node
        if (carry > 0) {
            temp.next = new ListNode(carry);
        }

        // Return the head of the resulting list (skipping dummy node)
        return dummy.next;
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

public class addTwoNos {
    public static void main(String[] args) {
        // Initialize the first linked list: l1 = 2 -> 4 -> 3
        Node l1 = new Node(2);
        l1.next = new Node(4);
        l1.next.next = new Node(3);
        
        // Initialize the second linked list: l2 = 5 -> 6 -> 4
        Node l2 = new Node(5);
        l2.next = new Node(6);
        l2.next.next = new Node(4);

        // Create an instance of the class and call addTwoNumbers
        addTwoNos solution = new addTwoNos();
        Node result = solution.addTwoNumbers(l1, l2);
        
        // Print the result linked list
        printLinkedList(result);
    }

    public Node addTwoNumbers(Node l1, Node l2) {
        Node dummy = new Node(0); // Create a dummy node with value 0
        Node temp = dummy; // Temporary pointer to track the current node
        int carry = 0; // Variable to store the carry value
        
        // Traverse both lists and the carry value
        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry; // Initialize sum with the carry value
            
            // Add value from l1 if it is not null
            if (l1 != null) {
                sum += l1.data;
                l1 = l1.next;
            }
            
            // Add value from l2 if it is not null
            if (l2 != null) {
                sum += l2.data;
                l2 = l2.next;
            }
            
            // Calculate new carry for next iteration
            carry = sum / 10;
            
            // Create a new node for the current digit
            Node node = new Node(sum % 10);
            
            // Link the new node to the result list
            temp.next = node;
            temp = temp.next;
        }
        
        return dummy.next; // Return the list starting from the first node (skip the dummy)
    }

    public static void printLinkedList(Node node) {
        while (node != null) {
            System.out.print(node.data + "->");
            node = node.next;
        }
        System.out.println("null"); // End the output with "null"
    }
}
