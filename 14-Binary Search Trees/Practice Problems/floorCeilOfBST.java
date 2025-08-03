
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
class Solution1 {
    public List<Integer> floorCeilOfBST(TreeNode root, int key) {
        // Initialize floor and ceil as -1 (default value if not found)
        int floor = -1;
        int ceil = -1;

        // Traverse the BST
        while (root != null) {
            // If the key matches the current node value, both floor and ceil are equal to it
            if (root.val == key) {
                floor = ceil = root.val;
                break;
            }
            // If key is smaller, move to left subtree and update ceil
            else if (key < root.val) {
                ceil = root.val;        // Potential ceil found
                root = root.left;
            }
            // If key is greater, move to right subtree and update floor
            else {
                floor = root.val;       // Potential floor found
                root = root.right;
            }
        }

        // Return both floor and ceil as a list
        return List.of(floor, ceil);
    }
}


