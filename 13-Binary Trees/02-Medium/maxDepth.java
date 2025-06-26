class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val){
        this.val = val;
        this.left = null;
        this.right = null;
    }
}
class Solution1 {
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        return 1 + Math.max(lh,rh); 
    }
    public static void main(String[] args) {
        /*
         Example Tree:
               1
              / \
             2   3
            / \
           4   5
        */

        // Creating the tree nodes
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        // Creating an instance of the solution
        Solution1 solution = new Solution1();

        // Calculating the maximum depth
        int maxDepth = solution.maxDepth(root);

        // Printing the result
        System.out.println("Maximum Depth of the Tree: " + maxDepth);
    }
}



















