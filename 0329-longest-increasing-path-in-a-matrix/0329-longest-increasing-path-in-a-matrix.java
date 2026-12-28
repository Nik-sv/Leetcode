
class Solution {

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    int[][] dp;

    public int longestIncreasingPath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        dp = new int[m][n];

        int ans = 0;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                ans = Math.max(
                    ans,
                    dfs(matrix, i, j)
                );
            }
        }

        return ans;
    }

    private int dfs(int[][] matrix, int r, int c) {

        // Already calculated
        if (dp[r][c] != 0) {
            return dp[r][c];
        }

        int best = 1;

        for (int[] d : directions) {

            int nr = r + d[0];
            int nc = c + d[1];

            if (nr >= 0 &&
                nc >= 0 &&
                nr < matrix.length &&
                nc < matrix[0].length &&
                matrix[nr][nc] > matrix[r][c]) {

                best = Math.max(
                    best,
                    1 + dfs(matrix, nr, nc)
                );
            }
        }

        return dp[r][c] = best;
    }
}
