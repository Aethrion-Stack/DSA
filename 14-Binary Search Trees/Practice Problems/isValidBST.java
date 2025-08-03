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
class Solution5 {
    // Main function to start the BST validation
    public boolean isValidBST(TreeNode root) {
        // Initialize with the full possible range of values
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    // Helper function with range validation
    public boolean isValidBST(TreeNode root, long minVal, long maxVal) {
        // An empty tree is always valid
        if (root == null) return true;

        // Current node's value must be within the allowed range
        if (root.val <= minVal || root.val >= maxVal) return false;

        // Recursively check left subtree with updated max bound
        // and right subtree with updated min bound
        return isValidBST(root.left, minVal, root.val)
            && isValidBST(root.right, root.val, maxVal);
    }
}
