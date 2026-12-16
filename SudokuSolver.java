package pkg;

public class SudokuSolver {
    public static void main(String[] args) {

    }

    static void solveSudoku(char[][] board) {

    }

    static boolean isSafe(char[][] board, int r, int c , int n ) {
        for (int i = 0; i < board.length; i++) {
            if (board[i][c]==n){
                return false;
            }
        }
        for (int i = 0; i < board[0].length; i++) {
            if (board[r][i]==n){
                return false;
            }
        }
    }

}
