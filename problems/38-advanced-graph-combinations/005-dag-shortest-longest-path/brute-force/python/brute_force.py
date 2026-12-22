def brute_force_shortest_paths(
    n: int, edges: list[list[int]], source: int
) -> list[float]:
    infinity = float("inf")
    distance = [infinity] * n
    distance[source] = 0

    for _ in range(n - 1):
        changed = False
        for start, end, weight in edges:
            if distance[start] != infinity:
                candidate = distance[start] + weight
                if candidate < distance[end]:
                    distance[end] = candidate
                    changed = True
        if not changed:
            break

    return distance

