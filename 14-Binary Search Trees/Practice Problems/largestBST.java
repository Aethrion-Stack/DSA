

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
    class NodeInfo {
        boolean isBST;
        int size;
        int min;
        int max;

        NodeInfo(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    int maxBSTSize = 0;

    public int largestBST(TreeNode root) {
        postorder(root);
        return maxBSTSize;
    }

    private NodeInfo postorder(TreeNode node) {
        if (node == null)
            return new NodeInfo(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);

        NodeInfo left = postorder(node.left);
        NodeInfo right = postorder(node.right);

        if (left.isBST && right.isBST && node.val > left.max && node.val < right.min) {
            int size = left.size + right.size + 1;
            maxBSTSize = Math.max(maxBSTSize, size);
            int min = Math.min(node.val, left.min);
            int max = Math.max(node.val, right.max);
            return new NodeInfo(true, size, min, max);
        } else {
            return new NodeInfo(false, 0, 0, 0);
        }
    }
}