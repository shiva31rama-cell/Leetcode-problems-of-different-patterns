def brute_force(rows: int, columns: int) -> int:
    def count_paths(row: int, column: int) -> int:
        if row >= rows or column >= columns:
            return 0
        if row == rows - 1 and column == columns - 1:
            return 1
        return (
            count_paths(row + 1, column)
            + count_paths(row, column + 1)
        )

    return count_paths(0, 0)

