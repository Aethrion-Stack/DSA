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

        if (pu == pv) return false; // already in same set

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

class Solution5 {
    public int makeConnected(int n, int[][] connections) {
        DisjointSet ds = new DisjointSet(n);

        int components = n;   // Initially, we assume every node is its own component
        int extraEdges = 0;   // To count redundant edges

        // Process each connection (edge)
        for (int[] edge : connections) {
            int a = edge[0];
            int b = edge[1];

            // If union is successful, two components merged → decrease count
            if (ds.unionByRank(a, b)) { 
                components--;
            } else {
                // If not merged, edge was redundant (already connected)
                extraEdges++;
            }
        }

        // To connect all components, we need (components - 1) edges
        int needed = components - 1;

        // If we have enough extra (redundant) edges, we can reuse them to connect components
        if (extraEdges >= needed) {
            return needed; // Minimum number of operations
        }
        return -1; // Not enough cables to connect all computers
    }
}
