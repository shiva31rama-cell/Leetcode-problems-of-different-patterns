def brute_force(nums: list[int]) -> bool:
    total = sum(nums)
    if total % 2:
        return False
    target = total // 2

    def choose(index: int, remaining: int) -> bool:
        if remaining == 0:
            return True
        if index == len(nums) or remaining < 0:
            return False
        return (
            choose(index + 1, remaining - nums[index])
            or choose(index + 1, remaining)
        )

    return choose(0, target)

