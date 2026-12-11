class Solution {
    public void rotate(int[] nums, int k) {
        int len,tmp;
        tmp = 0;
        len = nums.length;
        k = k%len;
        k = len-k;
        for(int i = 0; i < len; i++){
            if(i < k-1-i){
                tmp = nums[i];
                nums[i] = nums[k-1-i];
                nums[k-1-i] = tmp;
            }else if(i >= k && i < len-1+k-i){
                tmp = nums[i];
                nums[i] = nums[len-1+k-i];
                nums[len-1+k-i] = tmp;
            }
        }
        for(int i = 0; i<len; i++){
            if(i < len-1-i){
                tmp = nums[i];
                nums[i] = nums[len-1-i];
                nums[len-1-i] = tmp;
            }
        }
    }
}