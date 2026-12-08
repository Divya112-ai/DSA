class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Step 1: Calculate the total sum using long to avoid overflow
        for (int num : nums) {
            totalSum += num;
        }
        
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int minIndex = 0;
        
        // Step 2: Iterate through each split point i
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            
            // Calculate left average
            long leftAvg = leftSum / (i + 1);
            
            // Calculate right average (handle division by zero at the last index)
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);
            
            // Find absolute difference
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less (<) ensures we keep the smallest index on ties
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
