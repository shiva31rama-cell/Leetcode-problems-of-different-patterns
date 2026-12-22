def brute_force(board: list[list[str]], words: list[str]) -> list[str]:
    if not board or not board[0]:
        return []

    rows, columns = len(board), len(board[0])
    directions = ((1, 0), (-1, 0), (0, 1), (0, -1))

    def exists(word: str) -> bool:
        visited = [[False] * columns for _ in range(rows)]

        def search(row: int, column: int, index: int) -> bool:
            if index == len(word):
                return True
            if not (0 <= row < rows and 0 <= column < columns):
                return False
            if visited[row][column] or board[row][column] != word[index]:
                return False

            visited[row][column] = True
            found = any(
                search(row + dr, column + dc, index + 1)
                for dr, dc in directions
            )
            visited[row][column] = False
            return found

        return any(
            search(row, column, 0)
            for row in range(rows)
            for column in range(columns)
        )

    return [word for word in dict.fromkeys(words) if exists(word)]

