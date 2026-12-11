class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            // Primary diagonal element
            totalSum += mat[i][i];

            // Secondary diagonal element (avoid double-counting the center)
            if (i != n - 1 - i) {
                totalSum += mat[i][n - 1 - i];
            }
        }

        return totalSum;
    }
}