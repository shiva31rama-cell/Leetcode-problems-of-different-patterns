# Linked List Cycle — Test Cases

| Case | List structure | Expected |
|---|---|---|
| Cycle at index 1 | 3 → 2 → 0 → -4, last node points to node 2 | true |
| No cycle | 1 → 2 → 3 → null | false |
| Self-loop | 1 → node 1 | true |
| Empty | null | false |
| Single node | 1 → null | false |

Compare node references, not only node values. Two different nodes may contain the same value.
