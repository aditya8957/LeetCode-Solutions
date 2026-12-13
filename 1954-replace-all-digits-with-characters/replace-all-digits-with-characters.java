class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();

        for(int i=1; i<n; i++){
            if(i%2 != 0){
                char ch = s.charAt(i-1);
                char temp = (char)(ch + (s.charAt(i)-'0'));
                sb.setCharAt(i,temp);
            }
        }
        return sb.toString();
    }
}