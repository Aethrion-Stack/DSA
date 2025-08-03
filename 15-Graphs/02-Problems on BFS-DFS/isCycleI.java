import java.util.*;

class Solution5 {
    // Helper DFS function to detect a cycle
    public boolean dfs(int node, int parent, boolean[] vis, List<List<Integer>> adj) {
        vis[node] = true;  // Mark the current node as visited

        for (int neighbor : adj.get(node)) {
            if (!vis[neighbor]) {
                // Recur for the neighbor
                if (dfs(neighbor, node, vis, adj)) {
                    return true;  // Cycle detected
                }
            } else if (neighbor != parent) {
                // If visited and not parent → cycle exists
                return true;
            }
        }
        return false;  // No cycle found in this path
    }

    // Main function to check if there's a cycle in the graph
    public boolean isCycle(int V, List<List<Integer>> adj) {
        boolean[] vis = new boolean[V];  // Visited array

        // Handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                if (dfs(i, -1, vis, adj)) {
                    return true;  // Cycle detected
                }
            }
        }
        return false;  // No cycle found in any component
    }
}
