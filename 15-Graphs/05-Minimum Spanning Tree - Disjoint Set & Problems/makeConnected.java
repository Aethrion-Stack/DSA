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
        int components = n;
        int extraEdges = 0;

        for (int[] edge : connections) {
            int a = edge[0];
            int b = edge[1];

            if (ds.unionByRank(a, b)) { 
                components--; // merged successfully --> So 1 component gets reduced
            } else {
                extraEdges++; // redundant edge
            }
        }

        int needed = components - 1;
        if (extraEdges >= needed) {
            return needed;
        }
        return -1;
    }
}
