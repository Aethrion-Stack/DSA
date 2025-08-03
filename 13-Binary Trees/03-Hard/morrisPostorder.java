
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
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> postorder = new LinkedList<>();
        TreeNode cur = root;

        while (cur != null) {
            if (cur.right == null) {
                postorder.addFirst(cur.val); // Reverse order: add to front
                cur = cur.left;
            } else {
                TreeNode succ = cur.right;
                while (succ.left != null && succ.left != cur) {
                    succ = succ.left;
                }

                if (succ.left == null) {
                    postorder.addFirst(cur.val); // Add before threading
                    succ.left = cur;             // Create thread
                    cur = cur.right;
                } else {
                    succ.left = null;            // Remove thread
                    cur = cur.left;
                }
            }
        }

        return postorder;
    }
}
