# Course Schedule — Test Cases

| Courses | Prerequisites | Expected |
|---:|---|---|
| 2 | [[1,0]] | true |
| 2 | [[1,0],[0,1]] | false |
| 3 | [[1,0],[2,1]] | true |
| 1 | [] | true |
| 0 | [] | true |

A directed cycle means there is no valid order in which all courses can be completed.
