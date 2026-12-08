class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pref = new long[n];
        long[] suf = new long[n];
        int idx  = 0;
        pref[0] = nums[0];
        suf[n-1] = nums[n-1];
        for(int i=1; i<n; i++){
            pref[i] = pref[i-1] + nums[i];
        }
        for(int i=n-2; i>=0; i--){
            suf[i] = suf[i+1] + nums[i];
        }
        long ans = Long.MAX_VALUE;
        for(int i=0; i<n-1; i++){
            long temp = Math.abs((pref[i]/(i+1))-(suf[i+1]/(n-i-1)));
            if(temp<ans){
                ans = temp;
                idx = i;
            }
        }
        long temp = pref[n-1] / n;

        if(temp < ans){
            idx = n-1;
        }
        return idx;
    }
}