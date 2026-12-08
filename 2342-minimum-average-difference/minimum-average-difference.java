class Solution {
    public int minimumAverageDifference(int[] nums) {
        int arr[] = new int[nums.length];
       long total = 0;
        for(int ele:nums){
            total += ele;
        }
        long s1 = 0;

        for(int i=0;i<nums.length;i++){
            s1 += nums[i];
            long s2 = total-s1;
            int n1 = i+1;
            int n2 = nums.length-i-1;
            if(n2 != 0){
                arr[i] = (int)Math.abs(s1/n1 - s2/n2);
            } else {
                arr[i] = (int)Math.abs(s1/n1);
            }
        }
        int min = arr[0];
        int minIdx = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
                minIdx = i;
            }
        }
        return minIdx;
    }
    public int sum(int nums[], int sidx, int eidx){
        int tot = 0;
        for(int i=sidx;i<=eidx;i++){
            tot += nums[i];
        }
        return tot;
    }
}