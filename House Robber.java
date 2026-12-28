// Time Complexity : O(n), where n is the number of houses
// Space Complexity : O(n)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach

// If there is only one house, I just rob it and return its money.
// I create an array where arr[i] keeps the most money I can rob from house i to the last house.
// I start from the end: for the last house I take its money, and for the second last I keep the bigger of the last two.
// Moving backwards, at each house I either skip it (arr[i+1]) or rob it and jump over the next one (nums[i] + arr[i+2]).
// I keep the bigger of the two, so arr[0] gives me the most I can rob from all the houses.

class Solution {
    public int rob(int[] nums){
        if(nums.length==1)return nums[0];
        int[] arr=new int[nums.length];
        arr[nums.length-1]=nums[nums.length-1];
        arr[nums.length-2]=Math.max(nums[nums.length-2],arr[nums.length-1]);
        for(int i=nums.length-3;i>=0;i--){
            arr[i]=Math.max(arr[i+1],nums[i]+arr[i+2]);
        }
        return arr[0];
    }
}
