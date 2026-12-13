class Solution {
    public String replaceDigits(String s) {
        char c = 'a';
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                sb.append(ch);
            }
            else if(Character.isDigit(ch)){
                ch = (char)(s.charAt(i-1)+(ch-'0'));
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}