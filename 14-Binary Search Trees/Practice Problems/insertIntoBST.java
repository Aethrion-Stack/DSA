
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
class Solution2 {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        // If the tree is empty, create a new node and return it as the root
        if (root == null) return new TreeNode(val);

        // Start from the root to find the correct position to insert
        TreeNode cur = root;

        while (true) {
            // If value is greater than current node, go right
            if (cur.val < val) {
                // If right child exists, move to it
                if (cur.right != null) {
                    cur = cur.right;
                } else {
                    // Right child is null, insert here
                    cur.right = new TreeNode(val);
                    break;
                }
            } 
            // If value is less than current node, go left
            else {
                // If left child exists, move to it
                if (cur.left != null) {
                    cur = cur.left;
                } else {
                    // Left child is null, insert here
                    cur.left = new TreeNode(val);
                    break;
                }
            }
        }
        // Return the unchanged root of the BST
        return root;
    }
}
