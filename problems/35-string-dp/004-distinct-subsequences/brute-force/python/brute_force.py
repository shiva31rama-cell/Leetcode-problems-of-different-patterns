def brute_force(source: str, target: str) -> int:
    def count(i: int, j: int) -> int:
        if j == len(target):
            return 1
        if i == len(source):
            return 0

        ways = count(i + 1, j)
        if source[i] == target[j]:
            ways += count(i + 1, j + 1)
        return ways

    return count(0, 0)

