import java.util.*;

class BruteForce026 {
    public int coinChange(int[] coins, int amount) {
        int answer = minimumCoins(coins, amount);
        return answer >= 1_000_000 ? -1 : answer;
    }

    private int minimumCoins(int[] coins, int remaining) {
        if (remaining == 0) return 0;
        if (remaining < 0) return 1_000_000;

        int best = 1_000_000;
        for (int coin : coins) {
            int candidate = minimumCoins(coins, remaining - coin);
            if (candidate != 1_000_000) {
                best = Math.min(best, candidate + 1);
            }
        }
        return best;
    }
}
