/**
 * @param {number[]} nums
 * @return {number}
 */
var rob = function(nums) {
    let n=nums.length;
  let dp=new Array(n+1).fill(-1);
  function solve(idx){
       if(idx>=n) return 0;
       if(dp[idx]!==-1) return dp[idx];
       let take=nums[idx]+solve(idx+2);
       let skip=solve(idx+1);

       return dp[idx]=Math.max(take,skip);
  }  
  return solve(0);
};