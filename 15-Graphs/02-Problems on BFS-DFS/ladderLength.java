import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class Solution11 {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // 📘 Step 1: Convert wordList to a set for O(1) lookups
        Set<String> set = new HashSet<>(wordList);

        // 📘 Step 2: If endWord is not in the list, no transformation is possible
        if (!set.contains(endWord)) return 0;

        // 📘 Step 3: Initialize BFS queue
        // Each element is a pair [currentWord, level]
        Queue<String[]> queue = new LinkedList<>();
        queue.add(new String[] { beginWord, "1" });

        // 📘 Step 4: Remove the beginWord from the set to avoid revisiting
        set.remove(beginWord);

        // 📘 Step 5: BFS traversal begins
        while (!queue.isEmpty()) {
            String[] cur = queue.poll();
            String word = cur[0];                // Current word being explored
            int level = Integer.parseInt(cur[1]); // Level/depth of transformation

            // 📘 Step 6: If the endWord is found, return the number of transformations
            if (word.equals(endWord)) {
                return level;
            }

            // 📘 Step 7: Try all possible one-letter transformations
            for (int i = 0; i < word.length(); i++) {
                char[] wordArr = word.toCharArray(); // Convert word to char array

                for (char ch = 'a'; ch <= 'z'; ch++) {
                    if (wordArr[i] == ch) continue; // Skip if same character

                    wordArr[i] = ch; // Replace character
                    String newWord = new String(wordArr); // New transformed word

                    // 📘 Step 8: If new word exists in the word set:
                    if (set.contains(newWord)) {
                        queue.add(new String[] { newWord, String.valueOf(level + 1) }); // Add to queue
                        set.remove(newWord); // Remove from set to prevent revisiting
                    }
                }
            }
        }

        // 📘 Step 9: If no transformation found
        return 0;
    }
}
