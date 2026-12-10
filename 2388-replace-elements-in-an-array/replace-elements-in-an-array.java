class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int n = nums.length;
        int m = operations.length;

        for(int i=0; i<n; i++){
            mp.put(nums[i], i);
        }


        for(int i=0; i<m; i++){
            if(mp.containsKey(operations[i][0])){
                int idx = (int)mp.get(operations[i][0]);
                mp.put(operations[i][1],idx);
                nums[idx] = operations[i][1];
            }
        }
        return nums;
    }
}