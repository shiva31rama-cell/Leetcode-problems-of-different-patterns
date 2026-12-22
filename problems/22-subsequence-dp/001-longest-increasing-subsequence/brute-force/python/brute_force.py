def brute_force(nums: list[int]) -> int:
    def longest(index: int, previous_index: int) -> int:
        if index == len(nums):
            return 0

        skip = longest(index + 1, previous_index)
        take = 0
        if previous_index == -1 or nums[index] > nums[previous_index]:
            take = 1 + longest(index + 1, index)

        return max(skip, take)

    return longest(0, -1)

