class Solution {
public:
    int longestSubarray(vector<int>& nums) {
        int n = nums.size(), ans = 1;
        vector<array<int, 3>> dp(n);
        dp[0] = {1, 1, 1};

        for (int i = 1; i < n; i++) {
            bool ok = nums[i] >= nums[i-1];

            dp[i][0] = ok ? dp[i-1][0] + 1 : 1;
            dp[i][1] = dp[i-1][0] + 1;

            dp[i][2] = 2;
            if (ok)
                dp[i][2] = max(dp[i][2], dp[i-1][2] + 1);
            if (i >= 2 && nums[i] >= nums[i-2])
                dp[i][2] = max(dp[i][2], dp[i-1][1] + 1);

            ans = max({ans, dp[i][0], dp[i][1], dp[i][2]});
        }
        return ans;
    }
};