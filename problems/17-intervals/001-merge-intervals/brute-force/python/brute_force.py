def brute_force(intervals: list[list[int]]) -> list[list[int]]:
    remaining = [interval[:] for interval in intervals]
    changed = True

    while changed:
        changed = False

        for first in range(len(remaining)):
            for second in range(first + 1, len(remaining)):
                a, b = remaining[first], remaining[second]

                if a[0] <= b[1] and b[0] <= a[1]:
                    merged_interval = [
                        min(a[0], b[0]),
                        max(a[1], b[1]),
                    ]
                    remaining.pop(second)
                    remaining.pop(first)
                    remaining.append(merged_interval)
                    changed = True
                    break
            if changed:
                break

    return sorted(remaining, key=lambda interval: interval[0])

