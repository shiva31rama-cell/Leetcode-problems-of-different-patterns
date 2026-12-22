def brute_force_articulation_points(n: int, edges: list[list[int]]) -> list[int]:
    graph = [[] for _ in range(n)]
    for first, second in edges:
        graph[first].append(second)
        graph[second].append(first)

    def count_components(removed: int) -> int:
        visited = [False] * n

        def visit(vertex: int) -> None:
            visited[vertex] = True
            for neighbor in graph[vertex]:
                if neighbor != removed and not visited[neighbor]:
                    visit(neighbor)

        components = 0
        for vertex in range(n):
            if vertex == removed or visited[vertex]:
                continue
            components += 1
            visit(vertex)
        return components

    original = count_components(-1)
    return [
        vertex
        for vertex in range(n)
        if count_components(vertex) > original
    ]

