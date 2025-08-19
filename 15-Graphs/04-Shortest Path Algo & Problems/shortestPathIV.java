import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/*
Problem Statement:

You are given an undirected weighted graph with n nodes (numbered 0 to n-1) and m edges. 
Each edge is represented by a triplet [u, v, w] meaning there is an edge between node u and node v with weight w.

Your task is to find the shortest distance from node 0 to every other node using Dijkstra’s Algorithm.

If a node is not reachable from node 0, return -1 for that node.

Input:
- An integer n → number of nodes
- An integer m → number of edges
- A 2D array edges of size m x 3, where each row is [u, v, w]

Output:
- A list of size n, where the i-th element is the shortest distance from node 0 to node i.
- If a node is not reachable, return -1 for that node.
*/

// Dijkstra's Algorithm for Undirected Graphs
class Solution4 {
    public List<Integer> shortestPathIV(int n, int m, int edges[][]) {
        int[] dis = new int[n];

        // Min-Heap based on distance (Node, Distance)
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        // Step 1: Initialize distance array with infinity
        for (int i = 0; i < n; i++) {
            dis[i] = Integer.MAX_VALUE;
        }

        // Step 2: Start from node 0
        dis[0] = 0;
        minHeap.add(new int[] { 0, 0 }); 

        // Step 3: Build adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges: u <-> v with weight w (undirected graph)
        for (int i = 0; i < m; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];

            adj.get(u).add(new int[] { v, w });
            adj.get(v).add(new int[] { u, w }); // add reverse edge
        }

        // Step 4: Dijkstra’s Algorithm
        while (!minHeap.isEmpty()) {
            int[] cur = minHeap.poll();
            int curNode = cur[0];
            int curDist = cur[1];

            if (curDist > dis[curNode]) continue; // optimization: skip stale entries

            for (int[] edge : adj.get(curNode)) {
                int adjNode = edge[0];
                int adjWt = edge[1];

                // Relaxation step
                if (curDist + adjWt < dis[adjNode]) {
                    dis[adjNode] = curDist + adjWt;
                    minHeap.offer(new int[] { adjNode, dis[adjNode] });
                }
            }
        }

        // Step 5: Convert dis[] to List<Integer> for return
        List<Integer> result = new ArrayList<>();
        for (int d : dis) {
            if (d == Integer.MAX_VALUE) {
                result.add(-1); // unreachable
            } else {
                result.add(d);
            }
        }
        return result;
    }
}
