def brute_force_all_pairs(n: int, edges: list[list[int]]) -> list[list[float]]:
    infinity = float("inf")
    all_distances = [[infinity] * n for _ in range(n)]

    for source in range(n):
        distance = all_distances[source]
        distance[source] = 0

        for _ in range(n - 1):
            for start, end, weight in edges:
                if distance[start] != infinity:
                    distance[end] = min(
                        distance[end],
                        distance[start] + weight,
                    )

    return all_distances

