# Binary Search — Test Cases

| Case | Input | Expected index |
|---|---|---:|
| Found in middle | [1,2,3,4,5], target=4 | 3 |
| Missing | [1,2,3,4,5], target=9 | -1 |
| Single found | [7], target=7 | 0 |
| Single missing | [7], target=2 | -1 |
| Empty array | [], target=2 | -1 |

The input must be sorted. Return any valid matching index if duplicates exist, unless a stricter variant asks for the first/last position.
