import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution3 {
    public boolean isCyclic(int N, List<List<Integer>> adj) {
        int[] indegree = new int[N];
        Queue<Integer> queue = new LinkedList<>();

        // Step 1: Calculate indegree of each node
        for (int u = 0; u < N; u++) {
            for (int v : adj.get(u)) {
                indegree[v]++;
            }
        }

        // Step 2: Add all nodes with indegree 0 to the queue
        for (int i = 0; i < N; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0; // To count nodes processed

        // Step 3: Process nodes in queue
        while (!queue.isEmpty()) {
            int node = queue.poll();
            count++;

            for (int adjNode : adj.get(node)) {
                indegree[adjNode]--;

                if (indegree[adjNode] == 0) {
                    queue.add(adjNode);
                }
            }
        }

        // Step 4: Check if all nodes were processed
        return count != N; // if count < N, cycle exists -> return true, else false
    }

}

/*
How Kahn’s Algorithm detects cycle:

1. Calculate indegree for all nodes.

2. Enqueue nodes with indegree 0.

3. While queue is not empty:
   - Dequeue node u.
   - For each neighbor v of u:
       - Decrease indegree of v by 1.
       - If indegree of v becomes 0, enqueue it.

4. Keep track of count of nodes processed.

5. If count of processed nodes < total nodes, then a cycle exists 
   (because nodes in a cycle never get indegree 0).

Step-by-step to proceed:

- Initialize an indegree array for all N nodes.

- Fill indegree array by iterating adjacency list.

- Create a queue and enqueue all nodes with indegree 0.

- Initialize count = 0 to track processed nodes.

- While queue is not empty:
   - Poll node.
   - Increase count.
   - For each neighbor of polled node:
       - Decrement indegree.
       - If indegree becomes 0, enqueue neighbor.

- After processing:
   - If count == N return false (no cycle),
   - Else return true (cycle detected).
*/
