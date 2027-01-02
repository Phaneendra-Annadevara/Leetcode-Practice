class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> letterCasePermutation(String s) {
        solve(s,0,"");
        return ans;
    }
    public void solve(String s, int idx, String temp){
        if(idx==s.length()){
            ans.add(temp);
            return;
        }
        char ch = s.charAt(idx);
        
        if(Character.isLetter(ch)){
            solve(s,idx+1,temp+Character.toUpperCase(ch));
            solve(s,idx+1,temp+Character.toLowerCase(ch));
        }
        else{
            solve(s,idx+1,temp+ch);
        }
    }
}