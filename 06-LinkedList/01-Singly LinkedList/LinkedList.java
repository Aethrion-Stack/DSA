
// This code is Implemented by me 
// This code is for basic operations on linked list like insertion and deletion
class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class LinkedList {

    public static void main(String[] args) {
        Node n1 = new Node(10); // Creating the Nodes of LinkedList
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);

        // Linking the nodes 
        Node head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        // Basic Operations 
        traverse(head);//print the list
        insertion(25,  head, 2);//insert the node
        traverse(head);//print the list after inserting the node
        deletion(head,3);//delete the node
        traverse(head);//print the list
        size( head);//print the size of list
        search(head,40 );//print the position of element in list
        

    }
        // Traverse Operation
    public static void traverse(Node head) {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + "->");
            cur = cur.next;
        }
        System.out.println("null");
    }

    // Insertion Operation
    public static void insertion(int data, Node head, int pos) {
        Node toAdd = new Node(data);
        if (pos == 0) {
            toAdd.next = head;
            head = toAdd;
            return;
        }
        Node prev = head;
        for(int i=0;i< pos-1;i++){
            prev = prev.next;
        }
        toAdd.next = prev.next;
        prev.next = toAdd;
    }

    // Deletion Operation
    public static void deletion(Node head,int pos){
        if(pos ==0){
            head = head.next;
            return;
        }
        Node prev = head;
        for(int i = 0;i<pos-1;i++){
            prev = prev.next;
        }
        prev.next = prev.next.next;
    }
    public static void size(Node head){
        int count = 0;
        Node cur = head;
        while(cur != null){
            count++;
            cur=cur.next;
        }
        System.out.println("Size of the Linked List is : " + count );
    }
    // Search Operation
    public static void search(Node head, int value) {
        Node cur = head;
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
    // public static boolean search(Node head, int value) {
    //     Node cur = head;
    //     while (cur != null) {
    //         if (cur.data == value) {
    //             return true; // Value found
                
    //         }
    //         cur = cur.next; // Move to the next node
    //     }
    //     return false; // Value not found
    // }



