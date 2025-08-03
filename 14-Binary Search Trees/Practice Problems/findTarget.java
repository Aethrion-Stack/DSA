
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

// Using Inorder Traversal + Two Pointer
class Solution11 {
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> inorderList = new ArrayList<>();
        
        // Step 1: Do inorder traversal to get sorted elements of BST
        inorderTraversal(root, inorderList);

        // Step 2: Use two pointers to check if any two numbers sum to k
        int left = 0, right = inorderList.size() - 1;

        while (left < right) {
            int sum = inorderList.get(left) + inorderList.get(right);
            if (sum == k) {
                return true;
            } else if (sum < k) {
                left++; // need a bigger sum
            } else {
                right--; // need a smaller sum
            }
        }

        return false; // no such pair found
    }

    // Helper function for inorder traversal
    public void inorderTraversal(TreeNode node, List<Integer> list) {
        if (node == null) return;
        inorderTraversal(node.left, list);
        list.add(node.val);
        inorderTraversal(node.right, list);
    }
}

/* 
  // Using BFSIterator
  class Solution {
    public boolean findTarget(TreeNode root, int k) {
        if (root == null) return false;

        BSTIterator left = new BSTIterator(root, true);   // inorder
        BSTIterator right = new BSTIterator(root, false); // reverse inorder

        int i = left.next();
        int j = right.next();

        while (i < j) {
            if (i + j == k) return true;
            else if (i + j < k) i = left.next();
            else j = right.next();
        }

        return false;
    }

    // Iterator class to go in either inorder or reverse inorder
    class BSTIterator {
        Stack<TreeNode> stack = new Stack<>();
        boolean forward;

        public BSTIterator(TreeNode root, boolean forward) {
            this.forward = forward;
            pushAll(root);
        }

        public int next() {
            TreeNode node = stack.pop();
            if (forward) pushAll(node.right);
            else pushAll(node.left);
            return node.val;
        }

        public void pushAll(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = forward ? node.left : node.right;
            }
        }
    }
}

 */