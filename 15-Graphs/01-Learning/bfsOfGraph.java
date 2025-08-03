import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution2 {
    // Function to perform BFS traversal of a graph starting from node 0
    public List<Integer> bfsOfGraph(int V, List<List<Integer>> adj) {
        // List to store the BFS traversal result
        List<Integer> bfs = new ArrayList<>();

        // Boolean array to mark visited nodes
        boolean visited[] = new boolean[V];

        // Queue to support BFS traversal (FIFO)
        Queue<Integer> q = new LinkedList<>();

        // Start BFS from node 0
        q.add(0);
        visited[0] = true;

        // Continue until all reachable nodes are visited
        while (!q.isEmpty()) {
            // Remove the front node from the queue
            Integer node = q.poll();

            // Add the current node to the BFS result
            bfs.add(node);

            // Traverse all adjacent (neighboring) nodes
            for (Integer it : adj.get(node)) {
                // If the neighbor hasn't been visited, mark and enqueue it
                if (!visited[it]) {
                    visited[it] = true;
                    q.add(it);
                }
            }
        }

        // Return the final BFS traversal list
        return bfs;
    }

    public static void main(String[] args) {
        // Number of vertices
        int V = 5;

        // Create adjacency list for the graph
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges to the undirected graph
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(0);
        adj.get(1).add(3);
        adj.get(2).add(0);
        adj.get(3).add(1);
        adj.get(4).add(2); // This edge makes node 4 disconnected from the rest ,so wont appear in the o/p

        // Create an instance of Solution2 and call bfsOfGraph
        Solution2 sol = new Solution2();
        List<Integer> result = sol.bfsOfGraph(V, adj);

        // Print the BFS traversal result
        System.out.println("BFS Traversal from node 0: " + result);
    }
}


/* 
 // BFS trsversal for disconnected Graph
 class Solution2 {
    // Function to perform BFS traversal for a disconnected graph
    public List<Integer> bfsOfDisconnectedGraph(int V, List<List<Integer>> adj) {
        List<Integer> bfs = new ArrayList<>();
        boolean visited[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        // Loop through all vertices to handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                // Start BFS from unvisited node
                q.add(i);
                visited[i] = true;

                while (!q.isEmpty()) {
                    Integer node = q.poll();
                    bfs.add(node);

                    for (Integer it : adj.get(node)) {
                        if (!visited[it]) {
                            visited[it] = true;
                            q.add(it);
                        }
                    }
                }
            }
        }
        return bfs;
    }

    public static void main(String[] args) {
        // Number of vertices
        int V = 5;

        // Create adjacency list for the graph
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges to the undirected graph
        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(0).add(2);
        adj.get(2).add(0);

        adj.get(1).add(3);
        adj.get(3).add(1);

        adj.get(2).add(4);  // make 4 connected
        adj.get(4).add(2);  // add reverse connection since it's undirected

        // Create an instance and call BFS for disconnected graph
        Solution2 sol = new Solution2();
        List<Integer> result = sol.bfsOfDisconnectedGraph(V, adj);

        // Print the complete BFS traversal
        System.out.println("BFS Traversal of entire graph: " + result);
    }
}
 */
