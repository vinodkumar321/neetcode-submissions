class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int len;
        len = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        Map<Integer,Integer> sortedMap = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        sortedMap = map.entrySet().stream().sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed()).collect(Collectors.toMap(
                            Map.Entry::getKey,
                            Map.Entry::getValue,
                            (a,b) -> a,
                            LinkedHashMap::new
                        ));
        //System.out.println(sortedMap);
        Set<Integer> set = sortedMap.keySet();
        int[] arr = new int[k];
        int i = 0;
        for(int j : set){
            if(i < k)
                arr[i++] = j;
        }
        return arr;                
    }
}
