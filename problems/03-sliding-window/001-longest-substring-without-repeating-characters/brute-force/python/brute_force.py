def brute_force(text: str) -> int:
    best_length = 0

    for start in range(len(text)):
        seen: set[str] = set()

        for end in range(start, len(text)):
            current = text[end]
            if current in seen:
                break
            seen.add(current)
            best_length = max(best_length, end - start + 1)

    return best_length

