class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        Set<Integer> st = new HashSet<>();
        for (int i = 0; i < n; i++) {
            st.add(nums[i]);
        }
        for (int i = 0; i < n; i++) {
            int rev = 0;
            int temp = nums[i];
            while (temp > 0) {
                int rem = temp % 10;
                rev = rev * 10 + rem;
                temp = temp / 10;
            }

            if (!st.contains(rev))
                return nums[i];
        }
        return -1;
    }
}