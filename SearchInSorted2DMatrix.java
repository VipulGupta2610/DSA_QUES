package pkg;

public class SearchInSorted2DMatrix {
    public static void main(String[] args) {

    }

    static boolean searchMatrix(int[][] matrix, int target) {
        // using binary search approach
        int m = matrix.length;
        int n = matrix[m].length;
        int row = 0;
        int col = n - 1;
        while (row < m && col < n) {
            if (matrix[row][col] == target) {
                return true;
            } else if (target > matrix[row][col]) {
                row++;
            } else {
                col--;
            }
        }
        return false;
    }
}
