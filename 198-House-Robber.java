class Solution {
    public int rob(int[] nums) {
    //   pick / not pick 
    // nums[i] + dp[i-2]
    // dp[i-1] prev maximum
    // dp[i] = max money from 0 to i max(nums[i]+dp[i-2],dp[i-1])
    // base cases = dp[0] = nums[0]
    // dp[1] = max(num[0],nums[1])

    int n = nums.length;
    if(n==1){
        return nums[0];
    }

    int[] dp = new int[n];
    dp[0] = nums[0];
    dp[1] = Math.max(nums[0],nums[1]);

    for(int i = 2 ; i < n ; i++){
        int pick = nums[i]+dp[i-2];
        int not_pick = dp[i-1];
        dp[i] = Math.max(pick,not_pick);
    }

    return dp[n-1];

    }
}