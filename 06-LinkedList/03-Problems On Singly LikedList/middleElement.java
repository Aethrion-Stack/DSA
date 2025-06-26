

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
    }
}
public class middleElement {
    public static void main(String[] args) {
        Node n1 = new Node(10); // Creating the Nodes of LinkedList
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);
        Node n5 = new Node(50);

        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = null;

       traverse(head); // Uses Naive Approach
       TnH(head);      // Uses Tortoise & Hare Approach (Use this)
    }
    public static void TnH(Node head) {
        Node cur = head;
        Node slow = head;
        Node fast = head;
        int count = 0;
    
        System.out.println("Using Tortoise and hare approach: ");

        // Count the number of nodes
        while (cur != null) {
            count++;
            cur = cur.next;
        }
        System.out.println("The number of nodes are: " + count);
    
        // Traverse the list to find the middle element
        while (fast != null && fast.next != null) {
            slow = slow.next; // Move slow by one step
            fast = fast.next.next; // Move fast by two steps
        }
    
        // If the count is odd or even, slow will point to the correct middle
        System.out.println("The mid element is " + slow.data);
    }
    

    public static void traverse(Node head) {
        Node cur = head;
        int count = 0;
    
        System.out.println("Using Naive Approach: ");

        // Step 1: Calculate the total number of nodes
        while (cur != null) {
            count++;
            cur = cur.next;
        }
        System.out.println("The number of nodes are: " + count);
    
        // Step 2: Calculate the mid position (0-based index)
        int mid = count / 2;
    
        // Step 3: Traverse again to find the mid node
        cur = head; // Reset cur to head
        int index = 0; // Start from index 0
        while (index < mid) {
            cur = cur.next;
            index++;
        }
    
        // Step 4: Print the mid node value
        if (cur != null) {
            System.out.println("The mid node value is: " + cur.data);
        } else {
            System.out.println("The list is empty.");
        }
    }
    
}


/*
 * 
//  * Definition for singly-linked list.
//  * public class ListNode {
//  *     int val;
//  *     ListNode next;
//  *     ListNode() {}
//  *     ListNode(int val) { this.val = val; }
//  *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//  * }
 
public class ListNode {
     int val;
     ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
class Solution {
    public ListNode middleNode(ListNode head) {

        ListNode cur = head;
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
     return slow;
    }
}

*/