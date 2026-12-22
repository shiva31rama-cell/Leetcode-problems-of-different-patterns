class BruteForceRangeSum:
    def __init__(self, nums: list[int]):
        self.values = nums[:]

    def update(self, index: int, value: int) -> None:
        self.values[index] = value

    def sum_range(self, left: int, right: int) -> int:
        return sum(self.values[left:right + 1])

