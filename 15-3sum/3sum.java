class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<n-2; i++){
            int j = i+1;
            int k = n-1;

            while(j < k){
                if(nums[i] + nums[j] + nums[k] == 0){
                    List<Integer>  tmp = new ArrayList<>();
                    tmp.add(nums[i]);
                    tmp.add(nums[j]);
                    tmp.add(nums[k]);
                    ans.add(tmp);
                    j++;
                    k--;
                    while(j < n-1 && nums[j-1] == nums[j]) j++;
                    while(k > j && nums[k+1] == nums[k]) k--;
                }else if (nums[i] + nums[j] + nums[k] < 0){
                    j++;
                }else{
                    k--;
                }                
            }
            while(i < n-2 && nums[i] == nums[i+1]) i++;
        }
        return ans;
    }
}