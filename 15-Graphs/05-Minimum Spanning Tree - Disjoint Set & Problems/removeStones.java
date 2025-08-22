import java.util.HashSet;
import java.util.Set;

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

    public int find(int u) {
        if (parent[u] != u) {
            parent[u] = find(parent[u]); // path compression
        }
        return parent[u];
    }

    public boolean unionByRank(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv)
            return false; // already in same set

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pv] < rank[pu]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }
        return true; // union done
    }
}

class Solution6 {
    public int removeStones(int[][] stones) {
        // Step 1: Find the maximum row and column indices
        // This helps us size the Disjoint Set (DSU) array correctly
        int maxRow = 0;
        int maxCol = 0;
        for (int[] stone : stones) {
            maxRow = Math.max(maxRow, stone[0]); // max row index
            maxCol = Math.max(maxCol, stone[1]); // max column index
        }

        // Step 2: Initialize DSU
        // Size = maxRow + maxCol + 2 to cover all rows and columns (with shifted column indices)
        DisjointSet ds = new DisjointSet(maxRow + maxCol + 2);

        // Step 3: Union each stone's row and column
        // Shift column by (maxRow + 1) to ensure no overlap with row indices
        // This connects stones that are in the same row or column
        for (int[] stone : stones) {
            ds.unionByRank(stone[0], stone[1] + maxRow + 1);
        }

        // Step 4: Count the number of connected components
        // Each unique parent in DSU represents one connected group of stones
        Set<Integer> components = new HashSet<>();
        for (int[] stone : stones) {
            components.add(ds.find(stone[0]));                 // parent of row node
            components.add(ds.find(stone[1] + maxRow + 1));   // parent of shifted column node
            // Using both row and column ensures we count all nodes in case some columns were initially disconnected
        }

        // Step 5: Calculate the maximum stones that can be removed
        // In each connected component, we can remove all stones except one
        int maxStonesRemoved = stones.length - components.size();

        return maxStonesRemoved;
    }
}

// Concept Summary:
// 1) DSU is used to track connected stones via row or column
// 2) Shifted columns ensure no conflict with row indices
// 3) Union links stones in the same row/column
// 4) Unique parents in DSU represent connected components
// 5) Max stones removed = total stones - number of components
