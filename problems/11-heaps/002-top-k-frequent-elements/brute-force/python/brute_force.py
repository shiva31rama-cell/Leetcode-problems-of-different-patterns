from collections import Counter

def brute_force(nums: list[int], k: int) -> list[int]:
    frequencies = Counter(nums)
    ordered = sorted(
        frequencies.items(),
        key=lambda item: item[1],
        reverse=True,
    )
    return [value for value, _ in ordered[:k]]

