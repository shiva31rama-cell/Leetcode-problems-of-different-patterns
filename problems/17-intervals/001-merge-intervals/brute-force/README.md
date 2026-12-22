# Brute-Force Walkthrough — Merge Intervals

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Repeated pairwise merging

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

Compare interval pairs; when two overlap, replace them with their union and repeat until no pair overlaps. A simple implementation may rebuild the list repeatedly.

## 2. Dry run

[[1,3],[2,6],[8,10]]. Merge [1,3] and [2,6] into [1,6]; [8,10] stays separate.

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

O(n²) or worse with repeated rebuilding; O(n) space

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

