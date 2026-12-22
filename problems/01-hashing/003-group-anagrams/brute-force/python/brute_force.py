def brute_force(words: list[str]) -> list[list[str]]:
    grouped = [False] * len(words)
    result: list[list[str]] = []

    for first in range(len(words)):
        if grouped[first]:
            continue

        group = [words[first]]
        grouped[first] = True
        first_key = sorted(words[first])

        for second in range(first + 1, len(words)):
            if grouped[second]:
                continue

            second_key = sorted(words[second])
            if first_key == second_key:
                group.append(words[second])
                grouped[second] = True

        result.append(group)

    return result

