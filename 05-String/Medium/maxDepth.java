// Optimal Code
class Solution2 {
    public int maxDepth(String s) {
        int maxDepth = 0; // To store the maximum depth
        int currentDepth = 0; // To track the current depth

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                currentDepth++; // Increase depth when '(' is found
                maxDepth = Math.max(maxDepth, currentDepth); // Update max depth if needed
            } else if (ch == ')') {
                currentDepth--; // Decrease depth when ')' is found
            }
        }
        return maxDepth;
    }

    public static void main(String[] args) {
        Solution2 sol = new Solution2();
       String s1 = "(1+(2*3)+((8)/4))+1";
       String s2 = "((1)+((2))+((((3)))))";
       String s3 = "(()(())((()())))";
     

    System.out.println("The Max Length of Depth is "+ sol.maxDepth(s1) );
    System.out.println("The Max Length of Depth is "+ sol.maxDepth(s2) );
    System.out.println("The Max Length of Depth is "+ sol.maxDepth(s3) );
    }
}

