def brute_force(num_courses: int, prerequisites: list[list[int]]) -> bool:
    used = [False] * num_courses
    order: list[int] = []

    def search() -> bool:
        if len(order) == num_courses:
            rank = {course: index for index, course in enumerate(order)}
            return all(
                rank[required] < rank[course]
                for course, required in prerequisites
            )

        for course in range(num_courses):
            if not used[course]:
                used[course] = True
                order.append(course)
                if search():
                    return True
                order.pop()
                used[course] = False

        return False

    return search()

