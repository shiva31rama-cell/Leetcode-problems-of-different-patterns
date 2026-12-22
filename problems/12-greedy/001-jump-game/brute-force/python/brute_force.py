def brute_force(nums: list[int]) -> bool:
    def can_reach(index: int) -> bool:
        if index >= len(nums) - 1:
            return True

        furthest = min(index + nums[index], len(nums) - 1)
        for next_index in range(index + 1, furthest + 1):
            if can_reach(next_index):
                return True
        return False

    return can_reach(0)

