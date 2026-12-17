class Solution {
    public int maxArea(int[] heights) {
        int max,i,j,temp;
        max = 0;
        i = 0;
        temp = 0;
        j = heights.length-1;
        while(i<j){
            temp = Math.min(heights[i],heights[j])*(j-i);
            if(max < temp){
                max = temp;
            }
            if(heights[i]>heights[j]){
                j--;
            }else{
                i++;
            }
        }
        return max;
    }
}
