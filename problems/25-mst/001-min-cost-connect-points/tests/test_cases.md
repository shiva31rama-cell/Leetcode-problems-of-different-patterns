# Min Cost to Connect Points — Test Cases

| Points | Expected minimum cost |
|---|---:|
| [[0,0],[2,2],[3,10],[5,2],[7,0]] | 20 |
| [[3,12],[-2,5],[-4,1]] | 18 |
| [[0,0]] | 0 |
| [[0,0],[1,1]] | 2 |

Use Manhattan distance: |x1-x2| + |y1-y2|. Every point must be connected, and cycles are unnecessary in a minimum spanning tree.
