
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

    int index = 0;  // Global index to keep track of the current position in preorder array

    public TreeNode bstFromPreorder(int[] preorder) {
        // Start building the tree with the full integer range
        return build(preorder, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public TreeNode build(int[] preorder, int lower, int upper) {

        // Base case: if we reach the end of preorder array, return null
        if (index == preorder.length) return null;

        int val = preorder[index];  // Get the current value from preorder traversal

        // If current value is outside the valid BST range, it doesn't belong to this subtree
        if (val < lower || val > upper) return null;

        // Move to the next index in preorder array
        index++;

        // Create the root node with the current value
        TreeNode root = new TreeNode(val);

        // Build the left subtree
        // All values in the left subtree must be < current val
        root.left = build(preorder, lower, val);

        // Build the right subtree
        // All values in the right subtree must be > current val
        root.right = build(preorder, val, upper);

        // Return the constructed subtree rooted at `root`
        return root;
    }
}

/*
🔁 Step-by-Step Walkthrough

Suppose preorder = [8, 5, 1, 7, 10, 12]

Step 1: Start with index = 0 and full range
- Call: build(preorder, -∞, ∞)
- val = preorder[0] = 8
- ✅ 8 is in range
- Create node 8
- index → 1
- Build left and right subtree of 8

-----------------------

Step 2: Build left subtree of 8
- Call: build(preorder, -∞, 8)
- val = preorder[1] = 5
- ✅ 5 < 8, so it's valid
- Create node 5
- index → 2
- Build left and right of 5

-----------------------

Step 3: Build left of 5
- Call: build(preorder, -∞, 5)
- val = preorder[2] = 1
- ✅ 1 < 5
- Create node 1
- index → 3
- Build left and right of 1

Step 4: Left of 1
- Call: build(preorder, -∞, 1)
- val = 7
- ❌ 7 > 1, invalid → return null

Step 5: Right of 1
- Call: build(preorder, 1, 5)
- val = 7
- ❌ 7 > 5 → return null

- Node 1 is a leaf

-----------------------

Step 6: Right of 5
- Call: build(preorder, 5, 8)
- val = 7
- ✅ 5 < 7 < 8 → valid
- Create node 7
- index → 4
- Both left and right of 7 will return null (next is 10 which is > 7 and out of bounds)

- Node 7 is a leaf

-----------------------

Step 7: Right of 8
- Call: build(preorder, 8, ∞)
- val = 10
- ✅ valid
- Create node 10
- index → 5
- Build left and right of 10

Step 8: Left of 10
- Call: build(preorder, 8, 10)
- val = 12
- ❌ 12 > 10 → return null

Step 9: Right of 10
- Call: build(preorder, 10, ∞)
- val = 12
- ✅ valid
- Create node 12
- index → 6 → done

-----------------------

📌 Final Tree Structure:

        8
       / \
      5   10
     / \    \
    1   7    12
*/