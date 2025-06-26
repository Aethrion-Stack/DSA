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

class Solution13 {
    // Method to perform postorder traversal using two stacks
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        // Two stacks to manage the nodes
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();

        // Push the root to the first stack
        stack1.push(root);

        // Process until the first stack is empty
        while (!stack1.isEmpty()) {
            // Pop from stack1 and push to stack2
            TreeNode node = stack1.pop();
            stack2.push(node);

            // Push left and right children of the popped node to stack1
            if (node.left != null) {
                stack1.push(node.left);
            }
            if (node.right != null) {
                stack1.push(node.right);
            }
        }

        // Stack2 will have the nodes in postorder
        while (!stack2.isEmpty()) {
            result.add(stack2.pop().val);
        }

        return result;
    }
}
