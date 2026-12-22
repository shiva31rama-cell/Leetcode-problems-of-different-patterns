# Brute-Force Walkthrough — Maximum Depth of Binary Tree

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Recursive height

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

Recursively compute left and right subtree heights and return 1+max(left,right). This simple recursive baseline is already O(n), which is asymptotically optimal because every node may need inspection.

## 2. Dry run

Root 3 has children 9 and 20; 20 has children 15 and 7. Leaves have height 1, node 20 has height 2, root height=3.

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

O(n) time, O(h) recursion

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

