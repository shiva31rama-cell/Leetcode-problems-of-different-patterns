def brute_force_has_negative_cycle(n: int, edges: list[list[int]]) -> bool:
    distance = [0] * n

    for round_index in range(n):
        changed = False

        for start, end, weight in edges:
            if distance[start] + weight < distance[end]:
                distance[end] = distance[start] + weight
                changed = True
                if round_index == n - 1:
                    return True

        if not changed:
            return False

    return False

