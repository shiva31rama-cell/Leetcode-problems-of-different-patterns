# Brute-Force Walkthrough — Binary Tree Level Order Traversal

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Repeated depth traversal

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

For each depth d from 0 to tree height, traverse the tree recursively and collect only nodes at depth d.

## 2. Dry run

Tree root 3 with children 9 and 20. Depth 0 gives [3]; depth 1 gives [9,20]; collect levels in order.

## 3. Pseudocode

```text
Read the input
Set up the simplest state needed
Try the candidates / choices one by one
Check the required condition directly
Record the best valid answer or count
Return the result
```

For this specific problem, replace the generic steps with the exact loops, recursion choices, graph visits or state transitions described above. Do not skip a dry run before coding.

## 4. Complexity

O(nh) time in a simple repeated traversal; O(h) recursion

## 5. Compare with the optimized solution

- Optimized explanation: [../README.md](../README.md)
- Java source: [../java](../java)
- Python source: [../python](../python)

Ask yourself: what repeated work does the optimized version remove? Which data structure or invariant makes that possible?

## 6. Implementation drill

1. Close the optimized source file.
2. Implement this baseline in Java or Python without copying.
3. Trace the exact input above using a table.
4. Run a boundary case and one edge case.
5. State the time and auxiliary-space complexity aloud.
6. Then open the optimized implementation and compare.

