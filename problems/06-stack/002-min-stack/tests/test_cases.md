# Min Stack — Test Cases

Operations and expected results:

| Operations | Expected |
|---|---|
| push(-2), push(0), push(-3), getMin() | -3 |
| After previous sequence: pop(), top(), getMin() | 0, -2 |
| push(2), push(2), pop(), getMin() | 2 |
| push(-5), push(-8), pop(), getMin() | -5 |
| Empty pop/top/getMin | documented exception or platform-defined invalid call |

Duplicate minimum values must be tracked separately. Every push/pop/top/getMin operation should be O(1).
