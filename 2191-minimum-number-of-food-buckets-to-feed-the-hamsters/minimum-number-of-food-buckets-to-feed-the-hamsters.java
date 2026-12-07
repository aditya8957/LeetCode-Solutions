class Solution {
    public int minimumBuckets(String hamsters) {
        StringBuilder sb = new StringBuilder(hamsters);
        int n = sb.length();
        int ans = 0;
        boolean flag = false;
        for(int i=0; i<n; i++){
            char ch = sb.charAt(i);
            if(ch == 'H') flag = true;
            if(i<n-1 && i == 0 && ch == 'H'){
                if(sb.charAt(i+1) == 'H') return -1;
                if(sb.charAt(i+1) == '.'){
                    sb.setCharAt(i + 1, 'B');
                    ans++;
                }
            }
            else if(i>0 && i == n-1 && ch == 'H'){
                if(sb.charAt(i-1) == 'H') return -1;
                if(sb.charAt(i-1) == '.'){
                    sb.setCharAt(i - 1, 'B');
                    ans++;
                }
            }
            else{
                if(i>0 && i<n-1 && ch == 'H'){
                     if(sb.charAt(i-1)=='H' && sb.charAt(i+1) == 'H') return -1;
                    if(sb.charAt(i-1)=='.' && sb.charAt(i+1) == '.'){
                        ans++;
                        sb.setCharAt(i + 1, 'B');
                    }
                    else if(sb.charAt(i-1)=='.' && sb.charAt(i+1) == 'H'){
                        ans++;
                        sb.setCharAt(i - 1, 'B');
                    }
                    else if(sb.charAt(i-1)=='H' && sb.charAt(i+1) == '.'){
                        ans++;
                        sb.setCharAt(i + 1, 'B');
                    }
                }
            }
        }
        if(flag && ans == 0) return -1;
        return ans;
    }
}