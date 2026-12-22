def brute_force(nums: list[int]) -> int:
    def contains(target: int) -> bool:
        for value in nums:
            if value == target:
                return True
        return False

    best_length = 0

    for value in nums:
        if contains(value - 1):
            continue

        current_length = 1
        next_value = value + 1

        while contains(next_value):
            current_length += 1
            next_value += 1

        best_length = max(best_length, current_length)

    return best_length

