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