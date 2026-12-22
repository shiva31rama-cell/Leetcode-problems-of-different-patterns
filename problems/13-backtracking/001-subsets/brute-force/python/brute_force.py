def brute_force(nums: list[int]) -> list[list[int]]:
    result: list[list[int]] = []
    total_masks = 1 << len(nums)

    for mask in range(total_masks):
        subset = []
        for bit in range(len(nums)):
            if mask & (1 << bit):
                subset.append(nums[bit])
        result.append(subset)

    return result

