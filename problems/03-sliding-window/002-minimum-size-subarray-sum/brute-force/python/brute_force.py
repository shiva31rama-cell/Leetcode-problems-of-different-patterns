def brute_force(target: int, nums: list[int]) -> int:
    best_length = len(nums) + 1

    for start in range(len(nums)):
        current_sum = 0
        for end in range(start, len(nums)):
            current_sum += nums[end]
            if current_sum >= target:
                best_length = min(best_length, end - start + 1)
                break

    return 0 if best_length == len(nums) + 1 else best_length

