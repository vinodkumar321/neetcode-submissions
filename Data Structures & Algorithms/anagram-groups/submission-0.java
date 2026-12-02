class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int len;
        Map<String,List<String>> map = new HashMap<>();
        len = strs.length;
        char[] arr = null;
        String temp = null;
        List<String> list = null;
        for(String s : strs){
            // sort it
            temp = s;
            arr = s.toCharArray();
            Arrays.sort(arr);
            s = new String(arr);
            if(map.containsKey(s)){
                map.get(s).add(temp);
            }else{
                list = new ArrayList<>();
                list.add(temp);
                map.put(s,list);
            }
        }
       List<List<String>> list2 = new ArrayList<>(map.values()); 
       return list2; 
    }
}
