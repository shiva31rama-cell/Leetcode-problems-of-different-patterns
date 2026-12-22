def brute_force(values: list[int], left: int, right: int) -> tuple[int, int]:
    selected = values[left:right + 1]
    return min(selected), max(selected)

