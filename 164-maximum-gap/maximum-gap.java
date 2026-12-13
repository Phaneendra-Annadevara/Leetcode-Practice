class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        int diff = 0;
        if(nums.length<2){
            return diff;
        }
        for(int i=0;i<nums.length-1;i++){
            int d = nums[i+1]-nums[i];
            if(d>diff){
                diff = d;
            }
        }
        return diff;
    }
}