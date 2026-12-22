def brute_force(cost: list[list[int]]) -> int:
    size = len(cost)
    used_jobs = [False] * size

    def assign(worker: int) -> int:
        if worker == size:
            return 0

        best = float("inf")
        for job in range(size):
            if not used_jobs[job]:
                used_jobs[job] = True
                best = min(best, cost[worker][job] + assign(worker + 1))
                used_jobs[job] = False

        return int(best)

    return assign(0)

