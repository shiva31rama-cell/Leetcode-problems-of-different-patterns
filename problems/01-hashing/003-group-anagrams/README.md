# Group Anagrams — Hash Map with Canonical Keys

- **LeetCode:** [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/)
- **Take U Forward:** [Striver's A2Z DSA Sheet](https://takeuforward.org/prep-hub/strivers-a2z-dsa-sheet) · [Take U Forward video library](https://www.youtube.com/@takeUforward/playlists)
- **Pattern:** Hashing + String Sorting / Frequency Signature
- **Difficulty:** Medium

## Problem

Group strings that contain exactly the same characters with the same frequencies. The order of groups and the order of words inside each group do not matter.

## Recognition clues

- Different strings can represent the same character multiset.
- Repeated characters matter.
- A canonical representation can be used as a hash-map key.

## Brute-force baseline

For each ungrouped string, compare it with every later ungrouped string after sorting both strings. Place matching strings into the same group.

Worst-case time: O(n² · L log L), where n is the number of strings and L is the maximum string length.

## Optimized approach

Sort the characters of each word to create a canonical key. Words with the same sorted key are anagrams, so append them to the same hash-map bucket.

Time: O(n · L log L) expected. Extra space: O(n · L) for keys and grouped output.

For lowercase-only strings, a 26-counter signature can reduce the per-word key construction to O(L).

## Dry run

Input: ["eat","tea","tan","ate","nat","bat"]

| Word | Sorted key | Group |
|---|---|---|
| eat | aet | 1 |
| tea | aet | 1 |
| tan | ant | 2 |
| ate | aet | 1 |
| nat | ant | 2 |
| bat | abt | 3 |

Output groups: [["eat","tea","ate"],["tan","nat"],["bat"]]. Group order may vary.

## Complexity

Let n be the number of words and L the maximum word length.
- Time: O(n · L log L) expected with sorted-string keys.
- Auxiliary space: O(n · L), excluding returned output if the platform distinguishes it.

## 👁️ Visualize Mode

`Input → State → Action → Invariant → Next State → Output`

The map invariant is: every key is the sorted representation of the characters in all words stored in its bucket. Therefore two words share a bucket exactly when their sorted character sequences match.

## Common mistakes

- Comparing only word lengths.
- Forgetting repeated letters.
- Assuming output order is fixed.
- Using a non-canonical key that depends on original character order.

See [Java](java/Solution.java), [Python](python/solution.py), and [tests](tests/test_cases.md).
