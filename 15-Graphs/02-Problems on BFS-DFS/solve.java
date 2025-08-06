
/*🔁 Workflow Recap:
1) Mark all 'O's connected to borders as # (safe and not surrounded).

2) Flip remaining 'O's to 'X' (they are truly surrounded).

3) Restore # back to O (these were safe). */
class Solution8 {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        if (rows == 0 || cols == 0) return;

        // Step 1-a: Traverse all boundary 'O's and mark them and their connected 'O's (Column-wise)
        for (int i = 0; i < rows; i++) {
            // First column
            if (board[i][0] == 'O') {  // left border
                dfs(board, i, 0);
            }
            // Last column
            if (board[i][cols - 1] == 'O') {  // right border
                dfs(board, i, cols - 1);
            }
        }

        // Step 1-b: Traverse all boundary 'O's and mark them and their connected 'O's (Row-wise)
        for (int j = 0; j < cols; j++) {
            // First row
            if (board[0][j] == 'O') {  // top border
                dfs(board, 0, j);
            }
            // Last row
            if (board[rows - 1][j] == 'O') {  // bottom border
                dfs(board, rows - 1, j);
            }
        }

        // Step 2: Traverse entire board to flip or restore
        // - Convert all 'O' to 'X' (because they are surrounded)
        // - Convert '#' back to 'O' (because they are boundary-connected and safe)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == 'O') {
                    board[i][j] = 'X'; // flip surrounded O to X
                } else if (board[i][j] == '#') {
                    board[i][j] = 'O'; // restore marked boundary O
                }
            }
        }
    }

    // DFS to mark connected 'O's starting from (row, col)
    public void dfs(char[][] board, int row, int col) {
        int rows = board.length;
        int cols = board[0].length;

         // 🔒 Base condition to stop recursion:
    // ------------------------------------
    // We return (stop DFS) if any of these is true:
    //
    // 1. row < 0              → We moved above the top border
    // 2. row >= rows          → We moved below the bottom border
    // 3. col < 0              → We moved left outside the board
    // 4. col >= cols          → We moved right outside the board
    // 5. board[row][col] != 'O' 
    //    → We only process 'O' cells.
    //      If the current cell is 'X' or already marked as visited ('#'), we skip it.
        if (row < 0 || row >= rows || col < 0 || col >= cols || board[row][col] != 'O') {
            return; //return here exits the current DFS call if its out of bounds or not 'O'
        }

        board[row][col] = '#';  // temporarily mark visited 'O' from boundary

        // 4 directions: up, right, down, left

     // 🔄 Recursively call DFS in all 4 directions to find other connected 'O's:
    // ------------------------------------------------------------------------
    // Up:    row - 1
    // Down:  row + 1
    // Left:  col - 1
    // Right: col + 1
        dfs(board, row - 1, col); // up
        dfs(board, row + 1, col); // down
        dfs(board, row, col - 1); // left
        dfs(board, row, col + 1); // right
    }
}
