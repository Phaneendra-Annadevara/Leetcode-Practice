class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<nums.length;i++){
            str.append(nums[i]);
        }
        int j = 0;
        int cnt = 0;
        while(j<str.length()){
            char ch = str.charAt(j);
            if(ch-'0'==digit){
                cnt++;
            }
            j++;
        }
        return cnt;
    }
}