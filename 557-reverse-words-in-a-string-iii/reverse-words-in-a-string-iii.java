class Solution {
    public String reverseWords(String s) {
        
        StringBuilder res = new StringBuilder();
        List<Integer> spaces = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch==' '){
                spaces.add(i);
            }
        }
        int idx = 0;
        for(int i=0;i<spaces.size();i++){
            res.append(reverse(s.substring(idx,spaces.get(i))));
            res.append(" ");
            idx = spaces.get(i)+1;
        }
        res.append(reverse(s.substring(idx,s.length())));
        return res.toString();
    }
    public String reverse(String s){
        String str = "";
        for(int i=s.length()-1;i>=0;i--){
            str+=(s.charAt(i));
        }
        return str;
    }
}