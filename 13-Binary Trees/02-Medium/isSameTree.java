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

class Solution4 {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Base Case 1: If both trees are empty, they are identical
        if (p == null && q == null) {
            return true;
        }
        // Base Case 2: If one of them is empty, they are not identical
        if (p == null || q == null) {
            return false;
        }
        // Check if the current nodes have the same value and 
        // recursively check the left and right subtrees
        return (p.val == q.val) && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
