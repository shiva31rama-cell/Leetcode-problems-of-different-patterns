def brute_force(n: int, edges: list[list[int]]) -> int:
    graph = [[] for _ in range(n)]
    for first, second in edges:
        graph[first].append(second)
        graph[second].append(first)

    visited = [False] * n

    def visit(vertex: int) -> None:
        visited[vertex] = True
        for neighbor in graph[vertex]:
            if not visited[neighbor]:
                visit(neighbor)

    components = 0
    for vertex in range(n):
        if not visited[vertex]:
            components += 1
            visit(vertex)

    return components

