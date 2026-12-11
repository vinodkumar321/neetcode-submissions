class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len,countZero,product;
        len = nums.length;
        countZero = 0;
        product = 1;
        int[] result = new int[len];
        for(int num : nums){
            if(num == 0){
                countZero++;
            }else{
                product *= num;
            }
        }
        if(countZero > 1){
           return result; 
        }else{
            if(countZero == 1){
               for(int i=0;i<len;i++){
                    if(nums[i] == 0)
                        result[i] = product;
                    else
                        result[i] = 0;    
                }
            }else{
                for(int i=0;i<len;i++){
                    result[i] = product/nums[i];
                }
            }
        }
        return result;
    }
}  
