class BruteForceWordDictionary:
    def __init__(self) -> None:
        self.words: list[str] = []

    def add_word(self, word: str) -> None:
        self.words.append(word)

    def search(self, pattern: str) -> bool:
        for word in self.words:
            if len(word) != len(pattern):
                continue

            matches = all(
                expected == "." or expected == actual
                for expected, actual in zip(pattern, word)
            )
            if matches:
                return True

        return False

