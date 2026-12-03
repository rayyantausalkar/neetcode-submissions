class Solution {
    private Map<Integer,Integer> dp;

    public int coinChange(int[] coins, int amount) {
        dp = new HashMap<>();
        int maxCoins = dfs(coins, amount);
        return (maxCoins >= 1e9) ? -1 : maxCoins;
    }

    private int dfs(int[] coins, int amount) {
        if (amount == 0) return 0;
        if (dp.containsKey(amount)) return dp.get(amount);
        int res = Integer.MAX_VALUE;
        for (int coin: coins) {
            if (amount - coin >= 0) {
                int result =  dfs(coins, amount - coin);
                if (result != Integer.MAX_VALUE) {
                    res = Math.min(res, 1 + result);
                }
            }
        }
        dp.put(amount, res);
        return res;
    }
}