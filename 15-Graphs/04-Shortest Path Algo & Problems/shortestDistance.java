
// Floyds Warshalls Algorithm
class Solution13 {
    // Function to calculate the shortest distances between all pairs of vertices
    public void shortestDistance(int[][] matrix) {
        // n stores the number of vertices (size of the matrix).
        int n = matrix.length; // Number of vertices in the graph

        // Step 1: Preprocessing the input matrix
        // Nested loops iterate over all pairs of vertices (i, j).
        // If there is no direct edge between i and j (represented as -1), treat it as infinity.
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // If there is no direct edge between i and j (represented as -1), treat it as infinity
                if (matrix[i][j] == -1) matrix[i][j] = (int) 1e9;

                // Distance from a vertex to itself is always 0
                if (i == j) matrix[i][j] = 0;
            }
        }

        // Step 2: Floyd-Warshall algorithm to compute shortest distances
        // The algorithm considers each vertex k as an intermediate point and checks if the path i → k → j is shorter than the current i → j.
        // If it is shorter, update the distance.
        // The outer loop iterates over all vertices k, while the inner loops iterate over all pairs of vertices (i, j).
        // This is done to ensure that all pairs of vertices are considered for potential shortest paths.
        // Note: The algorithm assumes that the input graph does not contain negative weight cycles.
        for (int k = 0; k < n; k++) { // Consider each vertex 'k' as an intermediate node
            for (int i = 0; i < n; i++) { // Iterate over all starting vertices 'i'
                for (int j = 0; j < n; j++) { // Iterate over all ending vertices 'j'
                    // Only update if paths through 'k' exist (avoid integer overflow)
                    // Check if the path i → k → j is shorter than the current i → j
                    if (matrix[i][k] != 1e9 && matrix[k][j] != 1e9) {
                        // Update shortest distance from 'i' to 'j' using 'k' as intermediate
                        matrix[i][j] = Math.min(matrix[i][j], matrix[i][k] + matrix[k][j]);
                    }
                }
            }
        }

        // Step 3: Detect negative weight cycles
        // If distance from a vertex to itself becomes negative, a negative cycle exists
        for (int i = 0; i < n; i++) {
            if (matrix[i][i] < 0) {
                System.out.println("Graph contains a negative weight cycle");
            }
        }

        // Step 4: Postprocessing the matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Convert large values (infinity) back to -1 to indicate no path exists
                if (matrix[i][j] == (int) 1e9) matrix[i][j] = -1;
            }
        }
    }
}
