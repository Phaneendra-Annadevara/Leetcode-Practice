class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch-'0'>=0 && ch-'0'<=9){
                if(!set.contains(ch-'0')){
                    set.add(ch-'0');
                }
            }
        }
        List<Integer> list = new ArrayList<>(set);
        if(list.size()>1){
            Collections.sort(list);
            return list.get(list.size()-2);
        }
        return -1;
    }
}