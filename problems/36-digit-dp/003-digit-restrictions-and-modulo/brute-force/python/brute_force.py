def brute_force(
    limit: int, allowed_digits: set[int], modulus: int, target_remainder: int
) -> int:
    count = 0

    for value in range(limit + 1):
        if value % modulus != target_remainder:
            continue

        digits = [int(char) for char in str(value)]
        if all(digit in allowed_digits for digit in digits):
            count += 1

    return count

