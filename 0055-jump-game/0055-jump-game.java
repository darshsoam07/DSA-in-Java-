public class Solution {
    public boolean canJump(int[] nums) {
        Boolean[] memo = new Boolean[nums.length];
        return dfs(nums, 0, memo);
    }

    private boolean dfs(int[] nums, int i, Boolean[] memo) {
        if (i == nums.length - 1) {
            return true;
        }
        // Return cached result if this index was already evaluated
        if (memo[i] != null) {
            return memo[i];
        }

        int end = Math.min(nums.length - 1, i + nums[i]);
        // Tip: Iterating backwards (from furthest jump) reaches the end faster
        for (int j = end; j >= i + 1; j--) {
            if (dfs(nums, j, memo)) {
                return memo[i] = true;
            }
        }

        return memo[i] = false;
    }
}
