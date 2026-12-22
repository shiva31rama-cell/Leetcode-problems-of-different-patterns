def brute_force(temperatures: list[int]) -> list[int]:
    answer = [0] * len(temperatures)

    for day in range(len(temperatures)):
        for future in range(day + 1, len(temperatures)):
            if temperatures[future] > temperatures[day]:
                answer[day] = future - day
                break

    return answer

