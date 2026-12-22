"""Executable smoke tests for selected foundational Python solutions.

Run from the repository root:
    python scripts/test_core_solutions.py

These tests cover selected high-priority patterns. They do not yet exercise all
78 problems or replace the per-problem test-case documentation.
"""

from __future__ import annotations

import importlib.util
import unittest
from pathlib import Path
from types import ModuleType

ROOT = Path(__file__).resolve().parents[1]


def load_solution(relative_path: str, module_name: str) -> ModuleType:
    """Load one problem's Python solution without changing its folder structure."""
    source_path = ROOT / relative_path
    if not source_path.is_file():
        raise FileNotFoundError(f"Missing solution source: {source_path}")

    spec = importlib.util.spec_from_file_location(module_name, source_path)
    if spec is None or spec.loader is None:
        raise ImportError(f"Could not load Python module: {source_path}")

    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


class CoreSolutionTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        cls.two_sum = load_solution(
            "problems/01-hashing/001-two-sum/python/solution.py",
            "two_sum_solution",
        ).Solution()

        cls.valid_anagram = load_solution(
            "problems/01-hashing/002-valid-anagram/python/solution.py",
            "valid_anagram_solution",
        )

        cls.group_anagrams = load_solution(
            "problems/01-hashing/003-group-anagrams/python/solution.py",
            "group_anagrams_solution",
        )

        cls.longest_consecutive = load_solution(
            "problems/01-hashing/004-longest-consecutive-sequence/python/solution.py",
            "longest_consecutive_solution",
        )

        cls.two_sum_ii = load_solution(
            "problems/02-two-pointers/001-two-sum-ii/python/solution.py",
            "two_sum_ii_solution",
        ).Solution()

        cls.three_sum = load_solution(
            "problems/02-two-pointers/002-3sum/python/solution.py",
            "three_sum_solution",
        ).Solution()

        cls.longest_substring = load_solution(
            "problems/03-sliding-window/001-longest-substring-without-repeating-characters/python/solution.py",
            "longest_substring_solution",
        ).Solution()

        cls.minimum_subarray = load_solution(
            "problems/03-sliding-window/002-minimum-size-subarray-sum/python/solution.py",
            "minimum_subarray_solution",
        ).Solution()

        cls.subarray_sum = load_solution(
            "problems/04-prefix-sum/001-subarray-sum-equals-k/python/solution.py",
            "subarray_sum_solution",
        ).Solution()

    def test_two_sum(self) -> None:
        self.assertEqual(self.two_sum.twoSum([2, 7, 11, 15], 9), [0, 1])
        self.assertEqual(self.two_sum.twoSum([3, 3], 6), [0, 1])
        self.assertEqual(self.two_sum.twoSum([1, 2], 9), [])

    def test_valid_anagram(self) -> None:
        self.assertTrue(self.valid_anagram.is_anagram("anagram", "nagaram"))
        self.assertFalse(self.valid_anagram.is_anagram("rat", "car"))
        self.assertFalse(self.valid_anagram.is_anagram("aacc", "ccac"))

    def test_group_anagrams(self) -> None:
        groups = self.group_anagrams.group_anagrams(
            ["eat", "tea", "tan", "ate", "nat", "bat"]
        )
        normalized = {tuple(sorted(group)) for group in groups}
        expected = {
            ("ate", "eat", "tea"),
            ("nat", "tan"),
            ("bat",),
        }
        self.assertEqual(normalized, expected)

    def test_longest_consecutive(self) -> None:
        self.assertEqual(
            self.longest_consecutive.longest_consecutive(
                [100, 4, 200, 1, 3, 2, 2, 5]
            ),
            5,
        )
        self.assertEqual(self.longest_consecutive.longest_consecutive([]), 0)
        self.assertEqual(
            self.longest_consecutive.longest_consecutive([-2, -1, 0, 1, 4]),
            4,
        )

    def test_two_sum_ii(self) -> None:
        self.assertEqual(self.two_sum_ii.twoSum([2, 7, 11, 15], 9), [1, 2])
        self.assertEqual(self.two_sum_ii.twoSum([-1, 0], -1), [1, 2])

    def test_three_sum(self) -> None:
        result = self.three_sum.threeSum([-1, 0, 1, 2, -1, -4])
        normalized = {tuple(triplet) for triplet in result}
        self.assertEqual(normalized, {(-1, -1, 2), (-1, 0, 1)})
        self.assertEqual(self.three_sum.threeSum([0, 1, 1]), [])

    def test_longest_substring(self) -> None:
        self.assertEqual(
            self.longest_substring.lengthOfLongestSubstring("abcabcbb"),
            3,
        )
        self.assertEqual(
            self.longest_substring.lengthOfLongestSubstring("bbbbb"),
            1,
        )
        self.assertEqual(
            self.longest_substring.lengthOfLongestSubstring(""),
            0,
        )

    def test_minimum_subarray_length(self) -> None:
        self.assertEqual(
            self.minimum_subarray.minSubArrayLen(7, [2, 3, 1, 2, 4, 3]),
            2,
        )
        self.assertEqual(
            self.minimum_subarray.minSubArrayLen(4, [1, 1, 1, 1]),
            0,
        )

    def test_subarray_sum_equals_k(self) -> None:
        self.assertEqual(self.subarray_sum.subarraySum([1, 1, 1], 2), 2)
        self.assertEqual(self.subarray_sum.subarraySum([1, -1, 0], 0), 3)


if __name__ == "__main__":
    unittest.main(verbosity=2)
