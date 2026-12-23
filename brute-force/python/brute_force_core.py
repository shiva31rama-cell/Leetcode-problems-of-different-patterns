"""Readable baseline solutions for the 39 core problems in this repository.

These versions intentionally favour direct reasoning over speed. They are for
practice before opening the optimized solutions. Some graph/traversal baselines
already have optimal asymptotic complexity; those comments explain why.
"""

from collections import deque
from typing import List, Optional


# 01. Two Sum — inspect every pair: O(n^2).
def two_sum(nums: List[int], target: int) -> List[int]:
    for i in range(len(nums)):
        for j in range(i + 1, len(nums)):
            if nums[i] + nums[j] == target:
                return [i, j]
    return []


# 02. Two Sum II — inspect every pair; return one-based indices.
def two_sum_sorted(numbers: List[int], target: int) -> List[int]:
    for i in range(len(numbers)):
        for j in range(i + 1, len(numbers)):
            if numbers[i] + numbers[j] == target:
                return [i + 1, j + 1]
    return []


# 03. 3Sum — enumerate triplets and normalize them to avoid duplicate outputs.
def three_sum(nums: List[int]) -> List[List[int]]:
    unique = set()
    for i in range(len(nums)):
        for j in range(i + 1, len(nums)):
            for k in range(j + 1, len(nums)):
                if nums[i] + nums[j] + nums[k] == 0:
                    unique.add(tuple(sorted((nums[i], nums[j], nums[k]))))
    return [list(triplet) for triplet in sorted(unique)]


# 04. Longest Substring Without Repeating Characters — restart a set at each index.
def length_of_longest_substring(text: str) -> int:
    best = 0
    for start in range(len(text)):
        seen = set()
        for end in range(start, len(text)):
            if text[end] in seen:
                break
            seen.add(text[end])
            best = max(best, end - start + 1)
    return best


# 05. Minimum Size Subarray Sum — O(n^2), assumes positive values.
def min_sub_array_len(target: int, nums: List[int]) -> int:
    best = float("inf")
    for start in range(len(nums)):
        total = 0
        for end in range(start, len(nums)):
            total += nums[end]
            if total >= target:
                best = min(best, end - start + 1)
                break
    return 0 if best == float("inf") else best


# 06. Subarray Sum Equals K — recompute each subarray sum.
def subarray_sum(nums: List[int], k: int) -> int:
    count = 0
    for start in range(len(nums)):
        total = 0
        for end in range(start, len(nums)):
            total += nums[end]
            if total == k:
                count += 1
    return count


# 07. Binary Search — linear scan baseline: O(n).
def binary_search_linear(nums: List[int], target: int) -> int:
    for index, value in enumerate(nums):
        if value == target:
            return index
    return -1


# 08. Search in Rotated Sorted Array — linear scan baseline.
def search_rotated_linear(nums: List[int], target: int) -> int:
    for index, value in enumerate(nums):
        if value == target:
            return index
    return -1


# 09. Valid Parentheses — repeatedly cancel adjacent matching pairs.
def is_valid_by_cancellation(text: str) -> bool:
    current = text
    while True:
        updated = current.replace("()", "").replace("[]", "").replace("{}", "")
        if updated == current:
            return updated == ""
        current = updated


# 10. Min Stack — simple list; get_min scans all current values: O(n).
class MinStackNaive:
    def __init__(self) -> None:
        self.values: List[int] = []

    def push(self, value: int) -> None:
        self.values.append(value)

    def pop(self) -> None:
        if not self.values:
            raise IndexError("empty stack")
        self.values.pop()

    def top(self) -> int:
        if not self.values:
            raise IndexError("empty stack")
        return self.values[-1]

    def get_min(self) -> int:
        if not self.values:
            raise IndexError("empty stack")
        return min(self.values)


# 11. Daily Temperatures — inspect every later day.
def daily_temperatures(temperatures: List[int]) -> List[int]:
    answer = [0] * len(temperatures)
    for i in range(len(temperatures)):
        for j in range(i + 1, len(temperatures)):
            if temperatures[j] > temperatures[i]:
                answer[i] = j - i
                break
    return answer


# 12. Next Greater Element I — scan for each query and then scan to its right.
def next_greater_element(nums1: List[int], nums2: List[int]) -> List[int]:
    answer = []
    for value in nums1:
        try:
            position = nums2.index(value)
        except ValueError:
            answer.append(-1)
            continue
        greater = -1
        for candidate in nums2[position + 1:]:
            if candidate > value:
                greater = candidate
                break
        answer.append(greater)
    return answer


