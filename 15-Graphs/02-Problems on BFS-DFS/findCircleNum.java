import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution1 {
    
    /*
     * BFS traversal to mark all nodes in a connected component starting from 'start'.
     * 
     * Parameters:
     * - V: Total number of vertices (nodes)
     * - adj: Adjacency list of the graph
     * - vis: Boolean array to keep track of visited nodes
     * - start: Node to start BFS traversal
     */
    public void bfsOfGraph(int V, List<List<Integer>> adj, boolean[] vis, int start) {
        Queue<Integer> q = new LinkedList<>();
        vis[start] = true;  // Mark the start node as visited
        q.add(start);       // Enqueue the start node

        // Perform standard BFS
        while (!q.isEmpty()) {
            int node = q.poll();  // Dequeue the current node

            // Traverse all unvisited neighbors of the current node
            for (int it : adj.get(node)) {
                if (!vis[it]) {
                    vis[it] = true;  // Mark neighbor as visited
                    q.add(it);       // Enqueue the neighbor
                }
            }
        }
    }

    /*
     * Main function to find the number of connected components (provinces)
     * from a given adjacency matrix (isConnected).
     * 
     * Parameters:
     * - isConnected: A 2D matrix where isConnected[i][j] = 1 indicates
     *   a direct connection between city i and city j.
     *
     * Returns:
     * - Number of provinces (connected components)
     */
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;  // Number of cities (nodes)

        // Convert adjacency matrix to adjacency list for easier traversal
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        // Fill the adjacency list from the matrix
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                // Only add edge if i != j and isConnected[i][j] == 1
                if (isConnected[i][j] == 1 && i != j) {
                    adj.get(i).add(j);  // Add j to i’s neighbor list
                }
            }
        }

        boolean[] vis = new boolean[V];  // Visited array to track visited cities
        int count = 0;  // To count the number of provinces (connected components)

        // Traverse each node
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                // If the node hasn't been visited, it starts a new province
                count++;
                bfsOfGraph(V, adj, vis, i);  // Explore all cities in the current province
            }
        }

        return count;  // Return total number of provinces
    }
}


// Step 1: Get the number of vertices (cities/nodes) from the size of the adjacency matrix
// Each row in the matrix represents one city, so the total number of cities = matrix length
// int V = isConnected.length;

// Step 2: Initialize the adjacency list to represent the graph
// We're creating a list of lists: each index will store a list of its connected neighbors
// List<List<Integer>> adj = new ArrayList<>();

// For each node from 0 to V-1, create an empty list (this is where neighbors will be added)
// for (int i = 0; i < V; i++) {
//     adj.add(new ArrayList<>());  // adj.get(i) is the list of neighbors for node i
// }

// Step 3: Convert the adjacency matrix (isConnected) to the adjacency list (adj)
// We iterate through the matrix to identify which nodes are directly connected
// for (int i = 0; i < V; i++) {
//     for (int j = 0; j < V; j++) {

//         Matrix element isConnected[i][j] == 1 means there is a direct connection
//         between node i and node j (i.e., they are friends / connected cities).

//         We ignore the case where i == j because it's a self-loop and not needed here
//         if (isConnected[i][j] == 1 && i != j) {

//             Add j to i's neighbor list in the adjacency list
//             adj.get(i).add(j);

//             Since the graph is undirected, you might also add:
//             adj.get(j).add(i);
//             However, we skip this to avoid double-adding, since the matrix is symmetric
//         }
//     }
// }
