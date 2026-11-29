// Time Complexity :O(MN), where N is number of rows and M is number of columns
// Space Complexity : O(MN)
// Did this code successfully run on Leetcode :Yes
// Any problem you faced while coding this :

// Your code here along with comments explaining your approach
class Solution {
    public int coinChange(int[] coins, int amount) {
        int m = coins.length;
        int n = amount;
        int[][] dp = new int[m+1][n+1];
        //fill the top most columns with either integer max value or amount+1
        for(int j = 1; j <= n; j++){
            dp[0][j] = amount+1;
        }
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(coins[i-1] > j){
                    // value exactly above
                    dp[i][j] = dp[i-1][j];
                }
                else{
                    // min value from case0 and case1
                    dp[i][j] = Math.min(dp[i-1][j], 1+ dp[i][j-coins[i-1]]);
                }
            }
        }
        int res = dp[m][n];
        if(res >= amount+1){
            return -1;
        }
        return res;
    }
}