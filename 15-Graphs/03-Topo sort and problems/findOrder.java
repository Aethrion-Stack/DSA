import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution5 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Queue<Integer> queue = new LinkedList<>();

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        List<Integer> ans = new ArrayList<>();

        // Build graph and indegree array
        for (int[] pre : prerequisites) {
            int course = pre[0];
            int prereq = pre[1];
            adj.get(prereq).add(course);  // prereq --> course
            indegree[course]++;
        }

        // Enqueue all nodes with indegree 0
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // BFS (Kahn's Algorithm)
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            ans.add(cur);

            for (int it : adj.get(cur)) {
                indegree[it]--;
                if (indegree[it] == 0) {
                    queue.add(it);
                }
            }
        }

        // If cycle exists, return empty array
        if (ans.size() < numCourses) {
            return new int[0];
        }

        // Convert List<Integer> to int[]
        int[] order = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            order[i] = ans.get(i);
        }
        return order;
    }
}
