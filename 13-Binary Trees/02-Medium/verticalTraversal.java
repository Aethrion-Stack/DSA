// This is the Hard Problem of Leet Code

// The concept of vertical traversal of Binary tree is required in top view ,bottom view, left view and right view of Binary Tree problems
import java.util.*;

// TreeNode class for the binary tree
class TreeNode {

    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

// Custom Pair class since Java standard library doesn't have one
class Pair<K, V> {

    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

class Solution8 {

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        // TreeMap to store columns (ordered by column index)
        TreeMap<Integer, TreeMap<Integer, TreeSet<Integer>>> nodes = new TreeMap<>();
        Queue<Pair<TreeNode, Pair<Integer, Integer>>> todo = new LinkedList<>();

        todo.add(new Pair<>(root, new Pair<>(0, 0)));

        while (!todo.isEmpty()) {
            Pair<TreeNode, Pair<Integer, Integer>> p = todo.poll();
            TreeNode temp = p.getKey();
            int x = p.getValue().getKey();    // column
            int y = p.getValue().getValue();  // row

            // If column doesn't exist, create a new TreeMap for rows
            if (!nodes.containsKey(x)) {
                nodes.put(x, new TreeMap<>());
            }

            // If row doesn't exist in the column, create a new TreeSet
            if (!nodes.get(x).containsKey(y)) {
                nodes.get(x).put(y, new TreeSet<>());
            }

            // Add the value to the TreeSet
            nodes.get(x).get(y).add(temp.val);

            if (temp.left != null) {
                todo.add(new Pair<>(temp.left, new Pair<>(x - 1, y + 1)));
            }

            if (temp.right != null) {
                todo.add(new Pair<>(temp.right, new Pair<>(x + 1, y + 1)));
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        // For each column in the TreeMap
        for (TreeMap<Integer, TreeSet<Integer>> column : nodes.values()) {
            List<Integer> colList = new ArrayList<>();

            // For each row in the column
            for (TreeSet<Integer> nodeSet : column.values()) {
                colList.addAll(nodeSet);
            }

            ans.add(colList);
        }

        return ans;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(2);
        root.left.right.right = new TreeNode(2);

        Solution8 solution = new Solution8();
        List<List<Integer>> result = solution.verticalTraversal(root);
        System.out.println(result);
    }
}
/*
 * import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

class Tuple {
    TreeNode node;
    int row;
    int col;

    public Tuple(TreeNode _node, int _row, int _col) {
        node = _node;
        row = _row;
        col = _col;
    }
}

class Solution8 {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        // TreeMap to store columns (ordered by column index)
        TreeMap<Integer, TreeMap<Integer, TreeSet<Integer>>> nodes = new TreeMap<>();
        Queue<Tuple> todo = new LinkedList<>();

        todo.add(new Tuple(root, 0, 0));

        while (!todo.isEmpty()) {
            Tuple t = todo.poll();
            TreeNode temp = t.node;
            int x = t.col;    // column
            int y = t.row;    // row

            // If column doesn't exist, create a new TreeMap for rows
            nodes.putIfAbsent(x, new TreeMap<>());

            // If row doesn't exist in the column, create a new TreeSet
            nodes.get(x).putIfAbsent(y, new TreeSet<>());

            // Add the value to the TreeSet
            nodes.get(x).get(y).add(temp.val);

            if (temp.left != null) {
                todo.add(new Tuple(temp.left, y + 1, x - 1));
            }
            if (temp.right != null) {
                todo.add(new Tuple(temp.right, y + 1, x + 1));
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        // For each column in the TreeMap
        for (TreeMap<Integer, TreeSet<Integer>> column : nodes.values()) {
            List<Integer> colList = new ArrayList<>();

            // For each row in the column
            for (TreeSet<Integer> nodeSet : column.values()) {
                colList.addAll(nodeSet);
            }

            ans.add(colList);
        }

        return ans;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(2);
        root.left.right.right = new TreeNode(2);

        Solution8 solution = new Solution8();
        List<List<Integer>> result = solution.verticalTraversal(root);
        System.out.println(result);
    }
}

 */