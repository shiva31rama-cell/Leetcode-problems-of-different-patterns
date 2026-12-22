# Python — Module 2: Collections and DSA Tools

**Goal:** choose the correct built-in collection for lookup, counting, ordering and traversal.

## Collection selection table

| Structure | Use it for | Important operations |
|---|---|---|
| list | Dynamic indexed sequence and stack | append, pop, index, slicing |
| tuple | Fixed ordered record | indexing, unpacking |
| dict | Key → value lookup and frequency | get, setdefault, membership |
| set | Unique values and membership | add, remove, in |
| Counter | Frequency counting | Counter(values), most_common |
| defaultdict | Grouping without manual initialization | defaultdict(list/int) |
| deque | Efficient queue / double-ended queue | append, appendleft, popleft |
| heapq | Priority queue / min-heap | heappush, heappop |
| bisect | Binary search insertion point | bisect_left, bisect_right |

## Important usage rules

- List membership is O(n) in general; set/dict membership is average O(1).
- A Python list works well as a stack with append/pop at the end.
- Use `collections.deque` for a FIFO queue; do not repeatedly call `pop(0)` on a list for BFS.
- `heapq` is a min-heap. For a max-heap, store negative priorities or use a supported reverse-order wrapper when appropriate.
- `bisect` finds insertion positions in sorted lists; insertion into a Python list still shifts elements and costs O(n).
- `Counter` is convenient for counting but understand the underlying dictionary idea too.

## Example program

Open [collections_examples.py](examples/collections_examples.py). It covers frequency maps, sets, deque, heapq and sorting.

## Practice

Use [Module 2 exercises](EXERCISES.md). Explain the expected operation cost before writing each solution.

## Exit test

You should know why Two Sum uses a dictionary, why visited nodes use a set, why BFS uses a deque and why Top K often uses a heap.
