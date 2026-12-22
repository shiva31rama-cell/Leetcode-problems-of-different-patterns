class BruteForceMinStack:
    def __init__(self) -> None:
        self.values: list[int] = []

    def push(self, value: int) -> None:
        self.values.append(value)

    def pop(self) -> None:
        if not self.values:
            raise IndexError("Stack is empty")
        self.values.pop()

    def top(self) -> int:
        if not self.values:
            raise IndexError("Stack is empty")
        return self.values[-1]

    def get_min(self) -> int:
        if not self.values:
            raise IndexError("Stack is empty")
        return min(self.values)

