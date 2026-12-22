# Valid Anagram — Frequency Counting

- **LeetCode:** [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/)
- **Take U Forward:** [Check if two strings are anagrams](https://takeuforward.org/data-structure/check-if-two-strings-are-anagrams-of-each-other/)
- **Pattern:** Hashing / Frequency Array
- **Difficulty:** Easy

## Problem

Given two strings, return true when one can be rearranged to form the other. Both strings must contain exactly the same characters with the same frequencies.

## Recognition clues

- Character order does not matter.
- Character counts do matter.
- Both strings must have equal lengths.

## Brute-force baseline

Sort both strings and compare the sorted results. Sorting puts the same characters into the same order.

Time: O(n log n). Extra space: O(n) if sorting copies are created.

## Optimized approach

Because the standard LeetCode constraint uses lowercase English letters, maintain a fixed array of 26 counters. Increment for each character in the first string and decrement for each character in the second. If all counts return to zero, the strings are anagrams.

## Dry run

s = "anagram", t = "nagaram"

The count of 'a' is increased twice in s and decreased twice in t. The same cancellation happens for every other character. All 26 counts end at zero, so return true.

For s = "rat", t = "car", the count for 'r' and 't' does not balance with 'c', so return false.

## Complexity

- Time: O(n)
- Auxiliary space: O(1), because the counter array always has 26 entries.

## 👁️ Visualize Mode

`Input → State → Action → Invariant → Next State → Output`

The invariant is that each counter equals the number of occurrences in s seen so far minus the number seen in t. A zero-filled final array means every character frequency matches.

## Common mistakes

- Checking only that the strings contain the same distinct characters.
- Forgetting repeated letters.
- Ignoring the equal-length check.
- Using a 26-element array when the problem's character constraints are broader than lowercase English letters.

See [Java](java/Solution.java), [Python](python/solution.py), and [tests](tests/test_cases.md).
