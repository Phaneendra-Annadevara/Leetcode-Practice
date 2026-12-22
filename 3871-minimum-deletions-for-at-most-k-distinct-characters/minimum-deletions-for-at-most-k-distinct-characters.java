class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[128];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int cnt = 0;
        for(int i=0;i<128;i++){
            if(freq[i]>0){
                cnt++;
            }
        }

        int dist = cnt-k;
        if(dist<=0) return 0;

        int deletions = 0;
        for(int i=0;i<128 && dist>0;i++){
            if(freq[i]>0){
                deletions+= freq[i];
                dist--;
            }
        }
        return deletions;
    }
}