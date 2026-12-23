package pkg;

public class SearchInSorted2DMatrix {
    public static void main(String[] args) {
        int[][] matrix = new int[][] { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 },
                { 10, 13, 14, 17, 24 }, { 18, 21, 23, 26, 30 } };
        int target = 5;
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
