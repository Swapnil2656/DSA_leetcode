class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        backtrack(0, board, ans, n);
        return ans;
    }
    void backtrack(int row, char[][] board, List<List<String>> ans, int n) {
        if (row == n) {
            List<String> list = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                list.add(new String(board[i]));
            }
            ans.add(list);
            return;
        }
        for (int col = 0; col < n; col++) {
            if (isSafe(row, col, board, n)) {
                board[row][col] = 'Q';
                backtrack(row + 1, board, ans, n);
                board[row][col] = '.';
            }
        }
    }
    boolean isSafe(int row, int col, char[][] board, int n) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
            int left = col - (row - i);
            int right = col + (row - i);
            if (left >= 0 && board[i][left] == 'Q') return false;
            if (right < n && board[i][right] == 'Q') return false;
        }
        return true;
    }
}