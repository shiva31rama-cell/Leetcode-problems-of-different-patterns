# Longest Consecutive Sequence — Hash Set

- **LeetCode:** [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/)
- **Take U Forward:** [Longest Consecutive Sequence](https://takeuforward.org/blogs/data-structure-and-algorithm/hashing/longest-consecutive-sequence-in-an-array)
- **Take U Forward YouTube:** [Longest Consecutive Sequence — Brute, Better, Optimal](https://www.youtube.com/watch?v=oO5uLE7EUlM)
- **Pattern:** Hash Set / Sequence Boundary Detection
- **Difficulty:** Medium

## Problem

Given an unsorted array, return the length of the longest sequence of consecutive integer values. The numbers do not need to be adjacent in the original array.

## Recognition clues

- Original array order is irrelevant.
- Values need to be consecutive numerically.
- Duplicates must not increase sequence length.
- The target complexity is O(n).

## Brute-force baseline

For every input value, check whether its predecessor exists by scanning the whole array. If it is a sequence start, repeatedly scan for the next value.

Time: O(n²) in the worst case with straightforward linear membership checks. Extra space: O(1).

## Optimized approach

Insert all values into a HashSet. Only start expanding from a value x when x-1 is absent. Then check x+1, x+2, and so on until the first missing value.

Each distinct value is expanded as part of only one sequence.

## Dry run

Input: [100,4,200,1,3,2,2,5]

Set values: {100,4,200,1,3,2,5}. The only starts are 100, 200 and 1 because 4 has predecessor 3, 3 has predecessor 2, 2 has predecessor 1, and 5 has predecessor 4. Starting at 1 visits 1,2,3,4,5; length=5. Return 5.

## Complexity

- Time: O(n) expected.
- Auxiliary space: O(n) for the set.

## 👁️ Visualize Mode

`Input → State → Action → Invariant → Next State → Output`

The invariant is that only the smallest value of each maximal consecutive sequence can start an expansion. Skipping values with a present predecessor prevents re-counting the same run.

## Common mistakes

- Sorting first and claiming O(n) time.
- Counting duplicates more than once.
- Expanding from every value instead of only sequence starts.
- Failing on negative values.

See [Java](java/Solution.java), [Python](python/solution.py), and [tests](tests/test_cases.md).
