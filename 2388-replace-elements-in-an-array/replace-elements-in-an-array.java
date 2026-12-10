class Solution {
    final int max = 1_000_000;
    public int[] arrayChange(int[] nums, int[][] operations) {
        int[] pos = new int[max+1];
        int n = nums.length;
        for(int i=0; i<n; i++){
            pos[nums[i]] = i;
        }

        for(int[] op: operations){
            int idx = pos[op[0]];
            nums[idx] = op[1];
            pos[op[1]] = idx;
        }
        return nums;
    }
}