class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String pref = "";
        for(int i=0; i<n; i++){
            pref += words[i];
            if(pref.equals(s)) return true;

        }
        return false;
    }
}