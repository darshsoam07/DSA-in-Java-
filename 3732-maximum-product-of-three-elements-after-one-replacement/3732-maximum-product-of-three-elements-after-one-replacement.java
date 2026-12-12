class Solution {
    public long maxProduct(int[] nums) {

        for(int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]);
        }

        int first = 0;
        int second = 0;

        for (int num : nums) {
            if (num >= first) {
                second = first;
                first = num;
            }
            else if (num > second) {
                second = num;
            }
        }

        long answer = (long) first * second;
        answer = answer * 100000;

        return answer;
    }
}