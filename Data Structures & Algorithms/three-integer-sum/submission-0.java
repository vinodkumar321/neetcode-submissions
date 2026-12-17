class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> setList = null;
        List<List<Integer>> list = null;
        Arrays.sort(nums);
        int len,target;
        len = nums.length;
        target = 0;
        int[] result = null;
        setList = twoSum(nums);
        list = new ArrayList<>(setList);
        return list;
    }

public Set<List<Integer>> twoSum(int[] numbers) {
        Set<List<Integer>> setList = new HashSet<>();
        List<Integer> list = null;
        int len,i,j,k,var;
        len = numbers.length;
        i = 0;
        j = len-1;
        var = 0;
      //  System.out.println("nums : "+Arrays.toString(numbers));
        for(k = 0; k <= len-3; k++){
            i = k+1;
            j = len-1;
            while(i<j){
            var = numbers[i]+numbers[j]+numbers[k];
       //     System.out.println("var : "+var+", num[i] : "+numbers[i]
      //      +" , num[j] : "+numbers[j]+" , num[k] : "+numbers[k]);
            if(var == 0){
                 list = new ArrayList<>();
                 list.add(numbers[k]);
                 list.add(numbers[i]);
                 list.add(numbers[j]);
           //      System.out.println("list : "+list);
                 if(!setList.contains(list)){
                    setList.add(list);
                 }
                 i++;
                 j--;
            }else if(var > 0){
                j--;
            }else{
                i++;
            } 
          }
        }
     //   System.out.println("set List : "+setList);
        return setList; 
    }
}
