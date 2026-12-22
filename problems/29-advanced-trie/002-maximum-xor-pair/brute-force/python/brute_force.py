def brute_force(nums: list[int]) -> int:
    best = 0
    for left in range(len(nums)):
        for right in range(left + 1, len(nums)):
            best = max(best, nums[left] ^ nums[right])
    return best

