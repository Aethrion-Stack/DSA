
// The Main method is not important to run the code
import java.util.ArrayList;
import java.util.List;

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
class Solution7 {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer>result = new ArrayList<>();
        postorder(root,result);
        return result;
    }
    public void postorder(TreeNode root,List<Integer>result){
        if(root == null) return ;

        postorder(root.left,result);
        postorder(root.right,result);
        result.add(root.val);
 
    }
    // Main method to test the postorder traversal
    public static void main(String[] args) {
        // Creating a sample binary tree
        /*
                1
               / \
              2   3
             / \
            4   5
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        // Performing postorder traversal
        Solution7 solution = new Solution7();
        List<Integer> result = solution.postorderTraversal(root);

        // Displaying the output
        System.out.println("Postorder Traversal: " + result);
    }
}

