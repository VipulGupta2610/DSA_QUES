package pkg;

public class SudokuSolver {
    public static void main(String[] args) {

    }

    static void solveSudoku(char[][] board) {

    }

    static boolean solve(char[][] board) {
        boolean emptySlot = false;
        int r = -1;
        int c = -1;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (!board[i][j]) {
                    r = i;
                    c = j;
                }
            }
        }
        for (int i = 0; i <=9; i++) {
            if (isSafe(board, r, c, i)){
                
            }
        }
    }

    static boolean isSafe(char[][] board, int r, int c, int n) {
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
        int sqrt = (int) (Math.sqrt(board.length));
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