class ListNode:
    def __init__(self, val: int = 0, next_node: Optional["ListNode"] = None) -> None:
        self.val = val
        self.next = next_node


# 13. Linked List Cycle — store visited node identities: O(n) extra space.
def has_cycle(head: Optional[ListNode]) -> bool:
    seen = set()
    current = head
    while current is not None:
        if id(current) in seen:
            return True
        seen.add(id(current))
        current = current.next
    return False


# 14. Reverse Linked List — collect nodes and rewrite values.
# The optimal interview solution changes next pointers with O(1) extra space.
def reverse_list_by_values(head: Optional[ListNode]) -> Optional[ListNode]:
    nodes = []
    current = head
    while current is not None:
        nodes.append(current)
        current = current.next
    left, right = 0, len(nodes) - 1
    while left < right:
        nodes[left].val, nodes[right].val = nodes[right].val, nodes[left].val
        left += 1
        right -= 1
    return head


class TreeNode:
    def __init__(
        self,
        val: int = 0,
        left: Optional["TreeNode"] = None,
        right: Optional["TreeNode"] = None,
    ) -> None:
        self.val = val
        self.left = left
        self.right = right


# 15. Level Order Traversal — visit the tree again for every depth: O(n*h).
def level_order_by_depth(root: Optional[TreeNode]) -> List[List[int]]:
    def height(node: Optional[TreeNode]) -> int:
        if node is None:
            return 0
        return 1 + max(height(node.left), height(node.right))

    def collect(node: Optional[TreeNode], depth: int, level: List[int]) -> None:
        if node is None:
            return
        if depth == 0:
            level.append(node.val)
            return
        collect(node.left, depth - 1, level)
        collect(node.right, depth - 1, level)

    result = []
    for depth in range(height(root)):
        level = []
        collect(root, depth, level)
        result.append(level)
    return result


# 16. Maximum Depth — straightforward recursive baseline; already O(n).
def max_depth(root: Optional[TreeNode]) -> int:
    if root is None:
        return 0
    return 1 + max(max_depth(root.left), max_depth(root.right))


# 17. Number of Islands — flood-fill every unseen land cell: O(rows*columns).
def num_islands(grid: List[List[str]]) -> int:
    if not grid:
        return 0
    rows, cols = len(grid), len(grid[0])
    visited = [[False] * cols for _ in range(rows)]
    directions = ((1, 0), (-1, 0), (0, 1), (0, -1))
    islands = 0

    for row in range(rows):
        for col in range(cols):
            if grid[row][col] != "1" or visited[row][col]:
                continue
            islands += 1
            stack = [(row, col)]
            visited[row][col] = True
            while stack:
                current_row, current_col = stack.pop()
                for dr, dc in directions:
                    nr, nc = current_row + dr, current_col + dc
                    if (
                        0 <= nr < rows
                        and 0 <= nc < cols
                        and grid[nr][nc] == "1"
                        and not visited[nr][nc]
                    ):
                        visited[nr][nc] = True
                        stack.append((nr, nc))
    return islands


# 18. Number of Provinces — DFS over the adjacency matrix.
def find_circle_num(is_connected: List[List[int]]) -> int:
    n = len(is_connected)
    visited = [False] * n
    components = 0
    for start in range(n):
        if visited[start]:
            continue
        components += 1
        stack = [start]
        visited[start] = True
        while stack:
            node = stack.pop()
            for neighbor in range(n):
                if is_connected[node][neighbor] == 1 and not visited[neighbor]:
                    visited[neighbor] = True
                    stack.append(neighbor)
    return components


# 19. Kth Largest — sort all values and index from the end.
def find_kth_largest(nums: List[int], k: int) -> int:
    return sorted(nums)[-k]


# 20. Top K Frequent — count every value and sort all distinct values by frequency.
def top_k_frequent(nums: List[int], k: int) -> List[int]:
    frequency = {}
    for value in nums:
        frequency[value] = frequency.get(value, 0) + 1
    ordered = sorted(frequency, key=lambda value: frequency[value], reverse=True)
    return ordered[:k]


# 21. Jump Game — recursively try every reachable next index.
def can_jump(nums: List[int]) -> bool:
    def reach(index: int) -> bool:
        if index >= len(nums) - 1:
            return True
        furthest = min(len(nums) - 1, index + nums[index])
        for next_index in range(index + 1, furthest + 1):
            if reach(next_index):
                return True
        return False
    return reach(0)


