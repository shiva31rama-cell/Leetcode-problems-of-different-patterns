def brute_force_scc(n: int, edges: list[list[int]]) -> list[list[int]]:
    graph = [[] for _ in range(n)]
    for start, end in edges:
        graph[start].append(end)

    reach = [[False] * n for _ in range(n)]

    def dfs(source: int, vertex: int) -> None:
        if reach[source][vertex]:
            return
        reach[source][vertex] = True
        for neighbor in graph[vertex]:
            dfs(source, neighbor)

    for source in range(n):
        dfs(source, source)

    assigned = [False] * n
    components = []

    for vertex in range(n):
        if assigned[vertex]:
            continue

        component = []
        for other in range(n):
            if (
                not assigned[other]
                and reach[vertex][other]
                and reach[other][vertex]
            ):
                component.append(other)
                assigned[other] = True
        components.append(component)

    return components

