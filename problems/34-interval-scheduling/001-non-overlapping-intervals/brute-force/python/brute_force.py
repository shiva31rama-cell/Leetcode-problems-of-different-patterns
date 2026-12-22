def brute_force(intervals: list[list[int]]) -> int:
    n = len(intervals)
    best_kept = 0

    for mask in range(1 << n):
        chosen = [
            intervals[index]
            for index in range(n)
            if mask & (1 << index)
        ]
        chosen.sort(key=lambda interval: interval[0])

        valid = all(
            chosen[index][0] >= chosen[index - 1][1]
            for index in range(1, len(chosen))
        )
        if valid:
            best_kept = max(best_kept, len(chosen))

    return n - best_kept

