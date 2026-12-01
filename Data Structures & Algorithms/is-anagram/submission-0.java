class Solution {
    public boolean isAnagram(String s, String t) {
        int slen,tlen;
        Map<Character,Integer> smap = new HashMap<>();
        Map<Character,Integer> tmap = new HashMap<>();
        slen = s.length();
        tlen = t.length();
        if(slen != tlen)
           return false;
        else{
           for(Character c : s.toCharArray()){
               if(smap.containsKey(c)){
                   smap.put(c,smap.get(c)+1);
               }else{
                    smap.put(c,1);
               }
           }
           for(Character c : t.toCharArray()){
               if(tmap.containsKey(c)){
                   tmap.put(c,tmap.get(c)+1);
               }else{
                    tmap.put(c,1);
               }
           }
          return smap.equals(tmap);
        }    

    }
}
