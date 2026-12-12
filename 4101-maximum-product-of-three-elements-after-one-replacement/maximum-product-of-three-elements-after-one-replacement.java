class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(int i = 0; i<n; i++){
            if(nums[i]<0){
                nums[i] *= -1;
            }
        }

        for(int i=0; i<n; i++){
            if(max1<nums[i]){
                max2 = max1;
                max1 = nums[i];
            }
            else if(max2<nums[i]){
                max2 = nums[i];
            }
        }
        long ans = 1;
        ans *= max1;
        ans *= max2;
        ans *= 100000;

        return ans;
    }
}