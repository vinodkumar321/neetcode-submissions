class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean result = false;
        Set<Integer> set = new HashSet<>();
        if(nums.length>0){
            for(int num : nums){
                if(set.contains(num)){
                    result = true;
                    break;
                }
                set.add(num);
            }
        }
        return result;
    }
}