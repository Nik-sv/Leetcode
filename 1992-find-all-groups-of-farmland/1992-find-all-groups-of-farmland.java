import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean[][] visited = new boolean[m][n];

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int bottom = i;
                    int right = j;

                    // Find bottom boundary
                    while (bottom + 1 < m &&
                           land[bottom + 1][j] == 1) {
                        bottom++;
                    }

                    // Find right boundary
                    while (right + 1 < n &&
                           land[i][right + 1] == 1) {
                        right++;
                    }

                    // Mark rectangle as visited
                    for (int r = i; r <= bottom; r++) {
                        for (int c = j; c <= right; c++) {
                            visited[r][c] = true;
                        }
                    }

                    ans.add(new int[]{i, j, bottom, right});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}