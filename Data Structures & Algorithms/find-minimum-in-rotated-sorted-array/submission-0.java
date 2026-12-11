class Solution {
    public int findMin(int[] nums) {
        return findMinVal(nums,0,nums.length-1);
    }
    public int findMinVal(int[] nums,int i,int j){
        int mid;
        if(i == j || nums[i] < nums[j])
           return nums[i];
        else{
           mid = (i+j)/2;
           if(i == j-1){
              return Math.min(nums[i],nums[j]);
           }
           else if(nums[i] < nums[mid])
              return findMinVal(nums,mid+1,j);
           else
              return findMinVal(nums,i,mid);    
        }   
    }
}
