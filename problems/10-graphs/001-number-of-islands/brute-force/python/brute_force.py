def brute_force(grid: list[list[str]]) -> int:
    if not grid:
        return 0

    rows, columns = len(grid), len(grid[0])
    visited = [[False] * columns for _ in range(rows)]
    directions = ((1, 0), (-1, 0), (0, 1), (0, -1))

    def flood_fill(row: int, column: int) -> None:
        if not (0 <= row < rows and 0 <= column < columns):
            return
        if grid[row][column] != "1" or visited[row][column]:
            return

        visited[row][column] = True
        for row_step, column_step in directions:
            flood_fill(row + row_step, column + column_step)

    islands = 0
    for row in range(rows):
        for column in range(columns):
            if grid[row][column] == "1" and not visited[row][column]:
                islands += 1
                flood_fill(row, column)

    return islands

