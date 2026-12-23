class Solution {
    public int trap(int[] height) {
        int len,prefix_max,suffix_max,temp;
        len = height.length;
        prefix_max = 0;
        suffix_max = 0;
        int[] prefix = new int[len];
        int[] suffix = new int[len];
        prefix[0] = 0;
        for(int i = 1; i<len; i++){
             temp = height[i-1];
             if(temp > prefix_max){
                prefix_max = temp;
             }
             prefix[i] = prefix_max;
        }
        suffix[len-1] = 0;
        for(int i = len-2; i>=0; i--){
             temp = height[i+1];
             if(temp > suffix_max){
                suffix_max = temp;
             }
             suffix[i] = suffix_max; 
        }
        temp = 0;
        for(int i = 0; i < len; i++){
            if(Math.min(suffix[i],prefix[i])-height[i] > 0){
                temp += Math.min(suffix[i],prefix[i])-height[i];
            }
        }
        return temp;
    }
}
