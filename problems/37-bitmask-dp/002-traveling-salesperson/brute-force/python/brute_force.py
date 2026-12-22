def brute_force(distance: list[list[int]]) -> int:
    size = len(distance)
    if size <= 1:
        return 0
    visited = [False] * size
    visited[0] = True

    def search(current: int, visited_count: int, cost: int) -> int:
        if visited_count == size:
            return cost + distance[current][0]

        best = float("inf")
        for next_city in range(size):
            if not visited[next_city]:
                visited[next_city] = True
                best = min(
                    best,
                    search(
                        next_city,
                        visited_count + 1,
                        cost + distance[current][next_city],
                    ),
                )
                visited[next_city] = False
        return int(best)

    return search(0, 1, 0)

