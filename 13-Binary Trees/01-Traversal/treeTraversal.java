import java.util.ArrayList;
import java.util.List;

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

class Solution12 {
    public List<List<Integer>> getTreeTraversal(TreeNode root) {
        List<Integer> inorder = new ArrayList<>();
        List<Integer> preorder = new ArrayList<>();
        List<Integer> postorder = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        traverse(root, inorder, preorder, postorder);

        result.add(inorder);
        result.add(preorder);
        result.add(postorder);

        return result;
    }

    public void traverse(TreeNode root, List<Integer> inorder, List<Integer> preorder, List<Integer> postorder) {
        if (root == null) {
            return;
        }

        // Preorder: Root -> Left -> Right
        preorder.add(root.val);

        // Inorder: Left -> Root -> Right
        traverse(root.left, inorder, preorder, postorder);
        inorder.add(root.val);

        traverse(root.right, inorder, preorder, postorder);

        // Postorder: Left -> Right -> Root
        postorder.add(root.val);
    }
}

