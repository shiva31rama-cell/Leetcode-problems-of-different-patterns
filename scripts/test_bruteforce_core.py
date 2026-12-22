"""Runtime checks for selected brute-force Python baselines.

Run from the repository root on the brute-force-and-dry-run branch:
    python scripts/test_bruteforce_core.py

The point is to prove the baseline produces the expected result before comparing
its complexity and state changes with the optimized implementation.
"""

from __future__ import annotations

import importlib.util
import unittest
from pathlib import Path
from types import ModuleType

ROOT = Path(__file__).resolve().parents[1]


def load_baseline(relative_path: str, module_name: str) -> ModuleType:
    source_path = ROOT / relative_path
    if not source_path.is_file():
        raise FileNotFoundError(f"Missing brute-force source: {source_path}")

    spec = importlib.util.spec_from_file_location(module_name, source_path)
    if spec is None or spec.loader is None:
        raise ImportError(f"Could not load baseline source: {source_path}")

    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


def baseline(folder: str, module_name: str) -> ModuleType:
    return load_baseline(
        f"problems/{folder}/brute-force/python/brute_force.py",
        module_name,
    )


class BruteForceCoreTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        cls.two_sum = baseline("01-hashing/001-two-sum", "brute_two_sum")
        cls.valid_anagram = baseline("01-hashing/002-valid-anagram", "brute_anagram")
        cls.group_anagrams = baseline("01-hashing/003-group-anagrams", "brute_groups")
        cls.longest_consecutive = baseline(
            "01-hashing/004-longest-consecutive-sequence",
            "brute_consecutive",
        )
        cls.two_sum_ii = baseline("02-two-pointers/001-two-sum-ii", "brute_two_sum_ii")
        cls.three_sum = baseline("02-two-pointers/002-3sum", "brute_three_sum")
        cls.longest_substring = baseline(
            "03-sliding-window/001-longest-substring-without-repeating-characters",
            "brute_longest_substring",
        )
        cls.minimum_subarray = baseline(
            "03-sliding-window/002-minimum-size-subarray-sum",
            "brute_minimum_subarray",
        )
        cls.subarray_sum = baseline(
            "04-prefix-sum/001-subarray-sum-equals-k",
            "brute_subarray_sum",
        )
        cls.binary_search = baseline("05-binary-search/001-binary-search", "brute_binary")
        cls.rotated_search = baseline(
            "05-binary-search/002-search-in-rotated-sorted-array",
            "brute_rotated",
        )
        cls.valid_parentheses = baseline(
            "06-stack/001-valid-parentheses",
            "brute_parentheses",
        )
        cls.minimum_stack = baseline("06-stack/002-min-stack", "brute_min_stack")
        cls.daily_temperatures = baseline(
            "07-monotonic-stack/001-daily-temperatures",
            "brute_temperatures",
        )

    def test_two_sum_baseline(self) -> None:
        self.assertEqual(self.two_sum.brute_force([2, 7, 11, 15], 9), [0, 1])
        self.assertEqual(self.two_sum.brute_force([3, 3], 6), [0, 1])

    def test_valid_anagram_baseline(self) -> None:
        self.assertTrue(self.valid_anagram.brute_force("anagram", "nagaram"))
        self.assertFalse(self.valid_anagram.brute_force("aacc", "ccac"))

    def test_group_anagrams_baseline(self) -> None:
        groups = self.group_anagrams.brute_force(
            ["eat", "tea", "tan", "ate", "nat", "bat"]
        )
        normalized = {tuple(sorted(group)) for group in groups}
        self.assertEqual(
            normalized,
            {("ate", "eat", "tea"), ("nat", "tan"), ("bat",)},
        )

    def test_longest_consecutive_baseline(self) -> None:
        self.assertEqual(
            self.longest_consecutive.brute_force([100, 4, 200, 1, 3, 2]),
            4,
        )
        self.assertEqual(self.longest_consecutive.brute_force([]), 0)

    def test_two_sum_ii_baseline(self) -> None:
        self.assertEqual(
            self.two_sum_ii.brute_force([2, 7, 11, 15], 9),
            [1, 2],
        )

    def test_three_sum_baseline(self) -> None:
        result = self.three_sum.brute_force([-1, 0, 1, 2, -1, -4])
        normalized = {tuple(triplet) for triplet in result}
        self.assertEqual(normalized, {(-1, -1, 2), (-1, 0, 1)})

    def test_longest_substring_baseline(self) -> None:
        self.assertEqual(
            self.longest_substring.brute_force("abcabcbb"),
            3,
        )
        self.assertEqual(self.longest_substring.brute_force(""), 0)

    def test_minimum_subarray_baseline(self) -> None:
        self.assertEqual(
            self.minimum_subarray.brute_force(7, [2, 3, 1, 2, 4, 3]),
            2,
        )
        self.assertEqual(self.minimum_subarray.brute_force(4, [1, 1, 1]), 0)

    def test_subarray_sum_baseline(self) -> None:
        self.assertEqual(self.subarray_sum.brute_force([1, 1, 1], 2), 2)
        self.assertEqual(self.subarray_sum.brute_force([1, -1, 0], 0), 3)

    def test_binary_search_baseline(self) -> None:
        self.assertEqual(self.binary_search.brute_force([1, 2, 3, 4], 3), 2)
        self.assertEqual(self.binary_search.brute_force([1, 2, 3], 9), -1)

    def test_rotated_search_baseline(self) -> None:
        self.assertEqual(
            self.rotated_search.brute_force([4, 5, 6, 7, 0, 1, 2], 0),
            4,
        )
        self.assertEqual(self.rotated_search.brute_force([3, 1], 2), -1)

    def test_valid_parentheses_baseline(self) -> None:
        self.assertTrue(self.valid_parentheses.brute_force("{[]}"))
        self.assertFalse(self.valid_parentheses.brute_force("([)]"))
        self.assertTrue(self.valid_parentheses.brute_force(""))

    def test_min_stack_baseline(self) -> None:
        stack = self.minimum_stack.BruteForceMinStack()
        stack.push(-2)
        stack.push(0)
        stack.push(-3)
        self.assertEqual(stack.get_min(), -3)
        stack.pop()
        self.assertEqual(stack.top(), 0)
        self.assertEqual(stack.get_min(), -2)

    def test_daily_temperatures_baseline(self) -> None:
        self.assertEqual(
            self.daily_temperatures.brute_force([73, 74, 75, 71, 69, 72, 76, 73]),
            [1, 1, 4, 2, 1, 1, 0, 0],
        )


if __name__ == "__main__":
    unittest.main(verbosity=2)
