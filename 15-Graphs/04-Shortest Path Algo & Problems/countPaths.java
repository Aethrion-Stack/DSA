import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Solution10 {
    public int countPaths(int n, int[][] roads) {
        int m = roads.length;
        long mod = 1000000007L;
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        long[] ways = new long[n];
        ways[0] = 1; // only 1 way to start at source

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.offer(new long[] { 0, 0L }); // node, time
        dist[0] = 0;

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) { // fixed: <= n not needed
            adj.add(new ArrayList<>());
        }

        for (int[] path : roads) {
            int u = path[0], v = path[1], t = path[2];
            adj.get(u).add(new int[] { v, t });
            adj.get(v).add(new int[] { u, t });
        }

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[0];
            long time = cur[1];

            if (time > dist[node])
                continue; // skip outdated state

            for (int[] adjNode : adj.get(node)) {
                int newNode = adjNode[0];
                long newTime = time + adjNode[1];

                if (newTime < dist[newNode]) {
                    dist[newNode] = newTime;
                    ways[newNode] = ways[node]; // reset with current node’s ways
                    pq.offer(new long[] { newNode, newTime });

                } else if (newTime == dist[newNode]) {
                    ways[newNode] = (ways[newNode] + ways[node]) % mod; // add extra ways
                }
            }
        }
        return (int) (ways[n - 1] % mod);
    }
}