# 22. Assign Cookies — enumerate cookie assignments with backtracking.
def find_content_children(greed: List[int], cookies: List[int]) -> int:
    used = [False] * len(cookies)

    def assign(child: int) -> int:
        if child == len(greed):
            return 0
        best = assign(child + 1)  # leave this child unsatisfied
        for index, cookie in enumerate(cookies):
            if not used[index] and cookie >= greed[child]:
                used[index] = True
                best = max(best, 1 + assign(child + 1))
                used[index] = False
        return best

    return assign(0)


# 23. Subsets — enumerate every bit mask: O(n*2^n).
def subsets(nums: List[int]) -> List[List[int]]:
    result = []
    for mask in range(1 << len(nums)):
        subset = []
        for bit in range(len(nums)):
            if mask & (1 << bit):
                subset.append(nums[bit])
        result.append(subset)
    return result


# 24. Permutations — explore every unused choice.
def permute(nums: List[int]) -> List[List[int]]:
    result = []
    used = [False] * len(nums)

    def build(path: List[int]) -> None:
        if len(path) == len(nums):
            result.append(path.copy())
            return
        for index, value in enumerate(nums):
            if used[index]:
                continue
            used[index] = True
            path.append(value)
            build(path)
            path.pop()
            used[index] = False

    build([])
    return result


# 25. House Robber — compare taking or skipping each house recursively.
def rob(nums: List[int]) -> int:
    def best_from(index: int) -> int:
        if index >= len(nums):
            return 0
        take = nums[index] + best_from(index + 2)
        skip = best_from(index + 1)
        return max(take, skip)
    return best_from(0)


# 26. Coin Change — try every coin recursively without memoization.
def coin_change(coins: List[int], amount: int) -> int:
    infinity = 10**9

    def best(remaining: int) -> int:
        if remaining == 0:
            return 0
        if remaining < 0:
            return infinity
        answer = infinity
        for coin in coins:
            answer = min(answer, 1 + best(remaining - coin))
        return answer

    result = best(amount)
    return -1 if result >= infinity else result


# 27. Trie — store complete words and scan the list for prefixes.
class TrieNaive:
    def __init__(self) -> None:
        self.words: List[str] = []

    def insert(self, word: str) -> None:
        self.words.append(word)

    def search(self, word: str) -> bool:
        return word in self.words

    def starts_with(self, prefix: str) -> bool:
        return any(word.startswith(prefix) for word in self.words)


# 28. Word Search II — independently DFS-search the board for every target word.
def find_words(board: List[List[str]], words: List[str]) -> List[str]:
    def exists(word: str) -> bool:
        if word == "":
            return True
        if not board or not board[0]:
            return False
        rows, cols = len(board), len(board[0])
        used = [[False] * cols for _ in range(rows)]

        def search(index: int, row: int, col: int) -> bool:
            if index == len(word):
                return True
            if (
                row < 0 or row >= rows or col < 0 or col >= cols
                or used[row][col] or board[row][col] != word[index]
            ):
                return False
            used[row][col] = True
            found = (
                search(index + 1, row + 1, col)
                or search(index + 1, row - 1, col)
                or search(index + 1, row, col + 1)
                or search(index + 1, row, col - 1)
            )
            used[row][col] = False
            return found

        for row in range(rows):
            for col in range(cols):
                if search(0, row, col):
                    return True
        return False

    return [word for word in words if exists(word)]


# 29. Single Number — count each value by rescanning the full list.
def single_number(nums: List[int]) -> int:
    for value in nums:
        count = 0
        for candidate in nums:
            if candidate == value:
                count += 1
        if count == 1:
            return value
    return 0


# 30. Counting Bits — independently count set bits in each integer.
def count_bits(n: int) -> List[int]:
    return [bin(value).count("1") for value in range(n + 1)]


# 31. Merge Intervals — repeatedly compare all pairs and merge overlaps.
def merge_intervals(intervals: List[List[int]]) -> List[List[int]]:
    current = [interval[:] for interval in intervals]
    merged = True
    while merged:
        merged = False
        for i in range(len(current)):
            for j in range(i + 1, len(current)):
                a, b = current[i], current[j]
                if a[0] <= b[1] and b[0] <= a[1]:
                    a[0] = min(a[0], b[0])
                    a[1] = max(a[1], b[1])
                    current.pop(j)
                    merged = True
                    break
            if merged:
                break
    return sorted(current, key=lambda interval: interval[0])


# 32. Number of Connected Components — DFS from each unvisited node.
def count_components(n: int, edges: List[List[int]]) -> int:
    graph = [[] for _ in range(n)]
    for first, second in edges:
        graph[first].append(second)
        graph[second].append(first)
    visited = [False] * n
    components = 0
    for start in range(n):
        if visited[start]:
            continue
        components += 1
        stack = [start]
        visited[start] = True
        while stack:
            node = stack.pop()
            for neighbor in graph[node]:
                if not visited[neighbor]:
                    visited[neighbor] = True
                    stack.append(neighbor)
    return components


