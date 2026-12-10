class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer> map = new HashMap<>();
       for(int i=0;i<nums.length;i++){
          map.put(nums[i],i);  
       } 
       for( var op: operations){
          nums[map.get(op[0])] = op[1];
          map.put(op[1],map.get(op[0]));
       }
       return nums;
    }
}













//   for(var oper:operations)
//        {
//         nums[has.get(oper[0])]=oper[1];
//         has.put(oper[1],has.get(oper[0]));
//        }
//        return nums;