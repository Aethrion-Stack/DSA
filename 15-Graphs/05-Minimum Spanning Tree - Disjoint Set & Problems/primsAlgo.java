import java.util.*;

class Solution1 {
    public int spanningTree(int V, List<List<List<Integer>>> adj) {
        int sum = 0; // To store total MST weight
        int[] vis = new int[V]; // Visited array to mark included nodes in MST
        
        // Min-Heap to always pick the edge with the minimum weight
        // Each element = {edgeWeight, currentNode, parentNode}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        // Start with node 0, weight = 0, parent = -1 (no parent for first node)
        pq.offer(new int[]{0, 0, -1});

        // List to store final MST edges
        List<int[]> mstEdges = new ArrayList<>();

        // Run loop until all nodes are included
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int wt = cur[0];      // Current edge weight
            int node = cur[1];    // Current node
            int parent = cur[2];  // Parent node from which we reached here

            // Skip if this node is already taken in MST
            if (vis[node] == 1) continue;

            // Take this node into MST
            vis[node] = 1;
            sum += wt; // Add edge weight to MST total cost

            // Store edge (except for the first node which has no parent)
            if (parent != -1) {
                mstEdges.add(new int[]{parent, node, wt});
            }

            // Traverse all neighbors of current node
            for (List<Integer> neighbor : adj.get(node)) {
                int newNode = neighbor.get(0); // Neighbor node
                int edgeWt = neighbor.get(1);  // Weight of edge

                // Only push unvisited nodes into priority queue
                if (vis[newNode] == 0) {
                    pq.offer(new int[]{edgeWt, newNode, node});
                }
            }
        }

        // ✅ Print MST edges for verification (Optional)
        for (int[] edge : mstEdges) {
            System.out.println(edge[0] + " - " + edge[1] + " (" + edge[2] + ")");
        }

        return sum; // Return final MST weight
    }
}
