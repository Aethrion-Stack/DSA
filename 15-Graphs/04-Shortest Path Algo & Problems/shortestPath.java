import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
// Undirected Graph
class Solution1 {
    public int[] shortestPath(int[][] edges, int N, int M) {

        int[] dist = new int[N];
        // Initialize distances to -1 (unreachable)
        for (int i = 0; i < N; i++) {
            dist[i] = -1;
        }

        // Adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < M; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u); // undirected
        }

        // BFS
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0});
        dist[0] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int node = cur[0];
            int curDist = cur[1];

            for (int neighbor : adj.get(node)) {
                if (dist[neighbor] == -1) { // not visited
                    dist[neighbor] = curDist + 1;
                    q.add(new int[]{neighbor, curDist + 1});
                }
            }
        }

        return dist;
    }
}
