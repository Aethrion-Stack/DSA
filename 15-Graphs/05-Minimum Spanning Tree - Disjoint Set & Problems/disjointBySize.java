
/**
 * Concept of Disjoint Set by Size
 *
 * In Union-Find, when merging two sets, the size of each set 
 * is used to decide which root becomes the parent.
 *
 * Size refers to the number of nodes in the tree (set) 
 * rooted at a particular node.
 *
 * Rules applied:
 *
 * 1. Union by Size:
 *    - Always attach the smaller sized tree under the larger sized tree.
 *    - This ensures that the overall height of the resulting tree 
 *      grows as little as possible.
 *
 *    Example:
 *    - If size[pu] < size[pv] → attach pu under pv and update size[pv].
 *    - If size[pu] > size[pv] → attach pv under pu and update size[pu].
 *    - Sizes are updated after every union to reflect the total 
 *      number of nodes in the new root’s set.
 *
 * 2. Path Compression in Find:
 *    - Whenever you call find(u), directly connect u to its ultimate parent.
 *    - This flattens the structure, making future finds very efficient.
 *
 * Complexity:
 * - Due to union by size + path compression,
 *   the operations take almost constant time:
 *   O(α(n)), where α is the inverse Ackermann function 
 *   (grows extremely slowly, practically ≤ 4 for all real-world n).
 */

/* ---------------- Disjoint Set by Size ----------------

Step 1: Initialization
- Create two arrays:
  -> parent[i]: stores the parent (or representative) of each node.
  -> size[i]: stores the size of the set whose representative is i.
- Initially, each node is its own parent (self parent).
- Each set has size = 1.

Step 2: Find with Path Compression
- To find the ultimate parent of a node u:
  -> If parent[u] == u, then u is the ultimate parent.
  -> Otherwise, recursively find the parent and update parent[u]
     (path compression), so that future queries are faster.

Step 3: Union by Size
- To merge two sets (u, v):
  -> Find the ultimate parents pu and pv of u and v.
  -> If pu == pv, they are already in the same set (do nothing).
  -> Otherwise, compare size[pu] and size[pv]:
     * Attach the smaller set under the larger set’s root.
     * Update the size of the new root by adding the other set’s size.

Step 4: Application (Connected Components in a Graph)
- Start with n components (every node is its own component).
- For every edge (u, v):
  -> If union(u, v) succeeds (two sets merged), decrease the component count.
- Final answer = number of connected components.

*/


// Disjoint Set Union (Union by Size + Path Compression)
class DisjointSet {
    int[] parent;
    int[] size;

    // Constructor
    public DisjointSet(int n) {
        parent = new int[n];
        size = new int[n]; // Size tracks the number of nodes in the set.
        for (int i = 0; i < n; i++) {
            parent[i] = i;   // every node is its own parent initially
            size[i] = 1;     // each component has size 1 initially
        }
    }

    // Find with path compression
    public int find(int u) {
        if (parent[u] != u) {
            parent[u] = find(parent[u]); // path compression
        }
        return parent[u];
    }

    // Union by size
    public boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return false; // already in same set

        // Attach smaller set to larger set
        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu]; // update size of pv’s set
        } else {
            parent[pv] = pu;
            size[pu] += size[pv]; // update size of pu’s set
        }
        return true;
    }
}

// Example usage: Counting connected components in an undirected graph
class Solution3 {
    public int countComponents(int n, int[][] edges) {
        DisjointSet ds = new DisjointSet(n);
        int components = n; // initially each node is its own component

        for (int[] edge : edges) {
            if (ds.union(edge[0], edge[1])) {
                components--; // successful union -> reduce component count
            }
        }
        return components;
    }
}


