# Implement Trie — Test Cases

Operations and expected results:

```text
insert("apple")
search("apple")   -> true
search("app")     -> false
startsWith("app") -> true
insert("app")
search("app")     -> true
startsWith("appl")-> true
search("banana")  -> false
```

The end-of-word marker is distinct from a node merely existing as a prefix.
