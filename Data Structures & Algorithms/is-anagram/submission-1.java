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
           char[] sarr = s.toCharArray();
           char[] tarr = t.toCharArray();
           Arrays.sort(sarr);
           Arrays.sort(tarr);
           String s1 = new String(sarr);
           String t1 = new String(tarr);
           if(s1.equals(t1))
             return true;
           else
             return false;  
        }    

    }
}
