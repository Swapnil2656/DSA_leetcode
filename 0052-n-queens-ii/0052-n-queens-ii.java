
class Solution {

    public int solve(int r, int n, char[][] board, boolean[] col, boolean[] d1, boolean[] d2) {
        if (r == n) {
            return 1;
        }

        int count = 0;

        for (int c = 0; c < n; c++) {
            int x = r + c, y = r - c + n;

            if (col[c] || d1[x] || d2[y]) continue;

            board[r][c] = 'Q';
            col[c] = d1[x] = d2[y] = true;

            count += solve(r + 1, n, board, col, d1, d2);

            board[r][c] = '.';
            col[c] = d1[x] = d2[y] = false;
        }

        return count;
    }

    public int totalNQueens(int n) {
        char[][] board = new char[n][n];
        boolean[] col = new boolean[n];
        boolean[] d1 = new boolean[2 * n];
        boolean[] d2 = new boolean[2 * n];

        for (char[] row : board) Arrays.fill(row, '.');

        return solve(0, n, board, col, d1, d2);
    }
}
