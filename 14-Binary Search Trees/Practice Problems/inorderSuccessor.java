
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
class Solution8 {
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        // Initialize the potential successor as null
        TreeNode Successor = null;

        // Traverse the tree to find the inorder successor
        while (root != null) {
            if (p.val >= root.val) {
                // If p's value is greater than or equal to current node,
                // successor must be in the right subtree
                root = root.right;
            } else {
                // If p's value is less than current node,
                // current node can be a potential successor
                Successor = root;
                root = root.left;
            }
        }

        // Return the final successor (could be null if not found)
        return Successor;
    }
}
