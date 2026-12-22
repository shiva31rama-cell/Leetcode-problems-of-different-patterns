from collections import Counter, defaultdict, deque
import heapq


def frequencies(numbers: list[int]) -> dict[int, int]:
    count_by_value: dict[int, int] = {}

    for value in numbers:
        count_by_value[value] = count_by_value.get(value, 0) + 1

    return count_by_value


def group_words(words: list[str]) -> dict[str, list[str]]:
    groups: dict[str, list[str]] = defaultdict(list)

    for word in words:
        key = "".join(sorted(word))
        groups[key].append(word)

    return dict(groups)


def smallest_values(numbers: list[int], count: int) -> list[int]:
    heap = numbers[:]
    heapq.heapify(heap)

    result = []
    for _ in range(min(count, len(heap))):
        result.append(heapq.heappop(heap))

    return result


if __name__ == "__main__":
    numbers = [4, 2, 4, 1, 2, 4]

    print("Dictionary frequencies:", frequencies(numbers))
    print("Counter frequencies:", Counter(numbers))
    print("Groups:", group_words(["eat", "tea", "tan", "ate"]))
    print("Smallest values:", smallest_values(numbers, 3))

    queue = deque()
    queue.append("first")
    queue.append("second")
    print("Queue front:", queue[0])
    print("Queue pop:", queue.popleft())
