
// The code has minor errors so,its yet to be corrected

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// In terms of graph representation: 
// u → v means "u must come before v" in the alien alphabet.
//
// How we get u and v:
// u = the letter in the first word at the mismatch position
// v = the letter in the second word at the mismatch position
//
// This edge is from u to v (normal direction, not reversed).
 // eg: "bacd" comes before "acbd" ==> mapping is from b --> a
class Solution8 {
    public String findOrder(String[] dict, int N, int K) {

        // Create adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            adj.add(new ArrayList<>());
        }

        boolean foundDiff = false;

        // Build graph from consecutive words
        for (int i = 0; i < N - 1; i++) {
            String s1 = dict[i];
            String s2 = dict[i + 1];

            for (int j = 0; j < Math.min(s1.length(), s2.length()); j++) {
                if (s1.charAt(j) != s2.charAt(j)) {
                    int from = s1.charAt(j) - 'a';
                    int to = s2.charAt(j) - 'a';
                    adj.get(from).add(to);     // from --> to
                    break;
                }
            }

            // Prefix check
         if (!foundDiff && s1.length() > s2.length()) {
             return ""; // invalid dictionary
         }
        }

         

        // Step 1: Compute in-degree
        int[] inDegree = new int[K];
        for (int u = 0; u < K; u++) {
            for (int v : adj.get(u)) {
                inDegree[v]++;
            }
        }

        // Step 2: Initialize queue with nodes of in-degree 0
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < K; i++) {
            if (inDegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 3: Kahn's Algorithm for Topological Sort
        StringBuilder order = new StringBuilder();
        while (!q.isEmpty()) {
            int node = q.poll();
            order.append((char) (node + 'a'));

            for (int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        // If order size != K, graph has a cycle (invalid)
        if (order.length() != K) {
            return "";
        }

        return order.toString();
    }
}