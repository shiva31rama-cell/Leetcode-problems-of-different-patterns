def brute_force(text: str) -> bool:
    remaining = text

    while True:
        updated = (
            remaining
            .replace("()", "")
            .replace("[]", "")
            .replace("{}", "")
        )
        if updated == remaining:
            break
        remaining = updated

    return remaining == ""

