class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] dp = new int[n][m];
        int res = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int max = longlength(matrix, i, j, dp);
                if (res < max) res = max;
            }
        }
        return res;
    }
    public int longlength(int[][] matrix, int i, int j, int[][] dp) {
        int n = matrix.length;
        int m = matrix[0].length;
        if (dp[i][j] != 0) {
            return dp[i][j];
        }
        int maxLen = 1;
        if (i > 0 && matrix[i - 1][j] > matrix[i][j]) {
            maxLen = Math.max(maxLen, 1 + longlength(matrix, i - 1, j, dp));
        }
        if (i < n - 1 && matrix[i + 1][j] > matrix[i][j]) {
            maxLen = Math.max(maxLen, 1 + longlength(matrix, i + 1, j, dp));
        }
        if (j > 0 && matrix[i][j - 1] > matrix[i][j]) {
            maxLen = Math.max(maxLen, 1 + longlength(matrix, i, j - 1, dp));
        }
        if (j < m - 1 && matrix[i][j + 1] > matrix[i][j]) {
            maxLen = Math.max(maxLen, 1 + longlength(matrix, i, j + 1, dp));
        }
        dp[i][j] = maxLen;
        return maxLen;
    }
}

