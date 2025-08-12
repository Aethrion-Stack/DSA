import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// If count < numCourses, it means some courses never got processed in the loop.
// Reason:
// 1. In Kahn’s algorithm, a course enters the queue only when its indegree becomes 0
//    → meaning all its prerequisites are already completed.
// 2. If there's a cycle, courses in that cycle will never have indegree = 0
//    → because they depend on each other in a loop.
// Hence, count < numCourses ⇒ cycle exists ⇒ cannot finish all courses.

class Solution4 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Queue<Integer> queue = new LinkedList<>();

        // Step 1: Create adjacency list to store graph
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Create indegree array to store number of prerequisites for each course
        int[] indegree = new int[numCourses];

        // Step 3: Build graph and fill indegree array
        // For each [course, prereq], add edge prereq → course and increment indegree[course]
        for (int[] pre : prerequisites) {
            int course = pre[0]; // Course to be taken
            int prereq = pre[1]; // Prerequisites of the course
            adj.get(prereq).add(course);
            indegree[course]++;
        }

        // Step 4: Add all courses with no prerequisites (indegree 0) to queue
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        // Step 5: Process courses using BFS (Kahn's Algorithm)
        int count = 0; // number of courses that can be taken
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            count++; // course taken

            // Reduce indegree of neighbors (dependent courses)
            for (int it : adj.get(cur)) {
                indegree[it]--;
                // If no more prerequisites, add to queue
                if (indegree[it] == 0) {
                    queue.add(it);
                }
            }
        }

        // Step 6: If we processed all courses, schedule is possible (no cycle)
        return count == numCourses;
    }
}
