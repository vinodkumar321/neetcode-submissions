class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        int remaining,num,result0,result1;
        remaining = 0;
        num = 0;
        for(int i : nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        Set<Integer> set = map.keySet();
        for(int i : set){
            num = i;
            remaining = target - i;
            if(set.contains(remaining)){
               if(remaining == i){
                   if(map.get(i) > 1)
                       break;
               }else{
                  break;
               }     
            }
        }
        result0 = -1;
        result1 = -1;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == num || nums[i] == remaining){
                if(result0 == -1)
                     result0 = i;
                else
                     result1 = i;     
            }
        }
       int[] arr = new int[2];
       arr[0] = result0;
       arr[1] = result1;
       return arr; 
    }
}
