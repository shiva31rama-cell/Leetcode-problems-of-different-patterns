def sum_array(numbers: list[int]) -> int:
    total = 0

    for index in range(len(numbers)):
        total += numbers[index]

    return total


def count_even_numbers(numbers: list[int]) -> int:
    count = 0

    for value in numbers:
        if value % 2 == 0:
            count += 1

    return count


def reversed_copy(numbers: list[int]) -> list[int]:
    reversed_values = []

    for index in range(len(numbers) - 1, -1, -1):
        reversed_values.append(numbers[index])

    return reversed_values


def is_palindrome(text: str) -> bool:
    left = 0
    right = len(text) - 1

    while left < right:
        left_character = text[left].lower()
        right_character = text[right].lower()

        if left_character != right_character:
            return False

        left += 1
        right -= 1

    return True


def factorial(number: int) -> int:
    if number < 0:
        raise ValueError("Factorial is undefined for negative numbers.")

    if number <= 1:
        return 1

    return number * factorial(number - 1)


if __name__ == "__main__":
    values = [4, 7, 2, 9]

    print("Sum:", sum_array(values))
    print("Even count:", count_even_numbers(values))
    print("Palindrome:", is_palindrome("Level"))
    print("Factorial 5:", factorial(5))
