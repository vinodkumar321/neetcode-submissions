class Solution {
    public boolean isPalindrome(String s) {
        String target = s.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(target);
        return checkPalindrome(target.toLowerCase());
    }

    public boolean checkPalindrome(String s){
        int len;
        len = s.length();
        boolean result = true;
        for(int i = 0; i < len/2;i++){
            if(s.charAt(i) != s.charAt(len-1-i)){
                result = false;
                break;
            }
        }
        return result;
    }
}
