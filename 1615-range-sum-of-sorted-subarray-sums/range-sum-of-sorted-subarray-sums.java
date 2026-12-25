class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int sum = 0;
            for(int j=i;j<nums.length;j++){
                sum += nums[j];
                list.add(sum);
            }
        }
        Collections.sort(list);
        long ans = 0;
        while(left<=right){
            ans+= list.get(left-1);
            left++;
        }
        
        return (int)(ans%1000000007);
    }
}