
class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
    }
}
// 1ms TC (written by me)
 class Solution43 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode curA = headA;
        ListNode curB = headB;

        while (curA != curB) {
            curA = (curA == null) ? headB : curA.next;
            curB = (curB == null) ? headA : curB.next;
        }

        return curA;  // This will be either the intersection node or null
    }
}

/* 
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class intersectionPt {
    public static void main(String[] args) {
        // Creating nodes
        Node n1 = new Node(1);
        Node n2 = new Node(3);
        Node n3 = new Node(1);
        Node n4 = new Node(2);
        Node n5 = new Node(3);
        Node n6 = new Node(4);

        // Linking nodes based on the diagram
        Node headA = n1;
        n1.next = n2; // 1 -> 3
        n2.next = n3; // 3 -> 1
        n3.next = n4; // 1 -> 2
        n4.next = n6; // 2 -> 4
        Node headB = n5;
        n5.next = n4; // 3 -> 2

        // Find the intersection point
        Node intersection = intersectionPt(headA, headB);

        if (intersection != null) {
            System.out.println("Intersection point data: " + intersection.data);
        } else {
            System.out.println("No intersection point.");
        }
    }

    public static Node intersectionPt(Node headA, Node headB) {
        Node temp1 = headA;
        Node temp2 = headB;
        int t1 = 0;
        int t2 = 0;

        if (headA == null || headB == null) {
            return null;
        }

        // Calculate the lengths of both lists
        while (temp1 != null) {
            t1++;
            temp1 = temp1.next;
        }

        while (temp2 != null) {
            t2++;
            temp2 = temp2.next;
        }

        // Calculate the difference in lengths
        int d = Math.abs(t1 - t2);

        // Reset pointers to the start of the lists
        temp1 = headA;
        temp2 = headB;

        // Move the pointer of the longer list by 'd' steps
        if (t1 > t2) {
            for (int i = 0; i < d; i++) {
                temp1 = temp1.next;
            }
        } else {
            for (int i = 0; i < d; i++) {
                temp2 = temp2.next;
            }
        }

        // Traverse both lists to find the intersection point
        while (temp1 != null && temp2 != null) {
            if (temp1 == temp2) { // Check if nodes are the same (intersection point)
                return temp1;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return null; // No intersection point
    }
}

*/