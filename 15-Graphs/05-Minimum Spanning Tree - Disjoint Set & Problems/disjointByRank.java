/**
 * Concept of Disjoint Set by Rank
 *
 * In Union-Find, when we merge two sets, the height of the tree can grow,
 * which may slow down future find operations.
 *
 * Rank is used as a heuristic to control this growth.
 * The rank of a node is an approximation of the height (depth) of 
 * the tree rooted at that node.
 *
 * Rules applied:
 *
 * 1. Union by Rank:
 *    - Always attach the smaller rank tree under the larger rank tree.
 *    - This ensures the overall height of the resulting tree 
 *      does not increase unnecessarily.
 *
 *    Example:
 *    - If rank[pu] < rank[pv] → attach pu under pv.
 *    - If rank[pu] > rank[pv] → attach pv under pu.
 *    - If rank[pu] == rank[pv] → attach one under the other,
 *      and increase the rank of the new root by 1.
 *
 * 2. Path Compression in Find:
 *    - Whenever you call find(u), directly connect u to its ultimate parent.
 *    - This flattens the structure, making future finds very fast.
 *
 * Complexity:
 * - Due to union by rank + path compression, 
 *   the operations are almost constant time:
 *   O(α(n)), where α is the inverse Ackermann function
 *   (grows extremely slowly, practically ≤ 4 for all real-world n).
 */

/**
 * ---------------- Disjoint Set by Rank ----------------
 * Algorithm For Disjoint Set Union (Union by Rank + Path Compression)
 *
 * Step 1: Initialization
 * - Create two arrays:
 *   -> parent[i]: stores the parent (or representative) of each node.
 *   -> rank[i]: stores the rank (approximate height) of the tree rooted at i.
 * - Initially, each node is its own parent (self parent).
 * - Rank of each node is initialized to 0.
 *
 * Step 2: Find with Path Compression
 * - To find the ultimate parent of a node u:
 *   -> If parent[u] == u, then u is the ultimate parent.
 *   -> Otherwise, recursively find the parent and update parent[u]
 *      (path compression), so that future queries are faster.
 *
 * Step 3: Union by Rank
 * - To merge two sets (u, v):
 *   -> Find the ultimate parents pu and pv of u and v.
 *   -> If pu == pv, they are already in the same set (do nothing).
 *   -> Otherwise, compare rank[pu] and rank[pv]:
 *      * Attach the tree with smaller rank under the tree with larger rank.
 *      * If ranks are equal, attach one under the other and increase the rank of the new root by 1.
 *
 * Step 4: Application (Connected Components in a Graph)
 * - Start with n components (every node is its own component).
 * - For every edge (u, v):
 *   -> If union(u, v) succeeds (two sets merged), decrease the component count.
 * - Final answer = number of connected components.
 */

class DisjointSet {
    int[] parent;
    int[] rank;

    public DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Find with path compression
    public int find(int u) {
        if (parent[u] != u) {
            parent[u] = find(parent[u]); // path compression
        }
        return parent[u];
    }

    // Union by rank
    public boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return false; // already connected

        // rank[x] represents the approximate height of the tree with root x.

        if (rank[pu] < rank[pv]) { // If pv’s tree is taller → attach pu’s tree under pv.
            parent[pu] = pv;
        } else if (rank[pu] > rank[pv]) { // If pu’s tree is taller → attach pv’s tree under pu.
            parent[pv] = pu;
        } else {       // If both are equal height → attach one to the other (say pv under pu) and increase the new root’s rank by 1 (since height increases).
            parent[pv] = pu;
            rank[pu]++;
        }
        return true;
    }
}

class Solution2 {
    public int countComponents(int n, int[][] edges) {
        DisjointSet ds = new DisjointSet(n);
        int components = n; // initially every node is its own component

        for (int[] edge : edges) {
            if (ds.union(edge[0], edge[1])) {
                components--; // union successful -> one less component
            }
        }
        return components;
    }
}
// Every thing is same except the Solution class
/* 
class DisjointSet {
    int[] parent;
    int[] rank;

    public DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    // Step 1: Find ultimate parent with path compression
    public int find(int u) {
        if (parent[u] != u) {
            parent[u] = find(parent[u]); // path compression
        }
        return parent[u];
    }

    // Step 2 & 3: Union by rank
    public boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return false; // already connected

        // attach smaller rank tree to larger rank tree
        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }
        return true;
    }
}

class Solution {
    // Example usage of DSU (can be used for MST, cycle detection, etc.)
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        DisjointSet dsu = new DisjointSet(n);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    dsu.union(i, j);
                }
            }
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if (dsu.find(i) == i) count++; // ultimate parents = number of components
        }
        return count;
    }
}

 */