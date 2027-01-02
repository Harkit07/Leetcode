class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int startRow = 0;
        int endRow = matrix.length - 1;
        int si = -1;
        while (startRow <= endRow) {
            int mid = startRow + (endRow - startRow) / 2;
            if (matrix[mid][0] <= target &&
                matrix[mid][matrix[0].length - 1] >= target) {
                si = mid;
                break;
            } else if (matrix[mid][0] > target) {
                endRow = mid - 1;
            } else {
                startRow = mid + 1;
            }
        }
        if (si == -1) {
            return false;
        }
    // Binary search inside the selected row
        int startCol = 0;
        int endCol = matrix[0].length - 1;
        while (startCol <= endCol) {
            int mid = startCol + (endCol - startCol) / 2;
            if (matrix[si][mid] == target) {
                return true;
            } else if (matrix[si][mid] < target) {
                startCol = mid + 1;
            } else {
                endCol = mid - 1;
            }
        }
        return false;
        }
}