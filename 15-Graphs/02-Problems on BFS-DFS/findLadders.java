import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class Solution12 {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        List<List<String>> ans = new ArrayList<>();

        // Step 1: Use BFS to find the shortest path from beginWord to endWord
        Queue<List<String>> queue = new LinkedList<>();

        // Step 2: Add all dictionary words to a set for quick lookup
        Set<String> set = new HashSet<>(wordList);

        // Edge Case: If endWord is not in wordList, no transformation is possible
        if (!set.contains(endWord)) return ans;

        // Step 3: Initialize the queue with the starting word as the first path
        List<String> temp = new ArrayList<>();
        temp.add(beginWord);
        queue.add(temp);

        boolean found = false; // Flag to stop BFS when we find the shortest path(s)

        Set<String> visited = new HashSet<>();        // Stores words visited so far to avoid cycles
        Set<String> levelVisited = new HashSet<>();   // Stores words visited in the current BFS level

        // Step 4: Perform BFS to explore all shortest transformation sequences
        while (!queue.isEmpty()) {
            int size = queue.size();      // Number of paths at the current level
            levelVisited.clear();         // Reset level visited set for this level

            // Process all paths at this BFS level
            for (int k = 0; k < size; k++) {
                List<String> cur = queue.poll();                    // Current transformation path
                String lastElement = cur.get(cur.size() - 1);       // Last word in the current path

                // If we reached the endWord, add this path to answer
                if (lastElement.equals(endWord)) {
                    ans.add(new ArrayList<>(cur));
                    found = true;     // Mark that we've found the endWord at this level
                    continue;
                }

                // Step 5: Try changing every letter of the last word to form new words
                for (int i = 0; i < lastElement.length(); i++) {
                    char[] word = lastElement.toCharArray();

                    for (char j = 'a'; j <= 'z'; j++) {
                        word[i] = j;
                        String newWord = new String(word);

                        // Check if the new word is valid and not already visited
                        if (set.contains(newWord) && !visited.contains(newWord)) {
                            List<String> newPath = new ArrayList<>(cur);   // Clone the current path
                            newPath.add(newWord);                          // Add the new word to the path
                            queue.add(newPath);                            // Push the new path to the queue
                            levelVisited.add(newWord);                     // Mark word visited at this level
                        }
                    }
                }
            }

            // Step 6: Add all words visited in this level to the global visited set
            visited.addAll(levelVisited);

            // Step 7: Stop BFS once the first shortest path is found
            if (found) break;
        }

        return ans; // Return all shortest transformation sequences
    }
}
