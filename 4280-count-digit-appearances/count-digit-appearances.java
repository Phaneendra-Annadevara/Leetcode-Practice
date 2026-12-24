class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int cnt = 0;
        for(int i=0;i<nums.length;i++){
            int n = nums[i];

            while(n>0){
                int ld = n%10;
                if(ld==digit){
                    cnt++;
                }
                n /= 10;
            }
        }
        return cnt;
    }
}