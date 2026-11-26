class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int temp = n;
        boolean alice = true;
        int m = 10;
        while(temp>0){
            if(alice && temp>=m){
                temp = temp-m;
                m = m-1;
                alice = false;
            }
            else if(alice && temp<m) return false;
            else if(temp>=m){//bob
                temp = temp-m;
                m = m-1;
                alice = true;
            }
            else if(temp<m){
                return true;
            }
        }
        if(!alice) return true;
        return false;
    }
}