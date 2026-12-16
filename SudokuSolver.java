
package pkg;

public class SudokuSolver {

    public static void main(String[] args) {
        char[][] board = {
                { '5', '3', '.', '.', '7', '.', '.', '.', '.' },
                { '6', '.', '.', '1', '9', '5', '.', '.', '.' },
                { '.', '9', '8', '.', '.', '.', '.', '6', '.' },
                { '8', '.', '.', '.', '6', '.', '.', '3' },
                { '4', '.', '.', '8', '.', '3', '.', '.', '1' },
                { '7', '.', '.', '.', '2', '.', '.', '.', '6' },
                { '.', '6', '.', '.', '.', '.', '2', '8', '.' },
                { '.', '.', '.', '4', '1', '9', '.', '.', '5' },
                { '.', '.', '.', '.', '8', '.', '.', '7', '9' }
        };
        solveSudoku(board);
    
    }

    static void solveSudoku(char[][] board) {
        solve(board);
    }

    static boolean solve(char[][] board) {
        int r = -1;
        int c = -1;
        boolean found = false;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == '.') {
                    r = i;
                    c = j;
                    found = true;
                    break;
                }
            }
            if (found) {
                break;
            }
        }
        if (!found) {
            return true;
        }
        for (char num = '1'; num <= '9'; num++) {
            if (isSafe(board, r, c, num)) {
                board[r][c] = num;
                if (solve(board)) {
                    return true;
                }
                board[r][c] = '.';
            }
        }
        return false;
    }

    static boolean isSafe(char[][] board, int r, int c, char n) {
        for (int i = 0; i < board.length; i++) {
            if (board[i][c] == n) {
                return false;
            }
        }
        for (int i = 0; i < board[0].length; i++) {
            if (board[r][i] == n) {
                return false;
            }
        }
        int sqrt = (int) Math.sqrt(board.length);
        int rowStart = r - r % sqrt;
        int colStart = c - c % sqrt;
        for (int i = rowStart; i < rowStart + sqrt; i++) {
            for (int j = colStart; j < colStart + sqrt; j++) {
                if (board[i][j] == n) {
                    return false;
                }
            }
        }
        return true;
    }
}
