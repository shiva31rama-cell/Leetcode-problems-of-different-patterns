def brute_force(nums: list[int]) -> int:
    for candidate in nums:
        occurrences = 0
        for value in nums:
            if value == candidate:
                occurrences += 1
        if occurrences == 1:
            return candidate
    return -1

