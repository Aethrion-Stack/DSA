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

class Solution3 {
    public int diameter = 0; // Global variable to store the diameter

    public int diameterOfBinaryTree(TreeNode root) {
        calculateHeight(root);
        return diameter; // Return the calculated diameter
    }

    public int calculateHeight(TreeNode root) {
        if (root == null) {
            return 0; // Base case: height of an empty tree is 0
        }

        int leftHeight = calculateHeight(root.left);
        int rightHeight = calculateHeight(root.right);

        // Update the maximum diameter
        diameter = Math.max(diameter, leftHeight + rightHeight);

        // Return the height of the current subtree
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
