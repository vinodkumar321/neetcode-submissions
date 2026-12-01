class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        boolean result = false;
        if(nums.length > 0){
            for(int k : nums){
                if(map.containsKey(k)){
                    result = true;
                    break;
                }
                map.put(k,1);
            }
        }
        return result;
    }
}