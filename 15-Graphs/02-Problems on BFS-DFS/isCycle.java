import java.util.*;

class Solution4 {

    // BFS helper to detect cycle from a given start node
    public boolean bfsDetectCycle(int start, boolean[] vis, int V, List<List<Integer>> adj) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{start, -1}); // {current node, parent}
        vis[start] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int node = current[0];
            int parent = current[1];

            for (Integer neighbor : adj.get(node)) {
                if (!vis[neighbor]) {
                    vis[neighbor] = true;
                    queue.offer(new int[]{neighbor, node});
                } else if (neighbor != parent) {
                    // Found a back-edge → cycle exists
                    return true;
                }
            }
        }

        return false; // No cycle found from this component
    }

    // Main function to check for cycle in the entire graph
    public boolean isCycle(int V, List<List<Integer>> adj) {
        boolean[] vis = new boolean[V];

        // Check each unvisited component (disconnected graph handling)
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (bfsDetectCycle(i, vis, V, adj)) {
                    return true; // Cycle found
                }
            }
        }

        return false; // No cycle in any component
    }
}
