class Solution {
    public boolean isPal(String s){
        int n = s.length();

        int l = 0;
        int r = n-1;

        while(l<r){
            if(s.charAt(l) == s.charAt(r)){
                l++;
                r--;
            }
            else{
                return false;
            }
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int n = s.length();

        int l = 0;
        int r = n-1;

        while(l<r){
            if(s.charAt(l) == s.charAt(r)){
                l++;
                r--;
            }
            else{
                if(!isPal(s.substring(l+1,r+1)) && !isPal(s.substring(l,r))) return false;
                else return true;
            }
        }
        return true;
    }
}