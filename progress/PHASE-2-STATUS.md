# Phase 2 — Core Pattern Modules

## Repository implementation status

The repository contains representative core pattern folders and Java/Python implementations for most of the learning sequence. The earlier label "core set complete" is a curriculum milestone, not a statement that every planned core problem has been implemented or independently mastered.

| Pattern group | Representative path | Inventory note |
|---|---|---|
| Hashing | `problems/01-hashing/` | Two Sum, Valid Anagram, Group Anagrams and Longest Consecutive Sequence exist in Java/Python |
| Two pointers | `problems/02-two-pointers/` | Two Sum II and 3Sum exist |
| Sliding window | `problems/03-sliding-window/` | Two representative problems exist |
| Prefix sum | `problems/04-prefix-sum/` | Subarray Sum Equals K exists |
| Binary search | `problems/05-binary-search/` | Basic and rotated search exist |
| Stack | `problems/06-stack/` | Min Stack uses legacy filenames |
| Monotonic stack | `problems/07-monotonic-stack/` | Daily Temperatures and Next Greater exist |
| Linked list | `problems/08-linked-list/` | Cycle and reversal exist |
| Trees | `problems/09-trees/` | BFS and DFS examples exist |
| Graphs | `problems/10-graphs/` | Islands and Provinces exist |
| Heap | `problems/11-heap/`, `problems/11-heaps/` | Naming inconsistency retained for compatibility |
| Greedy | `problems/12-greedy/` | Jump Game and Assign Cookies exist |
| Backtracking | `problems/13-backtracking/` | Subsets and Permutations exist |
| Dynamic programming | `problems/14-dynamic-programming/` | House Robber and Coin Change exist |
| Trie | `problems/15-trie/` | Trie and Word Search variant exist |
| Bit manipulation | `problems/16-bit-manipulation/` | Single Number and Counting Bits exist |

## What remains for a genuinely complete core course

- Normalize legacy names carefully without breaking LeetCode signatures or references.
- Expand executable correctness tests beyond the first nine core Python problems. All 78 `tests/test_cases.md` files are documented test vectors, but the entire catalogue is not yet automatically executed by CI.
- Add a mixed-pattern assessment that does not reveal the pattern.
- Continue expanding problem coverage only when a new module teaches a genuinely different technique.


## Learner progress

Personal completion is recorded only in `progress/LEARNING_TRACKER.md`. Do not infer learner mastery from repository file presence.
