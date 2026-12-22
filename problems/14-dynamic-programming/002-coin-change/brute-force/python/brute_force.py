def brute_force(coins: list[int], amount: int) -> int:
    def minimum_coins(remaining: int) -> int:
        if remaining == 0:
            return 0
        if remaining < 0:
            return float("inf")

        best = float("inf")
        for coin in coins:
            best = min(best, 1 + minimum_coins(remaining - coin))
        return best

    answer = minimum_coins(amount)
    return -1 if answer == float("inf") else answer

