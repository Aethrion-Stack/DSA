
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

// Morris Traversal Method
class Solution4 {
    public int kthSmallest(TreeNode root, int k) {
        int count = 0;             // To count the nodes visited
        TreeNode cur = root;       // Current node for traversal
        
        while (cur != null) {
            // Case 1: If left is null, visit the node
            if (cur.left == null) {
                count++;
                if (count == k) return cur.val;  // Kth smallest found
                cur = cur.right;  // Move to right
            } else {
                // Case 2: Find inorder predecessor (rightmost node in left subtree)
                TreeNode prev = cur.left;
                while (prev.right != null && prev.right != cur) {
                    prev = prev.right;
                }

                if (prev.right == null) {
                    // Create a thread to current node
                    prev.right = cur;
                    cur = cur.left;
                } else {
                    // Thread already exists, remove it and visit current
                    prev.right = null;
                    count++;
                    if (count == k) return cur.val;  // Kth smallest found
                    cur = cur.right;
                }
            }
        }

        return -1;  // This will never be hit if k is valid
    }
}
/* 
// Using Reccursive Method (TC 0ms)
class Solution4 {
     int count = 0;     // To count visited nodes
     int result = -1;   // To store kth smallest value

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return result;
    }

    public void inorder(TreeNode node, int k) {
        if (node == null) return;

        inorder(node.left, k);       // Visit left subtree

        count++;                     // Visit current node
        if (count == k) {
            result = node.val;
            return;
        }

        inorder(node.right, k);      // Visit right subtree
    }
} */