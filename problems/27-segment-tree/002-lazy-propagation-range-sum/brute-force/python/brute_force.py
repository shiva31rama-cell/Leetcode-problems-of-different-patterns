def brute_force_add(values: list[int], left: int, right: int, delta: int) -> None:
    for index in range(left, right + 1):
        values[index] += delta

def brute_force_sum(values: list[int], left: int, right: int) -> int:
    return sum(values[left:right + 1])

