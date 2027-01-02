class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        solve(n,"",0,0);
        return ans;
    }

    public void solve (int n,String s,int open,int close){
        if(s.length()==2*n){
            ans.add(s);
            return;
        }
            if(open<n){
               solve(n,s+"(",open+1,close);
            }
            if(open>close){
               solve(n, s+")",open,close+1);
            }   
    }
}