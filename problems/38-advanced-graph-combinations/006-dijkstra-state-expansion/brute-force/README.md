# Brute-Force Walkthrough — Dijkstra + State Expansion

**Learning level:** Start here before studying the optimized implementation.  
**Main pattern:** Search the expanded state graph without priority ordering

> This file belongs to the `brute-force-and-dry-run` branch. The normal problem folder contains the optimized implementation.

## 1. Simplest baseline

Represent each location plus extra condition (such as stops, fuel, coupons, or remaining resource) as a state. Enumerate reachable states with repeated relaxation or breadth-first exploration when costs allow.

## 2. Dry run

State=(node, couponUnused). From node 0, a normal edge reaches (1,unused); using the coupon reaches (1,used) at reduced cost. Keep the two states separate.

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

Depends on state count; repeated relaxation O(S·E')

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

