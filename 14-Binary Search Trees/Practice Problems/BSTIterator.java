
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

class BSTIterator {
    private Stack<TreeNode> stack;

    public BSTIterator(TreeNode root) {
        stack = new Stack<>();
        pushLeftBranch(root);
    }

    // Helper function to push all left children of a node
    private void pushLeftBranch(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    // Returns the next smallest number
    public int next() {
        TreeNode curr = stack.pop();
        if (curr.right != null) {
            pushLeftBranch(curr.right);
        }
        return curr.val;
    }

    // Returns true if there are more nodes in in-order
    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
