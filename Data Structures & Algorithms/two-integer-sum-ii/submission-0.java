class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int len,i,j,temp;
        len = numbers.length;
        int[] result = new int[0];
        i = 0;
        j = len-1;
        temp = 0;
        while(i<j){
            temp = numbers[i]+numbers[j];
            if(temp == target){
                 result = new int[2];
                 result[0] = i+1;
                 result[1] = j+1;
                 break;
            }else if(temp > target){
                j--;
            }else{
                i++;
            }
            
        }
        return result; 
    }
}
