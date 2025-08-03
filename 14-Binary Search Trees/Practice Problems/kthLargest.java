
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}
// Morris Reverse Inorder Traversal Method for kth largest
class Solution5 {
    public int kthLargest(TreeNode root, int k) {
        int count = 0;             // To count the nodes visited
        TreeNode cur = root;       // Current node for traversal

        while (cur != null) {
            // Case 1: If right is null, visit the node
            if (cur.right == null) {
                count++;
                if (count == k) return cur.val;  // kth largest found
                cur = cur.left;  // Move to left
            } else {
                // Case 2: Find reverse inorder predecessor (leftmost node in right subtree)
                TreeNode next = cur.right;
                while (next.left != null && next.left != cur) {
                    next = next.left;
                }

                if (next.left == null) {
                    // Create a thread to current node
                    next.left = cur;
                    cur = cur.right;
                } else {
                    // Thread already exists, remove it and visit current
                    next.left = null;
                    count++;
                    if (count == k) return cur.val;  // kth largest found
                    cur = cur.left;
                }
            }
        }

        return -1;  // Should not happen if k is valid
    }
}

/* 
// Using Recursive Method to Find Kth Largest
class Solution4 {
    int count = 0;     // To count visited nodes
    int result = -1;   // To store kth largest value

    public int kthLargest(TreeNode root, int k) {
        reverseInorder(root, k);
        return result;
    }

    public void reverseInorder(TreeNode node, int k) {
        if (node == null) return;

        reverseInorder(node.right, k);   // Visit right subtree first

        count++;                         // Visit current node
        if (count == k) {
            result = node.val;
            return;
        }

        reverseInorder(node.left, k);    // Visit left subtree
    }
}
*/



