def brute_force(text: str) -> int:
    def solve(left: int, right: int) -> int:
        if left > right:
            return 0
        if left == right:
            return 1
        if text[left] == text[right]:
            return 2 + solve(left + 1, right - 1)
        return max(
            solve(left + 1, right),
            solve(left, right - 1),
        )

    return solve(0, len(text) - 1)

