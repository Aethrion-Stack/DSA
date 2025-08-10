import java.util.*;

class Solution123 {
    public boolean dfs(int startNode, int[] vis, int[] pathVisited, List<List<Integer>> adj) {

         vis[startNode] = 1;
         pathVisited[startNode] = 1;

         for (int adjNode : adj.get(startNode)) {
            if (vis[adjNode] == 0) {
                if (dfs(adjNode, vis, pathVisited, adj)) {
                    return true;
                }
            } else if(pathVisited[adjNode] == 1) {
                return true;
            }
         }
         pathVisited[startNode] = 0;
         return false;
    }
    public boolean isCyclic(int N, List<List<Integer>> adj) {
        int[] vis = new int[N];         // Visited array (0 = unvisited, 1 = visited)
        int[] pathVisited = new int[N]; // Tracks nodes in current recursion stack

        // Handle disconnected graph: check each component
        for (int i = 0; i < N; i++) {
            if (vis[i] == 0) { // If node not visited
                if (dfs(i, vis, pathVisited, adj)) {
                    return true; // Cycle found in this component
                }
            }
        }
        return false; // No cycles in any component
    }
}
