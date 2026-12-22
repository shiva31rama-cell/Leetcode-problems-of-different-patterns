def brute_force(n: int) -> int:
    repeated = 0

    for value in range(1, n + 1):
        digits = str(value)
        if len(set(digits)) != len(digits):
            repeated += 1

    return repeated

