def brute_force(jobs: list[list[int]]) -> int:
    best_weight = 0
    n = len(jobs)

    for mask in range(1 << n):
        chosen = [
            jobs[index]
            for index in range(n)
            if mask & (1 << index)
        ]
        chosen.sort(key=lambda job: job[0])

        valid = all(
            chosen[index][0] >= chosen[index - 1][1]
            for index in range(1, len(chosen))
        )
        if valid:
            best_weight = max(best_weight, sum(job[2] for job in chosen))

    return best_weight

