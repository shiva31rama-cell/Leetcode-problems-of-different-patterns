def brute_force(is_connected: list[list[int]]) -> int:
    size = len(is_connected)
    visited = [False] * size

    def visit(city: int) -> None:
        visited[city] = True
        for neighbor in range(size):
            if is_connected[city][neighbor] == 1 and not visited[neighbor]:
                visit(neighbor)

    provinces = 0
    for city in range(size):
        if not visited[city]:
            provinces += 1
            visit(city)

    return provinces

