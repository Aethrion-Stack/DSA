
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
    // Method to check if the binary tree is balanced
    public boolean isBalanced(TreeNode root) {
        // If the tree is empty, it is considered balanced
        if (root == null) {
            return true;
        }

        // Calculate the height of left and right subtrees
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        // Check if the absolute height difference is <= 1
        // and recursively check for the left and right subtrees
        return (Math.abs(leftHeight - rightHeight) <= 1) 
                && isBalanced(root.left) 
                && isBalanced(root.right);
    }

    // Helper method to calculate the height of the tree
    public int getHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }

        // Recursively calculate the height of left and right subtrees
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        // Return the maximum of the two heights plus 1
        return Math.max(leftHeight, rightHeight) + 1;
    }
    public static void main(String[] args) {
        // Creating a sample binary tree
        /*
                1
               / \
              2   3
             / \
            4   5
               /
              6
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(6);

        // Creating an instance of the Solution class
        Solution2 solution = new Solution2();

        // Checking if the tree is balanced
        boolean isBalanced = solution.isBalanced(root);
        System.out.println("Is the binary tree balanced? " + isBalanced);
    }
}
