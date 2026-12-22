import heapq

def brute_force_shortest_paths(
    n: int, edges: list[list[int]], source: int
) -> list[int]:
    graph = [[] for _ in range(n)]
    for start, end, weight in edges:
        graph[start].append((end, weight))

    infinity = 10**18
    distance = [infinity] * n
    distance[source] = 0
    queue = [(0, source)]

    while queue:
        current_distance, vertex = heapq.heappop(queue)
        if current_distance != distance[vertex]:
            continue

        for neighbor, weight in graph[vertex]:
            candidate = current_distance + weight
            if candidate < distance[neighbor]:
                distance[neighbor] = candidate
                heapq.heappush(queue, (candidate, neighbor))

    return distance

