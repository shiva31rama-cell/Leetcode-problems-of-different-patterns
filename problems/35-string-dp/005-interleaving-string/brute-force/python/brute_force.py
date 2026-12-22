def brute_force(first: str, second: str, target: str) -> bool:
    if len(first) + len(second) != len(target):
        return False

    def solve(i: int, j: int) -> bool:
        position = i + j
        if position == len(target):
            return True

        from_first = (
            i < len(first)
            and first[i] == target[position]
            and solve(i + 1, j)
        )
        from_second = (
            j < len(second)
            and second[j] == target[position]
            and solve(i, j + 1)
        )
        return from_first or from_second

    return solve(0, 0)

