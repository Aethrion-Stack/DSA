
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
    public TreeNode findMin(TreeNode root) {
        if (root == null) return null;

        while (root.left != null) {
            root = root.left;
        }
        return root;
    }
}
