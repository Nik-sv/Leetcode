
class Solution {

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    public int longestIncreasingPath(int[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;

        int[][] outdegree = new int[m][n];

        Queue<int[]> queue = new LinkedList<>();

        // Step 1: Calculate outdegree
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                for (int[] d : directions) {

                    int nr = i + d[0];
                    int nc = j + d[1];

                    if (nr >= 0 &&
                        nc >= 0 &&
                        nr < m &&
                        nc < n &&
                        matrix[nr][nc] > matrix[i][j]) {

                        outdegree[i][j]++;
                    }
                }

                // Local maximum
                if (outdegree[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }

        // Step 2: Process level by level
        int ans = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            ans++;

            for (int k = 0; k < size; k++) {

                int[] cell = queue.poll();

                int r = cell[0];
                int c = cell[1];

                // Visit smaller neighbors
                for (int[] d : directions) {

                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 &&
                        nc >= 0 &&
                        nr < m &&
                        nc < n &&
                        matrix[nr][nc] < matrix[r][c]) {

                        outdegree[nr][nc]--;

                        if (outdegree[nr][nc] == 0) {
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
        }

        return ans;
    }
}
