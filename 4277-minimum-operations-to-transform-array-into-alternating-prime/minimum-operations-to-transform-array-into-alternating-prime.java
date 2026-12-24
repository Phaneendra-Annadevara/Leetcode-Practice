class Solution {
    public int minOperations(int[] nums) {
        int i=0;
        int j=1;
        int cnt = 0;
        while(i<nums.length || j<nums.length){
            if(i<nums.length){
                if(!isPrime(nums[i])){
                    nums[i]++;
                    cnt++;
                }
                else{
                    i+= 2;
                }
            }
            if(j<nums.length){
                if(isPrime(nums[j])){
                    nums[j]++;
                    cnt++;
                }
                else{
                    j += 2;
                }
            }
           
        }
         return cnt;
    }
    public boolean isPrime(int n){
        if(n<=1) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
}