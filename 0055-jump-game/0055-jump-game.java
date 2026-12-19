public class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        
        for (int i = 0; i < nums.length; i++) {
            // If current index is unreachable, we cannot proceed
            if (i > maxReach) {
                return false;
            }
            // Update the furthest index reachable so far
            maxReach = Math.max(maxReach, i + nums[i]);
            
            // Early exit if we can already reach the end
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        
        return true;
    }
}
