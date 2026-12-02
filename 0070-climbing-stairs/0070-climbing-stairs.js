/**
 * @param {number} n
 * @return {number}
 */
var climbStairs = function(n) {
    let dp=new Array(n+1).fill(-1);
    function solve(n){
        if(n==0){
            return 1;
        }
        if(n<0) return 0;
        if(dp[n]!=-1) return dp[n]; 
        dp[n]=solve(n-1)+solve(n-2);
        return dp[n];
    }
    return solve(n);
};