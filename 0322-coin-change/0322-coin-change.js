/**
 * @param {number[]} coins
 * @param {number} amount
 * @return {number}
 */
var coinChange = function(coins, amount) {
    let n=coins.length;
     let dp = Array.from(
        { length: n },
        () => new Array(amount + 1).fill(-1)
    );

    function solve(amt,idx){
        if (amt === 0) return 0;
        if (amt < 0 || idx < 0) return Infinity;
        
        if(dp[idx][amt]!=-1) return dp[idx][amt];
        let nt = solve(amt, idx - 1);

        let take = 1 + solve(amt - coins[idx], idx);

        return dp[idx][amt]=Math.min(nt, take);
    }
    let ans =solve(amount,n-1);
    return ans===Infinity?-1:ans;
};