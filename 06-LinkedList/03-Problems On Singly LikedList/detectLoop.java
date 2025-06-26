
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null; // Explicitly set to null for clarity
    }
}
/* 
// Brute Force Approach
public class detectLoop {
    public static boolean detectLoop(Node head) {
        Node cur = head;

        // Corrected Map declaration
        Map<Node, Integer> nodeMap = new HashMap<>();

        while (cur != null) {
            // Corrected method name: containsKey (capital 'K')
            if (nodeMap.containsKey(cur)) {
                return true;
            }
            // Added correct data type for value in the map
            nodeMap.put(cur, 1);
            cur = cur.next;
        }
        return false;
    }*/

    // Optimal Approach
    public class detectLoop {
        public static boolean detectLoop(Node head) {
            Node cur = head;
            Node slow = head;
            Node fast = head;

           while(fast !=null && fast.next !=null ){
            slow =slow.next;
            fast =fast.next.next;

            if(slow==fast) return true;
           }
            
           return false;
        }

    public static void main(String[] args) {
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5); // This creates a duplicate node

        // Linking the nodes
        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5; 
        //n5.next = null;
      // Creating a loop: Pointing n5's next to n2
       // n5.next = n2;

        // Check for loop and print the result
        if (detectLoop(head)) {
            System.out.println("Loop Exists in the Linked list!!!");
        } else {
            System.out.println("No Loop Exists in the Linked list.");
        }
    }
}

/*
//   * Definition for singly-linked list.
//  * class ListNode {
//  *     int val;
//  *     ListNode next;
//  *     ListNode(int x) {
//  *         val = x;
//  *         next = null;
//  *     }
//  * }
 
  public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

             if(slow == fast) return true ;
        }
        return false;

    }
}
 */
