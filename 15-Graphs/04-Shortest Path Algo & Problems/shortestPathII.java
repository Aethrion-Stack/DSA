import java.util.*;

// Directed Graph - Shortest Path in DAG using Topological Sort
class Solution2 {
    /**
     * Depth-First Search for Topological Sorting
     * node -> current node we are exploring
     * adj -> adjacency list (stores neighbors and edge weights)
     * vis -> visited array to avoid revisiting nodes
     * st -> stack to store nodes in topological order
     */
    public void dfs(int node, List<List<int[]>> adj, int[] vis, Stack<Integer> st) {
        vis[node] = 1; // mark node as visited

        // Explore all neighbors of the current node
        for (int[] it : adj.get(node)) {
            int v = it[0]; // neighbor node
            if (vis[v] == 0) { 
                dfs(v, adj, vis, st); // recursive DFS call
            }
        }

        // After exploring all children, push the node into the stack
        // This ensures Topological Order (parents pushed after children)
        st.push(node);
    }

    /**
     * Finds shortest path from source (node 0) to all other nodes in a DAG
     * N -> number of nodes
     * M -> number of edges
     * edges -> list of edges where each edge = [u, v, w] 
     *          u = starting node of edge
     *          v = ending node of edge
     *          w = weight of the edge
     */
    public int[] shortestPathII(int N, int M, int[][] edges) {
        Stack<Integer> st = new Stack<>(); // stack for topological sorting
        int[] vis = new int[N]; // visited array for DFS
        int[] dis = new int[N]; // stores shortest distances from source

        // Initialize all distances as infinity (unreachable initially)
        Arrays.fill(dis, Integer.MAX_VALUE);

        // Step 1: Build adjacency list
        // Each list stores pairs (neighbor, weight)
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }

        // Fill adjacency list with given edges
        for (int i = 0; i < M; i++) {
            int u = edges[i][0]; // start node
            int v = edges[i][1]; // end node
            int w = edges[i][2]; // edge weight
            adj.get(u).add(new int[]{v, w});
        }

        // Step 2: Topological Sort using DFS
        for (int i = 0; i < N; i++) {
            if (vis[i] == 0) {
                dfs(i, adj, vis, st);
            }
        }

        // Step 3: Set distance of source (node 0) to 0
        dis[0] = 0;

        // Step 4: Relax all edges in Topological Order
        while (!st.isEmpty()) {
            int node = st.pop();

            // If node has been reached earlier
            if (dis[node] != Integer.MAX_VALUE) {
                // Relax edges from this node
                for (int[] it : adj.get(node)) {
                    int adjNode = it[0]; // neighbor node
                    int adjWt = it[1];   // edge weight

                    // Relaxation step: update distance if shorter path found
                    if (dis[node] + adjWt < dis[adjNode]) {
                        dis[adjNode] = dis[node] + adjWt;
                    }
                }
            }
        }

        // Step 5: Replace infinity values with -1 (for unreachable nodes)
        for (int i = 0; i < N; i++) {
            if (dis[i] == Integer.MAX_VALUE) dis[i] = -1;
        }

        return dis; // return shortest distance array
    }
}

/**
 * Shortest Path in a Directed Acyclic Graph (DAG) using
 * Topological Sort + Edge Relaxation
 *
 * WHY THIS WORKS (Concept Recap)
 * ------------------------------
 * • In a DAG, there are no directed cycles. That means there's an ordering of nodes
 *   (topological order) such that every edge u -> v goes from earlier to later in the order.
 * • If we process nodes in that order, when we relax an edge u -> v we have already computed
 *   the shortest distance to u, so updating v = min(v, dist[u] + w) is correct.
 * • This method works with any edge weights (even negative) because there are no cycles.
 *
 * HIGH-LEVEL STEPS
 * ----------------
 * 1) Build an adjacency list of (neighbor, weight) for the directed graph.
 * 2) Do a DFS-based Topological Sort:
 *      - Visit all nodes; for each node, DFS to its neighbors first.
 *      - After exploring a node’s neighbors, push the node on a stack.
 *      - Popping the stack later gives nodes in topological order.
 * 3) Initialize distances:
 *      - dist[i] = +INF for all i
 *      - dist[source] = 0 (here source is fixed as node 0)
 * 4) Process nodes in topological order (pop from stack) and RELAX edges:
 *      - For each edge u -> v with weight w:
 *           if dist[u] + w < dist[v], then update dist[v]
 * 5) Post-process unreachable nodes: replace INF with -1 for clarity.
 *
 * COMPLEXITY
 * ----------
 * • Building adjacency: O(M), where M = number of edges
 * • DFS Topo Sort:      O(N + M)
 * • Relaxation pass:    O(M)
 * • Total:              O(N + M)
 * • Space:              O(N + M) for graph + recursion + stack + dist
 */