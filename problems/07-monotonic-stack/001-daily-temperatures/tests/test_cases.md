# Daily Temperatures — Test Cases

| Case | Input | Expected |
|---|---|---|
| Standard | [73,74,75,71,69,72,76,73] | [1,1,4,2,1,1,0,0] |
| Strictly decreasing | [80,70,60] | [0,0,0] |
| Strictly increasing | [30,40,50] | [1,1,0] |
| Equal values | [70,70,70] | [0,0,0] |
| One day | [65] | [0] |

Only a strictly warmer future temperature qualifies.
