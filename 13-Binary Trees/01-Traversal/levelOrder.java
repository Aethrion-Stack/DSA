import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    // Constructor to initialize a tree node with a value
    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

class Solution8 {
    // Function to perform level-order traversal (breadth-first) of a binary tree
    public List<List<Integer>> levelOrder(TreeNode root) {
        // Result list to store values level by level
        List<List<Integer>> result = new ArrayList<>();
        
        // If the tree is empty, return an empty list
        if (root == null) {
            return result;
        }
        
        // Queue to keep track of nodes to visit, starting with the root
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        
        // Loop until all levels are processed
        while (!queue.isEmpty()) {
            // Number of nodes at the current level
            int levelSize = queue.size();
            
            // List to store values of nodes at the current level
            List<Integer> currentLevel = new ArrayList<>();
            
            // Process all nodes at this level
            for (int i = 0; i < levelSize; i++) {
                // Dequeue the current node
                TreeNode currentNode = queue.poll();
                
                // Add the current node's value to the current level list
                currentLevel.add(currentNode.val);
                
                // Enqueue left child if it exists
                if (currentNode.left != null) {
                    queue.add(currentNode.left);
                }
                
                // Enqueue right child if it exists
                if (currentNode.right != null) {
                    queue.add(currentNode.right);
                }
            }
            
            // Add the completed level to the result list
            result.add(currentLevel);
        }
        
        // Return the final list of levels
        return result;
    }
}
