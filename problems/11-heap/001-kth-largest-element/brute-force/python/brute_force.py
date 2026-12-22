def brute_force(nums: list[int], k: int) -> int:
    ordered = sorted(nums)
    return ordered[len(ordered) - k]

