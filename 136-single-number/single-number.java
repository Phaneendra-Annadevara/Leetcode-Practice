class Solution {
    public int singleNumber(int[] nums) {
        HashSet<Integer> map = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!map.contains(nums[i])){
                map.add(nums[i]);
            }
            else{
                map.remove(nums[i]);
            }
        }
        for(int num:map){
            return num;
        }
        return -1;
    }
}