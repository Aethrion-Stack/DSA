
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
    // Main method to delete a node with the given key from a Binary Search Tree (BST)
    public TreeNode deleteNode(TreeNode root, int key) {
        // Base case: if tree is empty
        if (root == null) {
            return null;
        }

        // If the node to delete is the root itself
        if (root.val == key) {
            return helper(root);
        }

        TreeNode dummy = root; // Preserve original root to return later
        while (root != null) {
            if (root.val > key) {
                // Look in the left subtree
                if (root.left != null && root.left.val == key) {
                    // If left child is the node to delete, call helper on it
                    root.left = helper(root.left);
                    break;
                } else {
                    // Move left to continue searching
                    root = root.left;
                }
            } else {
                // Look in the right subtree
                if (root.right != null && root.right.val == key) {
                    // If right child is the node to delete, call helper on it
                    root.right = helper(root.right);
                    break;
                } else {
                    // Move right to continue searching
                    root = root.right;
                }
            }
        }
        // Return the original root of the tree
        return dummy;
    }

    // Helper method to delete the node and rearrange the tree
    public TreeNode helper(TreeNode root) {
        // If left child is null, return right child (promote right subtree)
        if (root.left == null) {
            return root.right;
        }
        // If right child is null, return left child (promote left subtree)
        else if (root.right == null) {
            return root.left;
        }
        else {
            // Node has two children:
            // 1. Save the right subtree
            TreeNode rightChild = root.right;
            // 2. Find the rightmost node in the left subtree
            TreeNode lastRight = findLastRight(root.left);
            // 3. Attach original right subtree to the rightmost node of left subtree
            lastRight.right = rightChild;
            // 4. Return left child as new root
            return root.left;
        }
    }

    // Find the rightmost node in a given subtree
    public TreeNode findLastRight(TreeNode root) {
        if (root.right == null) {
            return root;
        }
        return findLastRight(root.right);
    }
}
