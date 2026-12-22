def brute_force(n: int, edges: list[list[int]]) -> list[list[int]]:
    bridges = []

    for skipped, candidate in enumerate(edges):
        graph = [[] for _ in range(n)]
        for index, (first, second) in enumerate(edges):
            if index == skipped:
                continue
            graph[first].append(second)
            graph[second].append(first)

        visited = [False] * n

        def visit(vertex: int) -> None:
            visited[vertex] = True
            for neighbor in graph[vertex]:
                if not visited[neighbor]:
                    visit(neighbor)

        visit(candidate[0])
        if not visited[candidate[1]]:
            bridges.append(candidate)

    return bridges

