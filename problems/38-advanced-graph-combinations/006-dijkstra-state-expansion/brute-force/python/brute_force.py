def brute_force_one_coupon(
    n: int,
    edges: list[list[int]],
    source: int,
    target: int,
) -> int:
    best = float("inf")
    visited = [[False, False] for _ in range(n)]

    def search(vertex: int, coupon_used: int, cost: int) -> None:
        nonlocal best
        if cost >= best:
            return
        if vertex == target:
            best = min(best, cost)
            return

        visited[vertex][coupon_used] = True
        for start, end, weight in edges:
            if start != vertex:
                continue

            if not visited[end][coupon_used]:
                search(end, coupon_used, cost + weight)

            if coupon_used == 0 and not visited[end][1]:
                search(end, 1, cost)

        visited[vertex][coupon_used] = False

    search(source, 0, 0)
    return -1 if best == float("inf") else int(best)

