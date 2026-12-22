# Brute-Force Walkthrough — Minimum Size Subarray Sum

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Subarray enumeration

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

For each left index, extend right and accumulate the sum; record the shortest range reaching target. This baseline assumes positive values as in the standard problem.

## 2. Dry run

target=7, nums=[2,3,1,2,4,3]. From left 0, sums become 2,5,6,8; length 4 qualifies. From left 2, [1,2,4] has sum 7 and length 3; from left 4, [4,3] has sum 7 and length 2. Answer=2.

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

O(n²) time, O(1) extra space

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

