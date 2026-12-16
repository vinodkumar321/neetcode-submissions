class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int max,count,temp;
        max = 0;
        temp = 0;
        count = 1;
        for(int num : set){
            if(!set.contains(num - 1)){
                temp = num;
                count = 1;
                while(set.contains(temp+count)){
                    count++; 
                }
                if(max < count){
                    max = count;
                }
            }
        }
        return max;
    }
}