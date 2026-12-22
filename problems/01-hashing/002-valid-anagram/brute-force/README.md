# Brute-Force Walkthrough — Valid Anagram

**Pattern:** Character sorting / frequency comparison  
**LeetCode:** [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/)

## Baseline

If the strings have different lengths, they cannot be anagrams. Otherwise, copy both strings into character arrays, sort both arrays, and compare them.

## Dry run

s = "anagram", t = "nagaram"

| Step | s characters | t characters | Action |
|---|---|---|---|
| 1 | a n a g r a m | n a g a r a m | Convert to arrays |
| 2 | a a a g m n r | a a a g m n r | Sort both |
| 3 | equal | equal | Return true |

For "rat" and "car", sorted strings are "art" and "acr", so return false.

## Complexity

- Time: O(n log n) for sorting.
- Extra space: O(n) for character copies, depending on implementation.

## Optimized comparison

The main branch counts each character in a fixed frequency array in O(n) time.

- [Optimized explanation](../README.md)
- [Brute-force Java](java/BruteForce076.java)
- [Brute-force Python](python/brute_force.py)

Implement it once without looking, then compare the sorted arrays with the frequency-array invariant.
