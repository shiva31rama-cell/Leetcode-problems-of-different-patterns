# Minimum Size Subarray Sum — Test Cases

| Case | Input | Expected |
|---|---|---:|
| Standard | target=7, nums=[2,3,1,2,4,3] | 2 |
| No valid window | target=4, nums=[1,1,1,1] | 0 |
| Single item | target=4, nums=[1,4,4] | 1 |
| Full array | target=15, nums=[1,2,3,4,5] | 5 |

The standard variable sliding-window solution assumes all numbers are positive. Do not apply that same shrinking rule blindly to arrays containing negative values.
