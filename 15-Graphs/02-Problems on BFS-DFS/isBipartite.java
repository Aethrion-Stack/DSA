import java.util.Queue;
import java.util.LinkedList;

class Solution13 {

    /**
     * This method performs BFS starting from 'startNode' and tries to color the graph using 2 colors.
     * If it finds a conflict (i.e., two adjacent nodes having the same color), it returns false.
     */
    // BFS function to check 
    public boolean check(int[][] graph, int startNode, int[] color, Queue<Integer> q) {
        color[startNode] = 0; // Start coloring the first node with color 0
        q.add(startNode);     // Add it to the queue for BFS

        while (!q.isEmpty()) {
            int currentNode = q.poll(); // Get the next node to process

            // Visit all adjacent nodes of currentNode
            for (int adjNode : graph[currentNode]) {
                if (color[adjNode] == -1) {
                    // If the adjacent node is not colored, assign it the opposite color
                    color[adjNode] = 1 - color[currentNode];
                    q.add(adjNode); // Add this node to the queue for further BFS
                } else if (color[adjNode] == color[currentNode]) {
                    // If adjacent node has the same color => Not Bipartite
                    return false;
                }
            }
        }

        return true; // No conflicts found => This component is bipartite
    }

    /**
     * This method checks whether the entire graph is bipartite or not.
     * It handles disconnected graphs by running BFS from every unvisited node.
     */
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;       // Total number of nodes
        int[] color = new int[V];   // Color array to keep track of colors assigned to nodes

        // Step 1: Initialize all nodes with -1 (unvisited / uncolored)
        for (int i = 0; i < V; i++) {
            color[i] = -1;
        }

        Queue<Integer> q = new LinkedList<>(); // Queue for BFS traversal

        // Step 2: Traverse every node to handle disconnected graphs
        for (int i = 0; i < V; i++) {
            // If node i is not colored, start BFS from it
            if (color[i] == -1) {
                if (!check(graph, i, color, q)) {
                    return false; // If any component is not bipartite, return false
                }
            }
        }

        return true; // All components checked and are bipartite
    }
}

/*
    
  class Solution13 {

    // DFS function to check bipartiteness from a starting node
    public boolean check(int[][] graph, int node, int[] color) {
        if (color[node] == -1) {
            color[node] = 0;  // Start with color 0
        }

        for (int adjNode : graph[node]) {
            if (color[adjNode] == -1) {
                color[adjNode] = 1 - color[node];  // Alternate color
                if (!check(graph, adjNode, color)) {
                    return false;
                }
            } else if (color[adjNode] == color[node]) {
                return false;  // Same color adjacent found
            }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int[] color = new int[V];
        for (int i = 0; i < V; i++) {
            color[i] = -1;  // Initialize all nodes as unvisited
        }

        for (int i = 0; i < V; i++) {
            if (color[i] == -1) {
                if (!check(graph, i, color)) {
                    return false;
                }
            }
        }

        return true;
    }
} 
    */


// ✅ Steps to Solve the "Is Graph Bipartite" Problem (Using BFS or DFS):

// 1. Understand the Problem:
//    - A graph is bipartite if you can divide its nodes into two groups 
//      such that no two adjacent nodes belong to the same group.
//    - This is equivalent to checking if the graph can be colored using two colors 
//      such that no adjacent nodes share the same color.

// 2. Choose an Algorithm:
//    - You can use either BFS (Breadth-First Search) or DFS (Depth-First Search) 
//      to traverse the graph and attempt to color it.

// 3. Handle Disconnected Graphs:
//    - Since the graph may consist of multiple disconnected components, 
//      perform BFS or DFS on each unvisited node.

// 4. Coloring Rule:
//    - Start by coloring the initial node with color 0.
//    - For every visited node, color all its adjacent nodes with the opposite color (1 - current).
//    - If an adjacent node is already colored with the same color as the current node, 
//      the graph is not bipartite – return false.

// 5. Store Colors:
//    - Use a `color[]` array to track the color of each node.
//    - Initialize all entries of `color[]` to -1 to represent unvisited nodes.

// 6. Final Check:
//    - Traverse all nodes using BFS or DFS.
//    - If any component fails the bipartite check (due to a color conflict), return false.
//    - If all components are valid, return true.



