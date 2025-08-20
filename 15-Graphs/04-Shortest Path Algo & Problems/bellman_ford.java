import java.util.ArrayList;
import java.util.Arrays;

/*
### 1. Inputs

* V -> number of vertices
* edges -> ArrayList<ArrayList<Integer>> where each inner list contains [u, v, weight]
* S -> source vertex

### 2. Steps in code (Statement form)

1. Initialize dist[] array:
   * dist[S] = 0
   * All others dist[i] = Integer.MAX_VALUE

2. Repeat V-1 times:
   * For each edge (u, v, w) in edges:
       * If dist[u] != Integer.MAX_VALUE and dist[u] + w < dist[v]:
           * dist[v] = dist[u] + w

3. Optional: Check for negative weight cycles (not mandatory if problem guarantees none).
   If any edge can still be relaxed after V-1 iterations, it indicates a negative weight cycle.

4. Return the dist[] array.
*/

class Solution12 {
    public int[] bellman_ford(int V, ArrayList<ArrayList<Integer>> edges, int S) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[S] = 0;

        // Why n-1 iterations?
        // Because in the worst case, the longest path without cycles can have V-1 edges.
        // Relaxation: For each edge, if the distance to the source + edge weight is less than the distance to the destination, update it.
        
        // Step 1: Relax all edges V-1 times
        for (int i = 1; i <= V - 1; i++) {
            for (ArrayList<Integer> edge : edges) {
                int u = edge.get(0);
                int v = edge.get(1);
                int w = edge.get(2);

                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }
        // How to detect negative weight cycles?
        // On the V-th iteration, if we can still relax any edge means we can reduce the distance, it means there's a negative weight cycle.
        // This is because if a negative weight cycle exists, we can keep reducing the distance indefinitely.
        // So we can do one more iteration to check for negative cycles.
        
        // One extra iteration to check if any edge can still be relaxed → correctly marks -1 if negative cycle exists.

        // Step 2: Check for negative weight cycles
        for (ArrayList<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);

            if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                // Negative cycle detected, mark all nodes as -1
                Arrays.fill(dist, -1);
                break;
            }
        } 
        // If no negative cycle, return the distance array
        return dist;
    }
}


/* 
class Solution12 {
    public int[] bellmanFord(int V, int[][] edges, int S) {
        // Initialize distances
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[S] = 0;

        // Relax edges V-1 times
        for (int i = 0; i < V - 1; i++) {
            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        // Optional: check for negative weight cycles (if needed)
        // for (int[] edge : edges) {
        //     int u = edge[0], v = edge[1], w = edge[2];
        //     if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
        //         // Negative cycle detected
        //         return new int[] {-1}; 
        //     }
        // }

        return dist;
    }
}

 */
