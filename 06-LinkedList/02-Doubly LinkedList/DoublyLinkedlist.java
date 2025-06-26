// Definition of the Node class for Doubly Linked List
class DoublyNode {
    int data;
    DoublyNode next;
    DoublyNode prev;

    // Constructor to initialize a node
    DoublyNode(int data) {
        this.data = data;  
        this.next = null;
        this.prev = null;
    }
}

public class DoublyLinkedlist {

    public static void main(String[] args) {
        // Create the initial doubly linked list
        DoublyNode n1 = new DoublyNode(10);
        DoublyNode n2 = new DoublyNode(20);
        DoublyNode n3 = new DoublyNode(30);
        DoublyNode n4 = new DoublyNode(40);

        // Link the nodes
        DoublyNode head = n1;
        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;

        // Perform various operations
        System.out.println("Original List:");
        traverse(head);
        head = insertion(25, head, 2);
        traverse(head);
        head = deletion(head, 3);
        traverse(head);
        head = reverse(head);
        traverse(head);
        size(head);
        search(head, 40);
    }

    // Traverse and print the list
public static void traverse(DoublyNode head) {
    System.out.print("Forward: ");
    DoublyNode cur = head;

    // Traverse forward
    while (cur != null) {
        System.out.print(cur.data + " <-> ");
        cur = cur.next;
    }
    System.out.println("null");

    // Traverse backward
    System.out.print("Backward: ");
    if (head != null) {
        // Move to the last node
        DoublyNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        // Traverse backward from the last node
        while (tail != null) {
            System.out.print(tail.data + " <-> ");
            tail = tail.prev;
        }
    }
    System.out.println("null");
}


    // Insert a new node at the given position
    public static DoublyNode insertion(int data, DoublyNode head, int pos) {
        DoublyNode toAdd = new DoublyNode(data);

        if (pos == 0) { // Insert at the head
            toAdd.next = head;
            if (head != null) head.prev = toAdd;
            head = toAdd;
            return head;
        }

        DoublyNode prev = head;
        for (int i = 0; i < pos - 1 && prev.next != null; i++) {
            prev = prev.next;
        }

        toAdd.next = prev.next;//Doubt
        if (prev.next != null) prev.next.prev = toAdd;
        prev.next = toAdd;
        toAdd.prev = prev;

        return head;
    }

    // Delete a node at the given position
    public static DoublyNode deletion(DoublyNode head, int pos) {
        if (pos == 0) { // Delete the head node
            head = head.next;
            if (head != null) head.prev = null;
            return head;
        }

        DoublyNode prev = head;
        for (int i = 0; i < pos - 1 && prev.next != null; i++) {
            prev = prev.next;
        }

        if (prev.next == null) return head; // Invalid position
        DoublyNode toDelete = prev.next;

        prev.next = toDelete.next;
        if (toDelete.next != null) toDelete.next.prev = prev;

        return head;
    }

        // Reverse the doubly linked list
    public static DoublyNode reverse(DoublyNode head) {
        DoublyNode current = head;
        DoublyNode temp = null;

        // Swap next and prev for all nodes
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // Move to the next node (which is previous before swap)
        }

        // After reversal, temp will be at the node before null (i.e., new head)
        if (temp != null) {
            head = temp.prev;
        }

        return head;
    }


    // Calculate the size of the list
    public static void size(DoublyNode head) {
        int count = 0;
        DoublyNode cur = head;
        while (cur != null) {
            count++;
            cur = cur.next;
        }
        System.out.println("Size of the Linked List is: " + count);
    }

    // Search for a value in the list
    public static void search(DoublyNode head, int value) {
        DoublyNode cur = head;
        int position = 0;
        while (cur != null) {
            if (cur.data == value) {
                System.out.println("Value " + value + " found at position " + position);
                return;
            }
            cur = cur.next;
            position++;
        }
        System.out.println("Value " + value + " not found in the linked list.");
    }
}
