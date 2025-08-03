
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
class Solution10 {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> preorder = new ArrayList<>();
        TreeNode cur = root;

        while (cur != null) {
            if (cur.left == null) {
                preorder.add(cur.val); // Visit current node
                cur = cur.right;
            } else {
                TreeNode prev = cur.left;
                // Find the rightmost node in the left subtree or the thread back to current
                while (prev.right != null && prev.right != cur) {
                    prev = prev.right;
                }

                if (prev.right == null) {
                    preorder.add(cur.val); // Visit before making the thread
                    prev.right = cur;      // Create the thread to the current node
                    cur = cur.left;
                } else {
                    prev.right = null;     // Remove the thread
                    cur = cur.right;
                }
            }
        }

        return preorder;
    }
}
