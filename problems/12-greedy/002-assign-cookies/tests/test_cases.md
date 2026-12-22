# Assign Cookies — Test Cases

| greed | cookies | Expected satisfied children |
|---|---|---:|
| [1,2,3] | [1,1] | 1 |
| [1,2] | [1,2,3] | 2 |
| [1,2] | [] | 0 |
| [2,3] | [1,1,2] | 1 |
| [] | [1,2] | 0 |

One cookie can satisfy at most one child.
