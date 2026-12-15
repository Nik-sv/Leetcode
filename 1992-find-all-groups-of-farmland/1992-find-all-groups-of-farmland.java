import java.util.*;

class Solution {

    int maxRow, maxCol;

    void dfs(int[][] land, int r, int c) {

        int m = land.length;
        int n = land[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n ||
            land[r][c] != 1) {
            return;
        }

        land[r][c] = 0;

        maxRow = Math.max(maxRow, r);
        maxCol = Math.max(maxCol, c);

        dfs(land, r + 1, c);
        dfs(land, r - 1, c);
        dfs(land, r, c + 1);
        dfs(land, r, c - 1);
    }

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    maxRow = i;
                    maxCol = j;

                    dfs(land, i, j);

                    ans.add(new int[]{
                        i, j, maxRow, maxCol
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}