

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
    public List<Integer> succPredBST(TreeNode root, int key) {
        TreeNode successor = null;
        TreeNode predecessor = null;
        TreeNode curr = root;

        // Traverse the tree to find successor and predecessor
        while (curr != null) {
            if (key < curr.val) {
                // Current node can be a successor
                successor = curr;
                curr = curr.left;
            } else if (key > curr.val) {
                // Current node can be a predecessor
                predecessor = curr;
                curr = curr.right;
            } else {
                // Key is equal to current node

                // For successor: find smallest node in right subtree
                if (curr.right != null) {
                    TreeNode temp = curr.right;
                    while (temp.left != null) {
                        temp = temp.left;
                    }
                    successor = temp;
                }

                // For predecessor: find largest node in left subtree
                if (curr.left != null) {
                    TreeNode temp = curr.left;
                    while (temp.right != null) {
                        temp = temp.right;
                    }
                    predecessor = temp;
                }

                break; // No need to traverse further
            }
        }

        // Prepare result list with -1 if not found
        List<Integer> result = new ArrayList<>();
        result.add(predecessor != null ? predecessor.val : -1);
        result.add(successor != null ? successor.val : -1);

        return result;
    }
}
