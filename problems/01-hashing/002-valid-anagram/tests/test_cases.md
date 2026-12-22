# Valid Anagram — Test Cases

| Case | s | t | Expected |
|---|---|---|---|
| Standard | "anagram" | "nagaram" | true |
| Different counts | "rat" | "car" | false |
| Repeated letters | "aacc" | "ccac" | false |
| Same string | "listen" | "listen" | true |
| Different lengths | "ab" | "a" | false |

The standard LeetCode problem uses lowercase English letters. Test repeated characters carefully; matching only the set of distinct letters is insufficient.
