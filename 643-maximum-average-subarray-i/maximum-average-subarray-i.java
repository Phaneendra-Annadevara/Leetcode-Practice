class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;
        double maxSum = 0;
        double avg = 0;
        for(int i=0;i<k;i++){
            sum += nums[i];
            maxSum = sum;
            avg = maxSum/k;
        }
        for(int i=k;i<nums.length;i++){
            sum = sum-nums[i-k];
            sum = sum+nums[i];
            maxSum = Math.max(sum,maxSum);
            avg = maxSum/k;
        }
        return avg;

    }
}