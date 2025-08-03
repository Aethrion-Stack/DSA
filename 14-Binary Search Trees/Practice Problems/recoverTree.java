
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

class Solution12 {
    TreeNode first = null;
    TreeNode second = null;
    TreeNode prev = new TreeNode(Integer.MIN_VALUE);  // dummy starting node

    public void recoverTree(TreeNode root) {
        // Step 1: Perform in-order traversal to find the two wrong nodes
        inorder(root);

        // Step 2: Swap their values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    private void inorder(TreeNode root) {
        if (root == null) return;

        inorder(root.left);

        // Detect a violation in BST order
        if (prev.val > root.val) {
            // First time we see a problem
            if (first == null) first = prev;
            // Second time or consecutive wrong nodes
            second = root;
        }

        prev = root; // update prev for next comparison

        inorder(root.right);
    }
}
