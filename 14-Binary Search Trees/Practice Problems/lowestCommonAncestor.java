// ✅ Approach (Iterative or Recursive)

// Let’s denote:
// root: the current root node you're checking
// p and q: the two given nodes

// 🧠 Idea:
// If both p.val and q.val are less than root.val,
// then the LCA must be in the left subtree of root.

// If both p.val and q.val are greater than root.val,
// then the LCA must be in the right subtree of root.

// If one of p or q is equal to root, or
// p.val <= root.val <= q.val (or vice versa),
// then root is the Lowest Common Ancestor.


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
// Reccursive Approach
class Solution6 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (p.val < root.val && q.val < root.val) {
            // Both nodes are in the left subtree
            return lowestCommonAncestor(root.left, p, q);
        } else if (p.val > root.val && q.val > root.val) {
            // Both nodes are in the right subtree
            return lowestCommonAncestor(root.right, p, q);
        } else {
            // If p.val < curr.val < q.val (or vice versa)
            // Either root is split between p and q or matches one of them
            return root;
        }
    }
}
/* 
// Iterative Approach
class Solution6 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            } else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }
}
 */
