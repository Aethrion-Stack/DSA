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
    public TreeNode findMax(TreeNode root) {
        if (root == null) return null;

        while (root.right != null) {
            root = root.right;
        }
        return root;
    }
}
