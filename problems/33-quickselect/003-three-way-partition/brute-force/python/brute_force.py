def brute_force(nums: list[int], pivot: int) -> tuple[int, int, int]:
    ordered = sorted(nums)
    less = sum(value < pivot for value in ordered)
    equal = sum(value == pivot for value in ordered)
    greater = sum(value > pivot for value in ordered)
    return less, equal, greater

