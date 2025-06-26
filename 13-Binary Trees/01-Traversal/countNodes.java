class Solution1 {
    static int countNodes(int i) {
        int maxNodes = (int) Math.pow(2, i - 1);

        // System.out.println("The maximum number of nodes are "+ maxNodes);
        return maxNodes;
    }
    public static void main(String[] args) {
        Solution1 sol = new Solution1();
        System.out.println("The maximum number of nodes are "+ sol.countNodes(5));
        System.out.println("The maximum number of nodes are "+ sol.countNodes(1));

    }
}