def brute_force(lists: list[list[int]]) -> list[int]:
    best_range: tuple[int, int] | None = None
    best_width = float("inf")
    chosen = [0] * len(lists)

    def choose(list_index: int) -> None:
        nonlocal best_range, best_width

        if list_index == len(lists):
            low, high = min(chosen), max(chosen)
            width = high - low
            if width < best_width or (
                width == best_width and (best_range is None or low < best_range[0])
            ):
                best_width = width
                best_range = (low, high)
            return

        for value in lists[list_index]:
            chosen[list_index] = value
            choose(list_index + 1)

    choose(0)
    return list(best_range) if best_range is not None else []

