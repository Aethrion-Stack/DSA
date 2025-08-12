
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// What graph.length vs graph[0].length mean
// -----------------------------------------
//
// Given int[][] graph (adjacency list style):
//
// graph.length → number of nodes (call it n).
// Each row graph[i] represents the neighbors of node i,
// so the number of rows equals how many vertices there are.
//
// graph[0].length → number of neighbors of node 0 (the length of that first row).
// This is not the number of nodes in the whole graph — just how many outgoing edges node 0 has.
/*           int[][] graph = {
            {1, 2},   // graph[0].length == 2
            {2, 3},
            {5},
            {0},
            {5},
            {},
            {}
          };
  Here graph.length == 7 (nodes 0..6). But graph[0].length == 2.
 */
class Solution6 {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> adjRev = new ArrayList<>();
        int[] indegree = new int[n];

        // Step 1: Build reversed graph and indegree array
        for (int i = 0; i < n; i++) {
            adjRev.add(new ArrayList<>());
        }
        // Kahn’s algorithm for safe states works on the reversed graph, not the original

        // Here, graph is adjacency list form, not a list of pairs like prerequisites in course schedule problems.
        // graph[i] is an array of all nodes reachable from i
        for (int u = 0; u < n; u++) {
            for (int v : graph[u]) {  // Earlier: [u,v] edge u → v
                adjRev.get(v).add(u); // reverse edge: v → u
                indegree[u]++;       // count original incoming edges
            }
        }

        // Step 2: Add terminal nodes (indegree = 0 in original) to queue
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // Step 3: BFS in reversed graph
        List<Integer> safe = new ArrayList<>();
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            safe.add(cur);

            for (int prev : adjRev.get(cur)) {
                indegree[prev]--;
                if (indegree[prev] == 0) {
                    queue.add(prev);
                }
            }
        }

        // Step 4: Sort result
        Collections.sort(safe);
        return safe;
    }
}