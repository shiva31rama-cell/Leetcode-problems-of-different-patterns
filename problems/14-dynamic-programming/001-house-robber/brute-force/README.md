# Brute-Force Walkthrough — House Robber

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Recursive choose/skip

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

At each house, recursively compare skipping it with robbing it and moving two positions forward; do not memoize repeated states.

## 2. Dry run

nums=[2,7,9,3,1]. At 0 choose 2 + best from index 2 (9+1=10) =12, versus skip to best from index 1 (11); answer=12.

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

O(2^n) time, O(n) recursion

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

