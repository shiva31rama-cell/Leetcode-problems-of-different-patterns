def brute_force(intervals: list[list[int]]) -> int:
    maximum = 0

    for candidate in intervals:
        time = candidate[0]
        active = sum(
            start <= time < end
            for start, end in intervals
        )
        maximum = max(maximum, active)

    return maximum

