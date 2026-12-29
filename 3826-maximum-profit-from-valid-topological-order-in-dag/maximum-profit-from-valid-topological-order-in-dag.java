
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: Store prerequisites using bitmasks
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        // Step 2: Initialize DP
        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        // -1 means this state has not been reached
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        // Step 3: Process every possible mask
        for (int mask = 0; mask < totalMasks; mask++) {

            // Skip unreachable states
            if (dp[mask] == -1) {
                continue;
            }

            // Current position of the next node
            int position = Integer.bitCount(mask) + 1;

            // Step 4: Try selecting every available node
            for (int i = 0; i < n; i++) {

                // Check whether node i is already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & prereq[i]) == prereq[i]) {

                    // Add node i to the processed set
                    int newMask = mask | (1 << i);

                    // Calculate new profit
                    int newProfit = dp[mask] + score[i] * position;

                    // Keep maximum profit
                    dp[newMask] = Math.max(
                        dp[newMask],
                        newProfit
                    );
                }
            }
        }

        // Step 5: Return maximum profit after processing all nodes
        return dp[totalMasks - 1];
    }
}
