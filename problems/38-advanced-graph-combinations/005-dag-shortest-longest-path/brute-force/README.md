# Brute-Force Walkthrough — DAG Shortest / Longest Paths

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Repeated edge relaxation

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

Initialize distances from source and repeatedly relax all edges up to V-1 rounds, using min or max depending on the task.

## 2. Dry run

Edges 0→1=2, 0→2=5, 1→2=1. Relaxing 1→2 improves distance to 2 from 5 to 3.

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

O(VE) time, O(V) space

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

