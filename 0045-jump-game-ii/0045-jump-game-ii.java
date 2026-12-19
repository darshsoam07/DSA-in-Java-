public class Solution {
    public int jump(int[] nums) {
        if (nums.length <= 1) {
            return 0;
        }

        int jumps = 0;
        int currentEnd = 0; // End of the range covered by the current number of jumps
        int farthest = 0;   // Furthest index reachable across the current range

        // Stop at nums.length - 2 because we don't need a jump once we reach the last index
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            // Reached the end of the current jump's window; commit to the next jump
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;

                // Early exit if the end is already within the new range
                if (currentEnd >= nums.length - 1) {
                    break;
                }
            }
        }

        return jumps;
    }
}
