def brute_force_all_pairs_with_parents(
    n: int, edges: list[list[int]]
) -> tuple[list[list[float]], list[list[int]], list[list[bool]]]:
    infinity = float("inf")
    distances = [[infinity] * n for _ in range(n)]
    parents = [[-1] * n for _ in range(n)]
    negative_cycle_reachable = [[False] * n for _ in range(n)]

    for source in range(n):
        distances[source][source] = 0

        for _ in range(n - 1):
            for start, end, weight in edges:
                if distances[source][start] != infinity:
                    candidate = distances[source][start] + weight
                    if candidate < distances[source][end]:
                        distances[source][end] = candidate
                        parents[source][end] = start

        for start, end, weight in edges:
            if distances[source][start] != infinity:
                if distances[source][start] + weight < distances[source][end]:
                    negative_cycle_reachable[source][end] = True

    return distances, parents, negative_cycle_reachable

