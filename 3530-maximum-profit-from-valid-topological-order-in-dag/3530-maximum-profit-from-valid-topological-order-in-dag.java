class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] e : edges) {
            int a = e[0], b = e[1];
            need[b] |= (1 << a);
        }
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (need[i] & mask) == need[i]) {
                    int nmask = mask | (1 << i);
                    dp[nmask] = Math.max(dp[nmask], dp[mask] + score[i] * pos);
                }
            }
        }
        return dp[(1 << n) - 1];
    }
}