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

class Solution9 {
    // Method to perform preorder traversal and return the result list
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Stack<TreeNode> st = new Stack<>();
        st.push(root);

        while (!st.isEmpty()) {
            TreeNode ele = st.pop();
            result.add(ele.val);

            // Push right child first so that left child is processed first
            if (ele.right != null) {
                st.push(ele.right);
            }
            if (ele.left != null) {
                st.push(ele.left);
            }
        }
        
        return result;
    }
}
