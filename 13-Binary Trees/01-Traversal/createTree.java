import java.util.*;

class Solution2 {
    // Make Node class static to avoid needing an instance of Solution2
    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static void createTree(Node root, ArrayList<Integer> v) {
        if (v == null || v.size() == 0) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int i = 1;
        while (!queue.isEmpty() && i < v.size()) {
            Node current = queue.poll();

            // Create left child if within bounds
            if (i < v.size()) {
                current.left = new Node(v.get(i++));
                queue.add(current.left);
            }

            // Create right child if within bounds
            if (i < v.size()) {
                current.right = new Node(v.get(i++));
                queue.add(current.right);
            }
        }
    }

    // Utility function to print the tree (Level Order)
    public static void printLevelOrder(Node root) {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node temp = queue.poll();
            System.out.print(temp.data + " ");

            if (temp.left != null) queue.add(temp.left);
            if (temp.right != null) queue.add(temp.right);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ArrayList<Integer> v = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7));
        Node root = new Node(v.get(0)); // Correctly create the root node
        createTree(root, v);
        printLevelOrder(root); // Expected Output: 1 2 3 4 5 6 7
    }
}
