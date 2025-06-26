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
    public int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        findSum(root);
        return maxSum; // Return the maximum path sum found
    }

    public int findSum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        // Compute left and right subtree sums, ignoring negative values
        int leftSum = Math.max(0, findSum(root.left));
        int rightSum = Math.max(0, findSum(root.right));

        // Update maxSum to consider the current node as the root of a path
        maxSum = Math.max(maxSum, root.val + leftSum + rightSum);

        // Return the max path sum including the current node
        return root.val + Math.max(leftSum, rightSum);
    }
}
