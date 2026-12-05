class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
       
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!stack.isEmpty()){
                char top = stack.peek();
                if(Math.abs(ch-top)==1 || Math.abs(ch-top)==25){
                    stack.pop();
                    continue;
                } else{
                   stack.push(ch);
                }  
            }
            else{
                stack.push(ch);
            }
            
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            char c = stack.pop();
            sb.append(c);
        }
        return sb.reverse().toString();
    }
}