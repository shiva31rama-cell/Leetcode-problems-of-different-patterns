def brute_force(nums: list[int]) -> list[list[int]]:
    result: list[list[int]] = []
    used = [False] * len(nums)
    current: list[int] = []

    def build() -> None:
        if len(current) == len(nums):
            result.append(current.copy())
            return

        for index, value in enumerate(nums):
            if used[index]:
                continue
            used[index] = True
            current.append(value)
            build()
            current.pop()
            used[index] = False

    build()
    return result

