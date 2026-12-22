# Java — Module 2: Collections and DSA Tools

**Goal:** choose the correct Java collection based on the operations the problem requires.

## Collection selection table

| Structure | Use it for | Important operations |
|---|---|---|
| Array | Fixed-size indexed data | `values[i]`, `length` |
| ArrayList | Resizable indexed sequence | `add`, `get`, `set`, `size` |
| HashMap | Key → value lookup / frequency | `put`, `get`, `getOrDefault`, `containsKey` |
| HashSet | Membership / unique values | `add`, `contains`, `remove` |
| ArrayDeque | Stack or FIFO queue | `push/pop/peek`, `offer/poll/peek` |
| PriorityQueue | Repeated minimum / maximum selection | `offer`, `poll`, `peek` |
| Arrays / Collections | Sorting and searching utilities | `Arrays.sort`, `Collections.sort`, `Arrays.binarySearch` |

## Important usage rules

- Prefer `ArrayDeque` over the legacy `Stack` class for stack operations.
- Java's `PriorityQueue` is a min-heap by default. Use a comparator for max-heap behaviour.
- `HashMap` and `HashSet` provide average O(1) lookup, not a guarantee of O(1) for every possible input.
- `ArrayList.get(index)` is O(1); inserting/removing near the beginning can require shifting elements.
- `Arrays.binarySearch` requires the array to be sorted first.
- Do not use a set when you need to preserve duplicates or their order.

## Example program

Open [CollectionsExamples.java](examples/CollectionsExamples.java). It shows frequency counting, deduplication, stack/queue operations, a min-heap and sorting.

## Practice

Use [Module 2 exercises](EXERCISES.md). For each task, choose a collection before coding and justify that choice.

## Exit test

You should be able to explain why Two Sum uses a map, why Valid Parentheses uses a stack, why BFS uses a queue, and why Top K problems often use a heap.
