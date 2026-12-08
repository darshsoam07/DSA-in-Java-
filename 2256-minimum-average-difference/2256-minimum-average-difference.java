class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate the total sum of the array
        long totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        // Step 2: Initialize left and right sums
        long leftSum = 0;
        long rightSum = 0;

        int minimumDifference = Integer.MAX_VALUE;
        int resultIndex = -1;

        // Step 3: Traverse the array
        for (int i = 0; i < n; i++) {

            // Add current element to the left sum
            leftSum += nums[i];

            // Calculate the right sum
            rightSum = totalSum - leftSum;

            // Number of elements on the left and right
            int leftCount = i + 1;
            int rightCount = n - leftCount;

            // Calculate left average
            long leftAverage = leftSum / leftCount;

            // Calculate right average
            // If no elements are on the right, average is 0
            long rightAverage = (rightCount == 0)
                                ? 0
                                : rightSum / rightCount;
            int currentDifference = (int) Math.abs(leftAverage - rightAverage);

            if (currentDifference < minimumDifference) {

                minimumDifference = currentDifference;
                resultIndex = i;
            }
        }

        return resultIndex;
    }
}