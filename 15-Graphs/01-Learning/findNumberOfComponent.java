import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution1 {

    /*
     * Function to perform BFS traversal starting from a given node 'start'.
     * This will visit all nodes connected to 'start' and mark them as visited.
     *
     * Parameters:
     * V    - Total number of vertices in the graph
     * adj  - Adjacency list representing the graph
     * vis  - Boolean array to keep track of visited nodes
     * start - Starting node for BFS traversal
     */
    public void bfsOfGraph(int V, List<List<Integer>> adj, boolean[] vis, int start) {
        // Create a queue for BFS
        Queue<Integer> q = new LinkedList<>();

        // Mark the start node as visited and enqueue it
        q.add(start);
        vis[start] = true;

        // Continue the BFS traversal
        while (!q.isEmpty()) {
            int node = q.poll(); // Dequeue a node

            // Traverse all adjacent (neighboring) nodes of the current node
            for (int it : adj.get(node)) {
                // If the neighbor hasn't been visited, mark and enqueue it
                if (!vis[it]) {
                    vis[it] = true;
                    q.add(it);
                }
            }
        }
    }

    /*
     * Function to count the number of connected components in the graph.
     * It iterates through each vertex and performs BFS if the node is unvisited.
     * Each BFS call corresponds to a new connected component.
     *
     * Parameters:
     * V   - Total number of vertices
     * adj - Adjacency list of the graph
     *
     * Returns:
     * Number of connected components in the graph
     */
    public int findNumberOfComponent(int V, List<List<Integer>> adj) {
        // Initialize component count
        int components = 0;

        // Boolean array to keep track of visited vertices
        boolean[] vis = new boolean[V];

        // Loop through each node in the graph
        for (int i = 0; i < V; i++) {
            // If the current node hasn't been visited, it belongs to a new component
            if (!vis[i]) {
                // Perform BFS from this unvisited node
                bfsOfGraph(V, adj, vis, i);
                // Increment component count after BFS finishes
                components++;
            }
        }

        // Return the total number of connected components
        return components;
    }
}
