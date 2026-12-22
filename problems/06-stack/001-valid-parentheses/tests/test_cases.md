# Valid Parentheses — Test Cases

| Case | Input | Expected |
|---|---|---|
| Valid mix | "()[]{}" | true |
| Wrong order | "([)]" | false |
| Nested | "{[]}" | true |
| Closing first | "]" | false |
| Unclosed | "(((" | false |
| Empty | "" | true |

The closing bracket must match the most recent unmatched opening bracket.
