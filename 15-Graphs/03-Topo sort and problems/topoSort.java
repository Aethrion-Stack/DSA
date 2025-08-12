import java.util.List;
import java.util.Stack;

class Solution1 {
    
    /**
     * Depth-First Search (DFS) helper function for Topological Sort.
     * 
     * @param startNode - current node being visited
     * @param vis       - visited array (1 = visited, 0 = unvisited)
     * @param st        - stack to store nodes in topological order
     * @param adj       - adjacency list representing the graph
     */
    public void dfs(int startNode, int[] vis, Stack<Integer> st, List<List<Integer>> adj) {
        // Mark the current node as visited
        vis[startNode] = 1;

        // Visit all unvisited adjacent nodes
        for (Integer adjNode : adj.get(startNode)) {
            if (vis[adjNode] == 0) {
                dfs(adjNode, vis, st, adj); // Recursive DFS call
            }
        }

        // After visiting all neighbors, push current node to the stack
        // (Nodes pushed later will appear earlier in the final topological order)
        st.push(startNode);
    }

    /**
     * Topological Sort using DFS.
     * 
     * @param V   - number of vertices in the graph
     * @param adj - adjacency list representation of the graph
     * @return    - array containing nodes in topological order
     */
    public int[] topoSort(int V, List<List<Integer>> adj) {
        int[] vis = new int[V]; // Keeps track of visited nodes
        Stack<Integer> st = new Stack<>(); // Stores nodes in reverse topological order

        // Perform DFS from each unvisited node (important for disconnected graphs)
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                dfs(i, vis, st, adj);
            }
        }

        // Pop elements from the stack to get the topological order
        int[] ans = new int[V];
        int idx = 0;
        while (!st.isEmpty()) {
            ans[idx++] = st.pop();
        }

        return ans; // Return the topological ordering
    }
}
