def brute_force(first: str, second: str) -> int:
    def solve(i: int, j: int) -> int:
        if i == len(first):
            return len(second) - j
        if j == len(second):
            return len(first) - i

        if first[i] == second[j]:
            return solve(i + 1, j + 1)

        insert = 1 + solve(i, j + 1)
        delete = 1 + solve(i + 1, j)
        replace = 1 + solve(i + 1, j + 1)
        return min(insert, delete, replace)

    return solve(0, 0)

