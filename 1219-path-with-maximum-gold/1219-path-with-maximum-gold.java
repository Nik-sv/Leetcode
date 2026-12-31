class Solution {

    int maxGold = 0;

    public int getMaximumGold(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] > 0) {
                    dfs(grid, i, j, 0);
                }
            }
        }

        return maxGold;
    }

    void dfs(int[][] grid, int i, int j, int sum) {

        if (i < 0 || j < 0 ||
            i >= grid.length || j >= grid[0].length ||
            grid[i][j] == 0) {
            return;
        }

        int gold = grid[i][j];

        grid[i][j] = 0;

        sum += gold;

        maxGold = Math.max(maxGold, sum);

        dfs(grid, i + 1, j, sum);
        dfs(grid, i - 1, j, sum);
        dfs(grid, i, j + 1, sum);
        dfs(grid, i, j - 1, sum);

        grid[i][j] = gold;
    }
}