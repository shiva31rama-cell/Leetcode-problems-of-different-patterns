def brute_force_rectangle_sum(
    matrix: list[list[int]],
    row1: int,
    column1: int,
    row2: int,
    column2: int,
) -> int:
    total = 0
    for row in range(row1, row2 + 1):
        for column in range(column1, column2 + 1):
            total += matrix[row][column]
    return total

def brute_force_update(
    matrix: list[list[int]], row: int, column: int, value: int
) -> None:
    matrix[row][column] = value

