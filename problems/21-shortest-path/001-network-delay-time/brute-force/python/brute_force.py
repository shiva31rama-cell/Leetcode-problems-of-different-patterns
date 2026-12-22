def brute_force(times: list[list[int]], n: int, source: int) -> int:
    infinity = 10**18
    distance = [infinity] * (n + 1)
    distance[source] = 0

    for _ in range(n - 1):
        changed = False
        for start, end, weight in times:
            if distance[start] + weight < distance[end]:
                distance[end] = distance[start] + weight
                changed = True
        if not changed:
            break

    reachable = distance[1:]
    if any(value == infinity for value in reachable):
        return -1
    return max(reachable)

