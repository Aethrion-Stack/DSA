import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
// This is very slow code(Use Bellman Ford Algo for optimisation)
class Solution8 {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[2] - b[2]);

        // Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[] { f[1], f[2] });
        }

        // dist[node][stops] = min cost to reach node with "stops" flights
        int[][] dist = new int[n][k + 2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k + 2; j++) {
                dist[i][j] = Integer.MAX_VALUE;
            }
        }

        // {node, stops, cost}
        pq.offer(new int[] { src, 0, 0 });
        dist[src][0] = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            int stops = cur[1];
            int cost = cur[2];

            if (stops > k) continue; // cannot exceed k stops

            for (int[] adjNode : adj.get(node)) {
                int nextNode = adjNode[0];
                int price = adjNode[1];

                int newCost = cost + price;
                if (newCost < dist[nextNode][stops + 1]) {
                    dist[nextNode][stops + 1] = newCost;
                    pq.offer(new int[] { nextNode, stops + 1, newCost });
                }
            }
        }

        // Find the cheapest cost to dst with at most k+1 flights
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j <= k + 1; j++) {
            ans = Math.min(ans, dist[dst][j]);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}


/* 
class Solution8 {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        // Min-heap: {cost, node, stops}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, src, 0}); 

        int[][] dist = new int[n][k + 2];
        for (int i = 0; i < n; i++) Arrays.fill(dist[i], Integer.MAX_VALUE);
        dist[src][0] = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost = cur[0], node = cur[1], stops = cur[2];

            if (node == dst) return cost;
            if (stops > k) continue;

            for (int[] edge : adj.get(node)) {
                int next = edge[0], price = edge[1];
                int newCost = cost + price;

                if (newCost < dist[next][stops + 1]) {
                    dist[next][stops + 1] = newCost;
                    pq.offer(new int[]{newCost, next, stops + 1});
                }
            }
        }

        return -1;
    }
}
 */