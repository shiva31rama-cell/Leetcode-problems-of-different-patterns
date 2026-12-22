# Brute-Force Walkthrough — Longest Consecutive Sequence

**Pattern:** Repeated linear search  
**LeetCode:** [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/)

## Baseline

For every array value, linearly search for its predecessor. If the predecessor is absent, this value begins a sequence. Repeatedly scan the array to check whether the next consecutive value exists.

## Dry run

Input: [100,4,200,1,3,2]

- 100 has no predecessor; sequence length = 1.
- 4 has predecessor 3; skip it as a start.
- 200 has no predecessor; sequence length = 1.
- 1 has no predecessor; find 2, then 3, then 4; length = 4.
- 3 and 2 have predecessors, so skip them as starts.
- Return 4.

## Complexity

- Time: O(n²) worst case because each membership search scans the input.
- Extra space: O(1).

## Optimized comparison

The main branch builds a hash set and expands only from values whose predecessor is absent. Expected time becomes O(n), with O(n) extra space.

- [Optimized explanation](../README.md)
- [Brute-force Java](java/BruteForce078.java)
- [Brute-force Python](python/brute_force.py)

Write the repeated linear-search helper yourself before checking either source file.
