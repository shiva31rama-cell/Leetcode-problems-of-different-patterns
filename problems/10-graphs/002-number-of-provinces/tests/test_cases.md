# Number of Provinces — Test Cases

| Case | Adjacency matrix | Expected |
|---|---|---:|
| Two groups | [[1,1,0],[1,1,0],[0,0,1]] | 2 |
| All separate | [[1,0,0],[0,1,0],[0,0,1]] | 3 |
| Fully connected | [[1,1],[1,1]] | 1 |
| Single city | [[1]] | 1 |

The matrix is symmetric for the standard undirected-province problem.
