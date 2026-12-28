// Time Complexity : O(n * amount), n is the number of coins
// Space Complexity : O(amount)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach

// I create an array where arr[j] keeps the fewest coins I need to make the amount j.
// I fill it with amount+1 to mark every amount as not possible yet, and I set arr[0] to 0 because I need no coins for it.
// I take one coin at a time and move from left to right, so I can reuse the same coin as often as I want.
// When the coin fits, I compare what I already have with using this coin (1 + arr[j - coin]) and keep the smaller one.
// At the end, if arr[amount] is still amount+1, I return -1 because I couldn't make it, otherwise I return arr[amount].

class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] arr=new int[amount+1];
        Arrays.fill(arr,amount+1);
        arr[0]=0;
        for(int i=0;i<coins.length;i++){
            for(int j=0;j<=amount;j++){
                if(coins[i]>j){
                    arr[j]=arr[j];
                }
                else{
                    arr[j]=Math.min(arr[j],1+arr[j-coins[i]]);
                }
            }
        }
        if(arr[amount]==amount+1){
            return -1;
        }
        return arr[amount];
    }
}
