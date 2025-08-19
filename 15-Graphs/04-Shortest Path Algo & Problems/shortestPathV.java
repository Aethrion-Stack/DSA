import java.util.*;

// Dijkstra's Algorithm using HashSet (not optimal but for learning purpose)
class Solution5 {
    public List<Integer> shortestPathV(int n, int m, int edges[][]) {
        int[] dis = new int[n];
        Set<int[]> set = new HashSet<>();

        // initialize distances
        Arrays.fill(dis, Integer.MAX_VALUE);

        // build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        // source node distance = 0
        dis[0] = 0;
        set.add(new int[]{0, 0}); // {node, distance}

        while (!set.isEmpty()) {
            // Pick any element from HashSet (not necessarily min dist!)
            Iterator<int[]> it = set.iterator();
            int[] cur = it.next();
            it.remove();

            int node = cur[0];
            int dist = cur[1];

            for (int[] nei : adj.get(node)) {
                int adjNode = nei[0];
                int adjDist = nei[1];

                if (dist + adjDist < dis[adjNode]) {
                    dis[adjNode] = dist + adjDist;
                    set.add(new int[]{adjNode, dis[adjNode]});
                }
            }
        }

        // convert distances into List<Integer>, replace INF with -1
        List<Integer> result = new ArrayList<>();
        for (int d : dis) {
            result.add(d == Integer.MAX_VALUE ? -1 : d);
        }
        return result;
    }

    // driver
    public static void main(String[] args) {
        Solution5 sol = new Solution5();
        int n = 6, m = 5;
        int[][] edges = {
            {2, 5, 6},
            {1, 4, 4},
            {3, 6, 1},
            {4, 5, 5},
            {1, 2, 2}
        };
        List<Integer> ans = sol.shortestPathV(n, m, edges);
        System.out.println(ans);
    }
}
