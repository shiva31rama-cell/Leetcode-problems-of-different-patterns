class BruteForcePrefixStore:
    def __init__(self) -> None:
        self.words: list[str] = []

    def insert(self, word: str) -> None:
        self.words.append(word)

    def count_prefix(self, prefix: str) -> int:
        return sum(word.startswith(prefix) for word in self.words)

    def delete_one(self, word: str) -> bool:
        try:
            self.words.remove(word)
            return True
        except ValueError:
            return False