# 33. Course Schedule — DFS cycle detection; already O(V+E) on adjacency lists.
def can_finish(num_courses: int, prerequisites: List[List[int]]) -> bool:
    graph = [[] for _ in range(num_courses)]
    for course, prerequisite in prerequisites:
        graph[prerequisite].append(course)
    state = [0] * num_courses  # 0 unseen, 1 active, 2 complete

    def has_cycle(node: int) -> bool:
        if state[node] == 1:
            return True
        if state[node] == 2:
            return False
        state[node] = 1
        for neighbor in graph[node]:
            if has_cycle(neighbor):
                return True
        state[node] = 2
        return False

    for course in range(num_courses):
        if has_cycle(course):
            return False
    return True


# 34. Rotting Oranges — simulate each minute and rescan the entire grid.
def oranges_rotting(grid: List[List[int]]) -> int:
    rows = len(grid)
    cols = len(grid[0]) if rows else 0
    fresh = sum(cell == 1 for row in grid for cell in row)
    minutes = 0
    directions = ((1, 0), (-1, 0), (0, 1), (0, -1))

    while fresh:
        to_rot = []
        for row in range(rows):
            for col in range(cols):
                if grid[row][col] != 2:
                    continue
                for dr, dc in directions:
                    nr, nc = row + dr, col + dc
                    if 0 <= nr < rows and 0 <= nc < cols and grid[nr][nc] == 1:
                        to_rot.append((nr, nc))
        if not to_rot:
            return -1
        for row, col in to_rot:
            if grid[row][col] == 1:
                grid[row][col] = 2
                fresh -= 1
        minutes += 1
    return minutes


# 35. Network Delay Time — Bellman-Ford relaxation, O(V*E).
def network_delay_time(times: List[List[int]], n: int, source: int) -> int:
    infinity = 10**18
    distance = [infinity] * (n + 1)
    distance[source] = 0
    for _ in range(n - 1):
        changed = False
        for start, end, weight in times:
            if distance[start] != infinity and distance[start] + weight < distance[end]:
                distance[end] = distance[start] + weight
                changed = True
        if not changed:
            break
    if any(distance[node] == infinity for node in range(1, n + 1)):
        return -1
    return max(distance[1:])


# 36. Longest Increasing Subsequence — enumerate every subsequence (small n only).
def length_of_lis(nums: List[int]) -> int:
    best = 0
    for mask in range(1 << len(nums)):
        previous = None
        length = 0
        increasing = True
        for index, value in enumerate(nums):
            if mask & (1 << index):
                if previous is not None and value <= previous:
                    increasing = False
                    break
                previous = value
                length += 1
        if increasing:
            best = max(best, length)
    return best


# 37. Unique Paths — plain recursive branching; exponential baseline.
def unique_paths(m: int, n: int) -> int:
    def paths(row: int, col: int) -> int:
        if row == m - 1 and col == n - 1:
            return 1
        if row >= m or col >= n:
            return 0
        return paths(row + 1, col) + paths(row, col + 1)
    return paths(0, 0)


# 38. Partition Equal Subset Sum — recursively include or skip each value.
def can_partition(nums: List[int]) -> bool:
    total = sum(nums)
    if total % 2:
        return False
    target = total // 2

    def choose(index: int, remaining: int) -> bool:
        if remaining == 0:
            return True
        if index == len(nums) or remaining < 0:
            return False
        return (
            choose(index + 1, remaining - nums[index])
            or choose(index + 1, remaining)
        )

    return choose(0, target)


# 39. Min Cost to Connect Points — O(n^2) Prim on the dense complete graph.
# For this graph representation it is already a strong baseline, not a naive exponential search.
def min_cost_connect_points(points: List[List[int]]) -> int:
    n = len(points)
    if n <= 1:
        return 0
    used = [False] * n
    best_edge = [float("inf")] * n
    best_edge[0] = 0
    total_cost = 0

    for _ in range(n):
        chosen = -1
        for index in range(n):
            if not used[index] and (chosen == -1 or best_edge[index] < best_edge[chosen]):
                chosen = index
        used[chosen] = True
        total_cost += best_edge[chosen]
        for neighbor in range(n):
            if not used[neighbor]:
                distance = (
                    abs(points[chosen][0] - points[neighbor][0])
                    + abs(points[chosen][1] - points[neighbor][1])
                )
                best_edge[neighbor] = min(best_edge[neighbor], distance)
    return total_cost
