# Brute-Force Walkthrough — Group Anagrams

**Pattern:** Pairwise grouping by sorted character sequences  
**LeetCode:** [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/)

## Baseline

For each string that has not been grouped, sort its characters. Compare it with every later ungrouped string after sorting that string as well. Place all matches into the same group.

## Dry run

Input: ["eat","tea","tan","ate","nat","bat"]

| First word | Sorted key | Matching words |
|---|---|---|
| eat | aet | eat, tea, ate |
| tan | ant | tan, nat |
| bat | abt | bat |

The result is three groups. Their order does not matter.

## Complexity

Let n be the number of words and L the maximum word length.
- Time: O(n² · L log L) in the straightforward pairwise implementation.
- Extra space: O(n · L) for grouped output and temporary sorted keys.

## Optimized comparison

The main branch uses a hash map from a canonical sorted key to a list of words, avoiding comparisons against every other string.

- [Optimized explanation](../README.md)
- [Brute-force Java](java/BruteForce077.java)
- [Brute-force Python](python/brute_force.py)

Try building the first group from scratch before opening the map-based implementation.
