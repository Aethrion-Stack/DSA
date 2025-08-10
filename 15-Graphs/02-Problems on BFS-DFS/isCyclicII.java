import java.util.List;

class Solution14 {

    /**
     * DFS Method: Detects cycle starting from a given node
     *
     * Steps:
     * 1. Mark current node as visited (`vis[startNode] = 1`).
     * 2. Mark it as part of the current recursion stack (`pathVisited[startNode] = 1`).
     * 3. For each adjacent node:
     *      a) If it’s not visited, recursively call DFS on it.
     *      b) If DFS returns true → cycle found → return true.
     *      c) If it's already in the recursion stack (`pathVisited[adjNode] == 1`) → cycle found → return true.
     * 4. Backtrack: unmark the node from `pathVisited` when returning.
     * 5. If no adjacent node forms a cycle, return false.
     */

    // 🔹 DFS method to detect cycle in directed graph
    public boolean dfs(int startNode, int[] vis, int[] pathVisited, List<List<Integer>> adj) {
        vis[startNode] = 1;          // Mark current node as visited
                                     // vis[] = "Have I visited this node ever before?"
        pathVisited[startNode] = 1;  // Mark current node in the recursion stack (path)
                                     // pathVisited[] = "Is this node currently in my ongoing DFS path (recursion call)?"
        // Traverse all adjacent nodes
        for (int adjNode : adj.get(startNode)) {
            if (vis[adjNode] == 0) { // If adjacent node is not visited
                if (dfs(adjNode, vis, pathVisited, adj)) {
                    return true; // Cycle found in DFS call
                }
            }
            // If adjacent node is already in the recursion stack → cycle detected
            else if (pathVisited[adjNode] == 1) {  // This steps get executed when we find vis[adjNode] == 1
                return true;                       // When both are equal to 1 then a cycle exists
            }
        }

        // Backtrack: remove the node from the current path
        pathVisited[startNode] = 0;
        return false; // No cycle found from this path
    }

    /**
     * Main Method: Checks if any cycle exists in the directed graph
     *
     * Steps:
     * 1. Create arrays:
     *      - `vis[]` → tracks visited nodes.
     *      - `pathVisited[]` → tracks nodes in the current DFS path.
     * 2. Loop over all nodes (0 to N-1) to handle disconnected graphs.
     * 3. If the node is unvisited, call `dfs()` on it.
     * 4. If `dfs()` returns true → immediately return true (cycle found).
     * 5. If loop finishes without finding a cycle → return false.
     */
    
     // 🔹 Main method to check if graph has a cycle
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

/*
✅ Steps to Solve "Detect Cycle in Directed Graph" using DFS:

1. **Understand the Problem**
   - A directed graph has a cycle if you can start at some node and follow directed edges back to the same node.

2. **Approach**
   - Use DFS to explore the graph.
   - Keep track of:
     a) Visited nodes (`vis[]`)
     b) Nodes in the current recursion stack (`pathVisited[]`).

3. **Cycle Detection Rule**
   - If you reach a node that is already in the recursion stack → cycle exists.

4. **Backtracking**
   - When DFS returns from a node, mark it as not in the current path (`pathVisited[node] = 0`).

5. **Disconnected Graphs**
   - Run DFS from all unvisited nodes (to cover multiple components).

6. **Time Complexity**
   - O(V + E) → V = vertices, E = edges
   - Each node and edge is visited once.

7. **Space Complexity**
   - O(V) for recursion stack + O(V) for visited/pathVisited arrays.
*/
