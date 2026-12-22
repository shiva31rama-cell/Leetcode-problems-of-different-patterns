def brute_force(values: list[int]) -> int:
    count = 0
    for left in range(len(values)):
        for right in range(left + 1, len(values)):
            if values[left] > values[right]:
                count += 1
    return count

