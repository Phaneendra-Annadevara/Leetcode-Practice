class Solution {
    public boolean isPalindrome(String s) {
        String str ="";
        char arr[] = s.toCharArray();
        for(int i=0;i<arr.length;i++){
            char ch = arr[i];
            if(ch>='a'&&ch<='z' || ch>='A'&&ch<='Z' || ch>='0'&& ch<='9'){
                str = str+ arr[i];
            }
        }
        str = str.toLowerCase();
        return Pal(str,0,str.length()-1);

    }
    public boolean Pal(String s,int l, int r){
        if(l>r) return true;
        if(s.charAt(l)!=s.charAt(r)){
            return false;
        }
        else{
            return Pal(s,l+1,r-1);
        }
    }
}