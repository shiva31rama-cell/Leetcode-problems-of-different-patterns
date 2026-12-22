# Group Anagrams — Test Cases

| Case | Input | Expected groups (order-independent) |
|---|---|---|
| Standard | ["eat","tea","tan","ate","nat","bat"] | ["eat","tea","ate"], ["tan","nat"], ["bat"] |
| Empty string | [""] | [[""]] |
| Single word | ["a"] | [["a"]] |
| Repeated letters | ["aab","aba","baa","abb"] | ["aab","aba","baa"], ["abb"] |
| Multiple empty strings | ["",""] | [["",""]] |

Validate groups by comparing sets of words and groups; the platform does not require a particular ordering.
