def brute_force(
    n: int,
    flights: list[list[int]],
    source: int,
    destination: int,
    k: int,
) -> int:
    best = float("inf")

    def search(city: int, edges_left: int, cost: int) -> None:
        nonlocal best
        if cost >= best:
            return
        if city == destination:
            best = min(best, cost)
            return
        if edges_left == 0:
            return

        for start, end, price in flights:
            if start == city:
                search(end, edges_left - 1, cost + price)

    search(source, k + 1, 0)
    return -1 if best == float("inf") else int(best)

