def brute_force(first: str, second: str) -> bool:
    if len(first) != len(second):
        return False

    first_characters = sorted(first)
    second_characters = sorted(second)

    return first_characters == second_characters

