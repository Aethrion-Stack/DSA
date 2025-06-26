
/* Comparator Logic:
 * The comparator returns an integer:
 a) A negative value if a should appear before b.
 b) Zero if a and b are equal.
 c) A positive value if a should appear after b.
 */
import java.util.*;
// Optimal solution to sort characters in a string by their frequency
class Solution1 {
    public String frequencySort(String s) {
        // Step 1: Create a frequency array for all ASCII characters (0-127)
        int[] freq = new int[128]; // Works because all characters are ASCII
        for (char ch : s.toCharArray()) {
            freq[ch]++; // Count frequency of each character
        }

        // Step 2: Store characters that appear in the input string
        List<Character> chars = new ArrayList<>();
        for (char ch = 0; ch < 128; ch++) {
            if (freq[ch] > 0) {
                chars.add(ch); // Add only characters that occur at least once
            }
        }

        // Step 3: Sort the character list based on their frequency in descending order
        chars.sort((a, b) -> freq[b] - freq[a]);

        // Step 4: Build the result string by repeating each character according to its frequency
        StringBuilder sb = new StringBuilder();
        for (char ch : chars) {
            // String.valueOf(ch).repeat(freq[ch]) repeats the character freq[ch] times
            sb.append(String.valueOf(ch).repeat(freq[ch]));
        }

        // Step 5: Return the final sorted string
        return sb.toString();
    }

    public static void main(String[] args) {
        Solution1 sol = new Solution1(); // Create an instance of Solution1

        // Test cases
        String s = "tree";     // Expected output: "eert" or "eetr"
        String s1 = "cacaca";  // Expected output: "aaaccc" or "cccaaa"
        String s2 = "Aabb";    // Expected output: "bbAa" or "bbaA"

        // Display the results
        System.out.println(sol.frequencySort(s));   // Output for "tree"
        System.out.println(sol.frequencySort(s1));  // Output for "cacaca"
        System.out.println(sol.frequencySort(s2));  // Output for "Aabb"
    }
}


// class Solution1 {
//     // Method to sort characters in a string by frequency in descending order
//     public String frequencySort(String s) {
//         // Step 1: Frequency counting
//         int[] freq = new int[128]; // Array to store frequency of each ASCII character
//         for (char ch : s.toCharArray()) freq[ch]++; // Increment frequency for each character

//         // Step 2: Prepare array of Characters for sorting
//         Character[] chars = new Character[s.length()];
//         for (int i = 0; i < s.length(); i++) chars[i] = s.charAt(i);

//         // Step 3: Custom sorting logic
//         Arrays.sort(chars, (a, b) -> {
//             if (freq[a] == freq[b]) return a - b; // Lexicographical order if frequencies are equal
//             return freq[b] - freq[a]; // Sort by frequency in descending order
//         });

//         // Step 4: Build the result string using sorted characters
//         StringBuilder sb = new StringBuilder();
//         for (char ch : chars) sb.append(ch);

//         return sb.toString(); // Return the final sorted string
//     }

//     public static void main(String[] args) {
//         Solution1 sol = new Solution1(); // Create an instance of Solution1

//         // Test cases
//         String s = "tree";     // Expected output: "eert" (or "eetr")
//         String s1 = "cacaca";  // Expected output: "aaaccc" (or "cccaaa")
//         String s2 = "Aabb";    // Expected output: "bbAa" (or "bbaA")

//         // Display the results
//         System.out.println(sol.frequencySort(s));   // Output for "tree"
//         System.out.println(sol.frequencySort(s1));  // Output for "cacaca"
//         System.out.println(sol.frequencySort(s2));  // Output for "Aabb"
//     }
// }


// class Solution1 {
//     public String frequencySort(String s) {
//         // Step 1: Count frequency of each character
//         Map<Character, Integer> freqMap = new HashMap<>();
//         for (char c : s.toCharArray()) {
//             freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
//         }

//         // Step 2: Create buckets where index represents frequency
//         List<Character>[] buckets = new List[s.length() + 1]; // Max frequency can be s.length()
//         for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
//             int freq = entry.getValue();
//             if (buckets[freq] == null) {
//                 buckets[freq] = new ArrayList<>();
//             }
//             buckets[freq].add(entry.getKey());
//         }

//         // Step 3: Build the result string by iterating through buckets from high to low frequency
//         StringBuilder result = new StringBuilder();
//         for (int i = s.length(); i > 0; i--) { // Highest frequency first
//             if (buckets[i] != null) {
//                 for (char c : buckets[i]) {
//                     result.append(String.valueOf(c).repeat(i)); // Append char 'i' times
//                 }
//             }
//         }

//         return result.toString();
//     }

//     public static void main(String[] args) {
//         Solution1 solution = new Solution1();
        
//         // Test cases
//         String s1 = "tree";
//         System.out.println(solution.frequencySort(s1)); // Output: "eetr" or "eert"

//         String s2 = "cccaaa";
//         System.out.println(solution.frequencySort(s2)); // Output: "aaaccc" or "cccaaa"

//         String s3 = "Aabb";
//         System.out.println(solution.frequencySort(s3)); // Output: "bbAa" or "bbaA"
//     }
// }
