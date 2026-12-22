def brute_force(points: list[list[int]]) -> int:
    count = len(points)
    if count <= 1:
        return 0

    connected = [False] * count
    best_edge = [float("inf")] * count
    best_edge[0] = 0
    total_cost = 0

    for _ in range(count):
        next_vertex = min(
            (vertex for vertex in range(count) if not connected[vertex]),
            key=lambda vertex: best_edge[vertex],
        )
        connected[next_vertex] = True
        total_cost += best_edge[next_vertex]

        for vertex in range(count):
            if not connected[vertex]:
                cost = (
                    abs(points[next_vertex][0] - points[vertex][0])
                    + abs(points[next_vertex][1] - points[vertex][1])
                )
                best_edge[vertex] = min(best_edge[vertex], cost)

    return total_cost

