// Code to segregate 0s , 1s ,2s
import java.util.Arrays;

/*
 * public class ListNode {
     int val;
     ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
class Solution43 {
    public ListNode sortList(ListNode head) {
        // Dummy heads for 0s, 1s, and 2s
        ListNode zeroDummy = new ListNode(-1);
        ListNode oneDummy = new ListNode(-1);
        ListNode twoDummy = new ListNode(-1);

        // Tails for 0s, 1s, and 2s
        ListNode zero = zeroDummy, one = oneDummy, two = twoDummy;

        // Traverse the original list
        ListNode temp = head;
        while (temp != null) {
            if (temp.val == 0) {
                zero.next = temp;
                zero = zero.next;
            } else if (temp.val == 1) {
                one.next = temp;
                one = one.next;
            } else {
                two.next = temp;
                two = two.next;
            }
            temp = temp.next;
        }

        // Connect the three lists
        zero.next = oneDummy.next != null ? oneDummy.next : twoDummy.next;
        one.next = twoDummy.next;
        two.next = null; // last node should point to null

        // Return head of sorted list
        return zeroDummy.next;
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
public class sortLL1 {
    public static void main(String[] args) {
        Node n1 = new Node(0);
        Node n2 = new Node(1);
        Node n3 = new Node(2);
        Node n4 = new Node(0);
        Node n5 = new Node(1);
        Node n6 = new Node(2);

        Node head = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n6;
        n6.next = null;

        System.out.println("Original Linked List:");
        printLL(head);

        head = sort(head);

        System.out.println("Sorted Linked List:");
        printLL(head);

    }
    public static Node sort(Node head){
        Node cur = head;
        int count = 0;

        while(cur != null){
         count++;
         cur = cur.next;
        }

        int[] arr = new int[count];
        cur = head;
        for (int i = 0; i < count; i++) {
             arr[i] = cur.data;
             cur = cur.next; 
        }
      Arrays.sort(arr);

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


   