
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
class Solution1 {
    public TreeNode searchBST(TreeNode root, int val) {
        // Keep traversing until root is null or we find the value
        while (root != null && root.val != val) {
            // If val is smaller, go to the left subtree
            // If val is larger, go to the right subtree
            root = val < root.val ? root.left : root.right;
        }
        return root; // Either the node with val or null
    }
}
