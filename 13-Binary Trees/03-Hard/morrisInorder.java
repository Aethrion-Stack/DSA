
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
class Solution11 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorder = new ArrayList<>();
        TreeNode cur = root;

        // Traverse the binary tree using Morris Traversal (O(n) time & O(1) space)
        while (cur != null) {
            // Case 1: If left child is null, visit this node and go to right
            if (cur.left == null) {
                inorder.add(cur.val);   // Visit current node
                cur = cur.right;        // Move to right subtree
            } else {
                // Case 2: Find the rightmost node in the left subtree (inorder predecessor)
                // If Left child is not null
                TreeNode prev = cur.left;
                while (prev.right != null && prev.right != cur) {
                    prev = prev.right;  // Keep moving to the rightmost node
                }

                // If thread to current node does not exist
                if (prev.right == null) {
                    prev.right = cur;   // Create a temporary thread to current node
                    cur = cur.left;     // Move to left child
                } 
                // Thread already exists, meaning left subtree has been processed
                else {
                    prev.right = null;      // Remove the thread
                    inorder.add(cur.val);   // Visit current node
                    cur = cur.right;        // Move to right child
                }
            }
        }

        return inorder;
    }
}

