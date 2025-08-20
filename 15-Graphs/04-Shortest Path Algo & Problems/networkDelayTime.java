import java.util.*;

class Solution9 {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        // 🔍 How to remember the logic
        // Adjacency List → to explore neighbors quickly.
        // dist[] array → stores shortest known times.
        // PriorityQueue → always pick the node with the smallest time.
        // Relaxation → update neighbor if a shorter path is found.
        // Final Answer → longest among all shortest times (because signal must reach all nodes).

        
        // Step 1: Build adjacency list
        // Each entry adj[u] contains {v, w} meaning edge u -> v with weight w
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            int u = edge[0], v = edge[1], w = edge[2];
            adj.get(u).add(new int[] { v, w });
        }

        // Step 2: Initialize distance array
        // dist[i] = minimum time to reach node i from starting node k
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0; // distance to start node is 0

        // Step 3: Min-Heap (PriorityQueue) for Dijkstra
        // Stores {time to reach node, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] { 0, k }); // start from node k with time 0

        // Step 4: Process nodes in order of shortest current time
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int time = cur[0];
            int node = cur[1];

            // If this path is not better than already known distance, skip
            if (time > dist[node]) continue;

            // Explore all neighbors of current node
            for (int[] edge : adj.get(node)) {
                int neighbor = edge[0];
                int weight = edge[1];

                // Relaxation step: check if going via 'node' gives a shorter path
                if (time + weight < dist[neighbor]) {
                    dist[neighbor] = time + weight;
                    pq.offer(new int[] { dist[neighbor], neighbor });
                }
            }
        }

        // Step 5: Find the maximum time taken to reach any node
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1; // if any node is unreachable
            ans = Math.max(ans, dist[i]);
        }

        return ans; // This is the network delay time
    }
}
