class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[128];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int cnt = 0;

        for(int i=0;i<128;i++){
            if(freq[i]>0){
                cnt++;
            }
        }
        int d = cnt-k;
        if(d<=0) return 0;
        int del = 0;
        for(int i=0;i<128 && d>0;i++){
            if(freq[i]>0){
                del+= freq[i];
                d--;
            }
        }
        return del;
    }
    
}