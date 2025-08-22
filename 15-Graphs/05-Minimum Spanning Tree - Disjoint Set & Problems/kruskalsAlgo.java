import java.util.*;

// NOTE:The below code using Kruskal's Algorithm is not learnt properly by me

// Using Kruskals Algorithm 
class DisjointSet {
    int[] parent;
    int[] rank;

    public DisjointSet(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;  // initially self parent
            rank[i] = 0;    // initial rank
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

        if (pu == pv) return false; // already in same set

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++; // increase rank when both have same rank
        }
        return true;
    }
}

class Solution4 {
    public int spanningTree(int V, List<List<List<Integer>>> adj) {
        // Step 1: Convert adjacency list to edge list
        List<int[]> edges = new ArrayList<>();
        for (int u = 0; u < V; u++) {
            for (List<Integer> it : adj.get(u)) {
                int v = it.get(0);
                int wt = it.get(1);
                edges.add(new int[]{u, v, wt});
            }
        }

        // Step 2: Sort edges by weight
        Collections.sort(edges, (a, b) -> a[2] - b[2]);

        // Step 3: Initialize Disjoint Set
        DisjointSet ds = new DisjointSet(V);
        int mstWeight = 0;

        // Step 4: Process edges (Kruskal’s)
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], wt = edge[2];
            if (ds.union(u, v)) { // if union successful, include edge
                mstWeight += wt;
            }
        }

        return mstWeight;
    }
}

                                /* Code 2 */

// Using Prims Algorithm with Min-Heap to find the Minimum Spanning Tree (MST)
class Solution4 {
    public int spanningTree(int V, List<List<List<Integer>>> adj) {
        // Min-Heap -> stores {weight, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        boolean[] visited = new boolean[V]; // visited nodes
        int sum = 0; // total MST weight

        // Start from node 0 with weight 0
        pq.offer(new int[]{0, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int wt = curr[0];
            int node = curr[1];

            // Skip if already visited
            if (visited[node]) continue;

            // Mark as visited and add weight
            visited[node] = true;
            sum += wt;

            // Push all adjacent edges
            for (List<Integer> edge : adj.get(node)) {
                int adjNode = edge.get(0);
                int adjWeight = edge.get(1);

                if (!visited[adjNode]) {
                    pq.offer(new int[]{adjWeight, adjNode});
                }
            }
        }

        return sum;
    }
}
