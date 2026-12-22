from collections import defaultdict

def group_anagrams(words: list[str]) -> list[list[str]]:
    groups_by_key: dict[str, list[str]] = defaultdict(list)

    for word in words:
        key = "".join(sorted(word))
        groups_by_key[key].append(word)

    return list(groups_by_key.values())

