import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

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
    // Method to perform inorder traversal and return the result list
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        TreeNode current = root;

        while (current != null || !st.isEmpty()) {
            // Reach the leftmost node of the current node
            while (current != null) {
                st.push(current);
                current = current.left;
            }
            
            // Current must be null at this point
            current = st.pop();
            result.add(current.val); // Add the node value to the result

            // Visit the right subtree
            current = current.right;
        }
        
        return result;
    }
}
