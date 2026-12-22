# Subarray Sum Equals K — Test Cases

| Case | Input | Expected count |
|---|---|---:|
| Standard | nums=[1,1,1], k=2 | 2 |
| Negative values | nums=[1,-1,0], k=0 | 3 |
| Multiple ranges | nums=[3,4,7,2,-3,1,4,2], k=7 | 4 |
| No match | nums=[1,2,3], k=10 | 0 |
| Empty | nums=[], k=0 | 0 |

Count every contiguous range. Negative values are valid; this is why a plain positive-only sliding window is not sufficient.
