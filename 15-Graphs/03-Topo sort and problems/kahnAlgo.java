import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution3 {
    public int[] topoSort(int V, List<List<Integer>> adj) {
    int[] indegree = new int[V];
    Queue<Integer> queue = new LinkedList<>();

    // Step 1: Calculate indegrees for all nodes
    for (int u = 0; u < V; u++) {
        for (int v : adj.get(u)) {
            indegree[v]++;
        }
    }

    // Step 2: Add all nodes with indegree 0 to the queue
    for (int i = 0; i < V; i++) {
        if (indegree[i] == 0) {
            queue.add(i);
        }
    }

    // Step 3: Process nodes in queue
    List<Integer> topoOrder = new ArrayList<>();
    while (!queue.isEmpty()) {
        int node = queue.poll();
        topoOrder.add(node);

        // For each adjacent node, decrement indegree
        for (int adjNode : adj.get(node)) {
            indegree[adjNode]--;

            // If indegree becomes 0, add to queue
            if (indegree[adjNode] == 0) {
                queue.add(adjNode);
            }
        }
    }

    // Step 4: Convert topoOrder list to array and return
    int[] result = new int[V];
    for (int i = 0; i < V; i++) {
        result[i] = topoOrder.get(i);
    }
    return result;
}

}
