class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i = 0;
        for(int j=n-1;j>=0;j--){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(ch1==ch2){
                return i;
            }
            i++;
        }
        return -1;
    }
}