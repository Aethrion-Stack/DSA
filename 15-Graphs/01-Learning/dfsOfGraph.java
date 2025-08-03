import java.util.ArrayList;

class Solution3 {

    // Recursive DFS function to explore the graph from a given node
         /*
         * This is the core recursive DFS function.
         * Parameters:
         * - node : The current node being visited
         * - vis[] : Boolean array to track visited nodes
         * - adj : Adjacency list of the graph
         * - ls : List storing the DFS traversal order
         */
    public static void dfs(int node, boolean[] vis,
                           ArrayList<ArrayList<Integer>> adj,
                           ArrayList<Integer> ls) {
        // Mark the current node as visited
        vis[node] = true;

        // Add the current node to the DFS traversal list
        ls.add(node);

        // Loop through all the neighbors of the current node
        for (Integer it : adj.get(node)) {
            // If the neighbor hasn't been visited yet, perform DFS on it
            if (!vis[it]) {
                dfs(it, vis, adj, ls);
            }
        }
    }

    // Function to return a list containing the DFS traversal of the graph
    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
        // Boolean array to keep track of visited nodes
        // Size is V + 1 to safely handle 1-based indexing (though 0-based is used here)
        boolean[] vis = new boolean[V + 1];

        // List to store the DFS traversal result
        ArrayList<Integer> ls = new ArrayList<>();

        // Start DFS traversal from node 0 (as per problem requirement)
        dfs(0, vis, adj, ls);

        // Return the list containing the DFS traversal
        return ls;
    }
}
