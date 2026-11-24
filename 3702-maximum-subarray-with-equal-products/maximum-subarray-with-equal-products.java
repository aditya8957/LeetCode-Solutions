
class Solution {

    public int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {

            long prod = 1;
            int g = 0;
            int l = 1;

            for (int j = i; j < n; j++) {

                prod *= nums[j];

                g = gcd(g, nums[j]);
                l = lcm(l, nums[j]);

                if (prod == (long) g * l) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }

            }
        }

        return maxLen;
    }
}
