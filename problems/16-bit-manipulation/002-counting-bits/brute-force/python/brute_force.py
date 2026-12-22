def brute_force(n: int) -> list[int]:
    answer = []

    for value in range(n + 1):
        current = value
        bit_count = 0

        while current > 0:
            bit_count += current % 2
            current //= 2

        answer.append(bit_count)

    return answer

