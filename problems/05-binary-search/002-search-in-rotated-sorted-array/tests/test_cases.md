# Search in Rotated Sorted Array — Test Cases

| Case | Input | Expected index |
|---|---|---:|
| Left sorted half | [4,5,6,7,0,1,2], target=5 | 1 |
| Right sorted half | [4,5,6,7,0,1,2], target=0 | 4 |
| Missing | [4,5,6,7,0,1,2], target=3 | -1 |
| Two elements | [3,1], target=1 | 1 |
| Single element | [1], target=0 | -1 |

The classic LeetCode 33 version assumes distinct values. Duplicate values require a modified approach.
