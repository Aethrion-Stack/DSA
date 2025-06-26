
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

class Solution7 {
    public static  List<Integer> traverseBoundary(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) {
            return result;
        }

        // Add root only if it's not a leaf node (to avoid duplication)
        if (!isLeaf(root)) {
            result.add(root.val);
        }

        addLeftBoundary(root, result);
        addLeaf(root, result);
        addRightBoundary(root, result);

        return result; // Missing return statement fixed
    }

    public static boolean isLeaf(TreeNode root) {
        return (root.left == null && root.right == null);
    }

    public static void addLeftBoundary(TreeNode root, List<Integer> result) {
        TreeNode cur = root.left;
        while (cur != null) {
            if (!isLeaf(cur)) {
                result.add(cur.val);
            }
            cur = (cur.left != null) ? cur.left : cur.right;
        }
    }

    public static void addRightBoundary(TreeNode root, List<Integer> result) {
        TreeNode cur = root.right;
        List<Integer> temp = new ArrayList<>();
        while (cur != null) {
            if (!isLeaf(cur)) {
                temp.add(cur.val);
            }
            cur = (cur.right != null) ? cur.right : cur.left;
        }
        // Add elements in reverse order
        for (int i = temp.size() - 1; i >= 0; i--) {
            result.add(temp.get(i));
        }
    }

    public static void addLeaf(TreeNode root, List<Integer> result) {
        if (isLeaf(root)) {
            result.add(root.val);
            return;
        }
        if (root.left != null) {
            addLeaf(root.left, result);
        }
        if (root.right != null) {
            addLeaf(root.right, result);
        }
    }
     // main() Function for code
    public static void main(String[] args) {
        // Creating a sample binary tree
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root.left.right.left = new TreeNode(8);
        root.left.right.right = new TreeNode(9);
        root.right.left.left = new TreeNode(10);
        root.right.left.right = new TreeNode(11);

        /*
          1
        /   \
       2     3
      / \   / \
     4   5 6   7
        / \  / \
       8   9 10 11
         */

        // Calling the function
        List<Integer> boundaryTraversal = Solution7.traverseBoundary(root);

        // Printing the result
        System.out.println("Boundary Traversal: " + boundaryTraversal);  //Boundary Traversal: [1, 2, 4, 8, 9, 10, 11, 7, 3]

    }
}
















// import java.util.ArrayList;
// import java.util.List;



//  class TreeNode {
//     int val;
//     TreeNode left;
//     TreeNode right;

//     TreeNode(int val) {
//         this.val = val;
//         this.left = null;
//         this.right = null;
//     }
// }

//  class Solution7 {
//     public static List<Integer> traverseBoundary(TreeNode root){
//        List<Integer>result = new ArrayList<>();

//        if (root == null) {
//         return result;
//        }
//        addLeftBoundary(root,result);
//        addLeaf(root,result);
//        addRightBoundary(root,result);

//        return result;

//     }
//     public boolean isLeaf(TreeNode root){
//         return (root.left == null && root.right == null);
//     }

//     public void addLeftBoundary(TreeNode root,List<Integer>result){
//        TreeNode cur = root.left;
//        while (cur != null) {
//         if (!isLeaf(cur)) {
//             result.add(cur.val);
//         }
//         if (cur.left != null) {
//             cur = cur.left;
//         }else{
//             cur = cur.right;

//         }
//        }

//     }
//     public void addRightBoundary(TreeNode root,List<Integer>result){
//        TreeNode cur = root.right;
//        List<Integer>temp = new ArrayList<>();
//        while (cur != null) {
//         if (!isLeaf(cur)) {
//             temp.add(cur.val);
//         }
//         if (cur.right != null) {
//             cur = cur.right;
//         }else{
//             cur = cur.left;

//         }
//        }
//        for (int i = temp.size()-1; i >= 0; i--) {
//         result.add(temp.get(i));
//        }

//     }
//     public void addLeaf(TreeNode root,List<Integer>result){
//        if(isLeaf(root)) {
//         result.add(root.val);
//        }
//        if (root.left != null) {
//         addLeaf(root.left,result);
//        }
//        if (root.right != null) {
//         addLeaf(root.right,result);
//        }
//     }
// }