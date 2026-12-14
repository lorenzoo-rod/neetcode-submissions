class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] DP = new int[amount + 1];

        DP[0] = 0;

        for (int i = 1; i < amount + 1; i++) {
            int minVal = 10001;
            for (int coin : coins) {
                int numCoins = 1;
                int leftover = i - coin;
                
                if (leftover >= 0) {
                    numCoins += DP[leftover];
                } else {
                    numCoins = 10001;
                }

                minVal = Math.min(minVal, numCoins);
            }

            DP[i] = minVal;
        }

        return DP[amount] >= 10001 ? -1 : DP[amount];
    }
}
