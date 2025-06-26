
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}
public class loopStartNode{
    public static void main(String[] args) {
         // Creating the Nodes of LinkedList
         Node n1 = new Node(1);
         Node n2 = new Node(2);
         Node n3 = new Node(3);
         Node n4 = new Node(4);
         Node n5 = new Node(5);
         Node n6 = new Node(6);
         Node n7 = new Node(7);
         Node n8 = new Node(8);
 
         // Linking the nodes
         Node head = n1;
         head.next = n2;
         n2.next = n3;
         n3.next = n4;
         n4.next = n5;
         n5.next = n6;
         n6.next = n7;
         n7.next = n8;
         //Creating a cycle
         n8.next = n3; 

       Node loopStartNode = firstNode(head);
       if (loopStartNode != null) {
        System.out.println("Loop Exists in the Linked List and Loop starts at " + loopStartNode.data);
       }else{
       System.out.println("Loop does not exists in the Linked List");
       }

    }
    public static Node firstNode(Node head){
       Node slow = head;
       Node fast = head;

       while (fast != null && fast.next != null ) {
        slow = slow.next;
        fast = fast.next.next;

           if(slow == fast){
            slow = head;

            while(slow != fast){
              slow = slow.next;
              fast = fast.next;
            }
            return slow;
           }

           
       }
       return null;
    }
}

/*

 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 
  public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            
            if(slow == fast){
                slow = head;
                while(slow != fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                     return slow;

            }
        }
    return null;
    }
}
 */