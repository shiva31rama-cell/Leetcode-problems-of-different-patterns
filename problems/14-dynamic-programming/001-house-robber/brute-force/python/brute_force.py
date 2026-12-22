def brute_force(nums: list[int]) -> int:
    def best_from(index: int) -> int:
        if index >= len(nums):
            return 0

        skip = best_from(index + 1)
        take = nums[index] + best_from(index + 2)
        return max(skip, take)

    return best_from(0)

