
class Solution {

    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: Store prerequisites
        int[] pre = new int[n];

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            pre[v] |= (1 << u);
        }

        // Step 2: Create DP array
        int total = 1 << n;

        int[] dp = new int[total];

        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Step 3: Explore all subsets
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next position
            int position = Integer.bitCount(mask) + 1;

            // Step 4: Try selecting every node
            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check dependencies
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int newProfit =
                        dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        newProfit
                    );
                }
            }
        }

        // Step 5: Return maximum profit
        return dp[total - 1];
    }
}
