class Solution {
    public int countPrimes(int n) {
        int cnt = 0;
        if(n<=1) return 0;
        boolean isPrime[] = new boolean[n];
        Arrays.fill(isPrime,true);
        for(int i=2;i*i<n;i++){
            if(isPrime[i]==true){
                for(int j=i*i;j<n;j+=i){
                    isPrime[j] = false;
                }
            }
        }
        for(int i=2;i<n;i++){
            if(isPrime[i]==true){
                cnt++;
            }
        }
        return cnt;
    }
}