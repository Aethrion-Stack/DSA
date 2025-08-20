class Solution14 {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Initialize distance matrix
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) 
                    dist[i][j] = 0;        // Distance to itself is 0
                else 
                    dist[i][j] = (int)1e9; // Infinity for initially unreachable cities
            }
        }

        // Fill in direct edges from the input
        for (int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            int weight = edge[2];
            dist[from][to] = weight;    // Distance from 'from' to 'to'
            dist[to][from] = weight;    // Since it's bidirectional
        }

        // Floyd-Warshall algorithm to compute all-pairs shortest paths
        for (int k = 0; k < n; k++) {          // Consider each city as intermediate
            for (int i = 0; i < n; i++) {      // Start city
                for (int j = 0; j < n; j++) {  // End city
                    if (dist[i][k] != 1e9 && dist[k][j] != 1e9) {
                        // Update the shortest distance via intermediate k
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        // Variables to track the answer
        int minCount = n;  // Minimum number of reachable cities
        int city = 0;      // City with the minimum reachable cities

        // Count reachable cities for each city
        for (int i = 0; i < n; i++) {
            int count = 0;  // Count of cities reachable within distanceThreshold
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] <= distanceThreshold) {
                    count++;
                }
            }

            // Update the city if it has fewer reachable cities
            if (count < minCount) {
                minCount = count;
                city = i;
            } 
            // Tie-breaker: choose city with greater index if counts are equal
            else if (count == minCount) {
                city = Math.max(city, i);
            }
        }

        return city; // Return the city with the smallest number of reachable neighbors
    }
}

/*
Problem Explanation:

1. Graph of cities:
   - There are 'n' cities numbered from 0 to n-1.
   - edges[i] = [from, to, weight] represents a bidirectional road 
     between 'from' and 'to' with distance 'weight'.

2. Distance threshold:
   - A distanceThreshold is given.
   - Only consider cities reachable from a city if the shortest path 
     distance is less than or equal to distanceThreshold.

3. Goal:
   - For each city, count how many other cities are reachable within 
     the distanceThreshold.
   - Return the city with the smallest number of reachable cities.
   - If multiple cities have the same smallest number, return the 
     city with the largest index.

4. Key points:
   - "Reachable" means there exists a path (not necessarily direct) 
     whose total distance is <= distanceThreshold.
   - Need to compute shortest distances between all city pairs, which 
     can be done using Floyd-Warshall or Dijkstra's algorithm.

In short:
   - For each city, count reachable cities within the threshold distance.
   - Return the city that can reach the fewest cities.
   - If tied, return the city with the higher number.
*/

