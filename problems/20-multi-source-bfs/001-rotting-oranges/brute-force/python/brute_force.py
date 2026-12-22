def brute_force(grid: list[list[int]]) -> int:
    if not grid:
        return 0

    rows, columns = len(grid), len(grid[0])
    minutes = 0
    directions = ((1, 0), (-1, 0), (0, 1), (0, -1))

    while True:
        newly_rotten = []

        for row in range(rows):
            for column in range(columns):
                if grid[row][column] != 2:
                    continue

                for dr, dc in directions:
                    nr, nc = row + dr, column + dc
                    if 0 <= nr < rows and 0 <= nc < columns:
                        if grid[nr][nc] == 1:
                            newly_rotten.append((nr, nc))

        if not newly_rotten:
            break

        for row, column in newly_rotten:
            grid[row][column] = 2
        minutes += 1

    return -1 if any(1 in row for row in grid) else minutes

