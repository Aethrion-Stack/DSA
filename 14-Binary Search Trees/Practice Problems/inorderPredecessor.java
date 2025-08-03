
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

class Solution9 {
    public TreeNode inorderPredecessor(TreeNode root, TreeNode p) {
        // Initialize the potential predecessor as null
        TreeNode Predecessor = null;

        // Traverse the tree
        while (root != null) {
            if (p.val <= root.val) {
                // If p's value is less than or equal to current node,
                // predecessor must be in the left subtree
                root = root.left;
            } else {
                // If p's value is greater than current node,
                // current node is a possible predecessor
                Predecessor = root;
                root = root.right;
            }
        }

        // Return the final predecessor node (could be null if not found)
        return Predecessor;
    }
}
