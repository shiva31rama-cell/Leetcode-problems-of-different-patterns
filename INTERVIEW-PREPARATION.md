# Placement Interview Preparation Guide

This guide turns the repository into demonstrable interview preparation rather than a folder of code.

## 1. A reliable interview answer structure

1. **Clarify:** What are the input limits? Can values be negative? Are duplicates allowed? Is the input sorted? Can there be no answer?
2. **Baseline:** Describe the straightforward solution and its complexity.
3. **Bottleneck:** Identify which repeated operation makes the baseline slow.
4. **Pattern:** Name the data structure or pattern that removes that bottleneck.
5. **Invariant/state:** State exactly what remains true during the algorithm.
6. **Walkthrough:** Dry-run one normal case and one edge case.
7. **Correctness:** Explain why no valid answer is missed and why returned output is valid.
8. **Complexity:** State time and auxiliary space, including sorting or recursion costs.
9. **Trade-off:** Mention why this approach is preferable and when it would not apply.

## 2. Pattern recognition prompts

| Signal | Pattern to investigate | Question |
|---|---|---|
| Pair/complement/duplicate/frequency | Hash map or set | Can I avoid scanning earlier elements repeatedly? |
| Sorted sequence / pair at both ends | Two pointers | What movement preserves the possibility of a solution? |
| Contiguous range / substring | Sliding window or prefix sum | Is the window condition monotonic, or do I need prefix frequencies? |
| Repeated range sum | Prefix sum / Fenwick / Segment Tree | Are there updates between queries? |
| Monotonic condition / sorted search space | Binary search on answer | Can feasibility be checked efficiently? |
| Next greater/smaller | Monotonic stack | Which unresolved elements become resolved now? |
| Top K / repeated min or max | Heap or Quickselect | Do I need all sorted elements or only K? |
| Dependencies | Topological sort | Is the dependency graph a DAG? |
| Connectivity under merges | Union-Find | Do I only need component membership and merges? |
| Minimum steps in unweighted graph | BFS | Does each edge have equal cost? |
| Non-negative weighted shortest path | Dijkstra | Can a settled shortest distance ever improve? |
| Choices with constraints | Backtracking | What is the choice, constraint and undo operation? |
| Repeated overlapping subproblems | Dynamic programming | What state fully describes a subproblem? |

These are prompts, not automatic rules. Confirm the choice from constraints and required output.

## 3. Explain complexity correctly

Distinguish time complexity, auxiliary space and output space. Remember hidden costs: sorting is usually O(n log n), recursion uses call-stack space, and heap operations are typically O(log n).

## 4. Interview follow-ups

Prepare answers for: Can memory be reduced? What if values are negative or duplicated? What if data arrives as a stream? What changes with frequent updates? Can you return indices rather than values? How would you test large inputs? Can you prove the greedy choice or DP transition?

## 5. A 6-week preparation sequence

| Week | Focus | Expected output |
|---|---|---|
| 1 | Arrays, strings, hashing, two pointers | Explain and solve foundational patterns |
| 2 | Sliding window, prefix sum, binary search, stacks | Recognize range and ordering patterns |
| 3 | Linked lists, trees, heaps, intervals | Implement traversal and selection patterns |
| 4 | Graphs, BFS/DFS, DSU, topological sort, shortest paths | Explain connectivity and path algorithms |
| 5 | Recursion, backtracking, greedy, DP | Define state and transition without memorizing |
| 6 | Advanced topics and mixed mocks | Solve unseen mixed problems and explain trade-offs |

Adapt the schedule to your actual baseline; do not skip foundations to match the calendar.

## 6. Practice session checklist

Before: read constraints, clarify assumptions, identify likely failure cases.

During: state the baseline, explain optimization before coding, use meaningful names and test manually.

After: record the mistake, re-solve without notes after 1, 3 and 7 days, and update the tracker only after independent performance.

## 7. Honest resume / interview positioning

Describe this repository as a **self-directed DSA pattern-learning and implementation repository with Java/Python tracks, problem explanations, selected tests, visual walkthroughs and CI checks**.

Do not claim every listed problem was solved independently, all modules have complete test suites, CI proves algorithmic correctness for every solution, or mastery from code presence alone. A credible explanation of scope and limitations is stronger than an inflated claim.
