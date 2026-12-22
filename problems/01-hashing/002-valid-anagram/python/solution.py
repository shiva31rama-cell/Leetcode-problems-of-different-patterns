def is_anagram(first: str, second: str) -> bool:
    if len(first) != len(second):
        return False

    frequency = [0] * 26

    for first_character, second_character in zip(first, second):
        frequency[ord(first_character) - ord("a")] += 1
        frequency[ord(second_character) - ord("a")] -= 1

    return all(count == 0 for count in frequency)

