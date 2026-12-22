def brute_force(nums: list[int], target: int) -> int:
    count = 0

    for start in range(len(nums)):
        current_sum = 0
        for end in range(start, len(nums)):
            current_sum += nums[end]
            if current_sum == target:
                count += 1

    return count

