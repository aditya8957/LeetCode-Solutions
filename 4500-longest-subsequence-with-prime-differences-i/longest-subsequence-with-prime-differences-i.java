class Solution {
    public int longestGoodSubsequence(int[] nums) {
        double n = nums.length;
        return (int)Math.ceil(n/2.0);
    }
}