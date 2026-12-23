import unittest

from brute_force_core import (
    MinStackNaive, TrieNaive, TreeNode, ListNode,
    two_sum, two_sum_sorted, three_sum, length_of_longest_substring,
    min_sub_array_len, subarray_sum, binary_search_linear,
    search_rotated_linear, is_valid_by_cancellation, daily_temperatures,
    next_greater_element, has_cycle, reverse_list_by_values,
    level_order_by_depth, max_depth, num_islands, find_circle_num,
    find_kth_largest, top_k_frequent, can_jump, find_content_children,
    subsets, permute, rob, coin_change, find_words, single_number,
    count_bits, merge_intervals, count_components, can_finish,
    oranges_rotting, network_delay_time, length_of_lis, unique_paths,
    can_partition, min_cost_connect_points,
)


class BruteForceCoreSmokeTests(unittest.TestCase):
    def test_array_and_string_baselines(self):
        self.assertEqual(two_sum([2, 7, 11], 9), [0, 1])
        self.assertEqual(two_sum_sorted([2, 7, 11], 9), [1, 2])
        self.assertEqual(three_sum([-1, 0, 1, 2, -1, -4]), [[-1, -1, 2], [-1, 0, 1]])
        self.assertEqual(length_of_longest_substring("pwwkew"), 3)
        self.assertEqual(min_sub_array_len(7, [2, 3, 1, 2, 4, 3]), 2)
        self.assertEqual(subarray_sum([1, 1, 1], 2), 2)
        self.assertEqual(binary_search_linear([1, 3, 5], 3), 1)
        self.assertEqual(search_rotated_linear([4, 5, 6, 0, 1], 0), 3)
        self.assertTrue(is_valid_by_cancellation("([])"))
        self.assertFalse(is_valid_by_cancellation("([)]"))

    def test_stack_and_linked_list_baselines(self):
        stack = MinStackNaive()
        stack.push(-2); stack.push(0); stack.push(-3)
        self.assertEqual(stack.get_min(), -3)
        stack.pop()
        self.assertEqual(stack.top(), 0)
        self.assertEqual(stack.get_min(), -2)
        self.assertEqual(daily_temperatures([73, 74, 75, 71, 69, 72, 76, 73]), [1, 1, 4, 2, 1, 1, 0, 0])
        self.assertEqual(next_greater_element([4, 1, 2], [1, 3, 4, 2]), [-1, 3, -1])
        first = ListNode(3); second = ListNode(2); third = ListNode(0)
        first.next = second; second.next = third; third.next = second
        self.assertTrue(has_cycle(first))
        straight = ListNode(1, ListNode(2, ListNode(3)))
        reverse_list_by_values(straight)
        self.assertEqual([straight.val, straight.next.val, straight.next.next.val], [3, 2, 1])

    def test_tree_graph_and_heap_baselines(self):
        root = TreeNode(3, TreeNode(9), TreeNode(20, TreeNode(15), TreeNode(7)))
        self.assertEqual(level_order_by_depth(root), [[3], [9, 20], [15, 7]])
        self.assertEqual(max_depth(root), 3)
        self.assertEqual(num_islands([list("11110"), list("11010"), list("11000"), list("00000")]), 1)
        self.assertEqual(find_circle_num([[1, 1, 0], [1, 1, 0], [0, 0, 1]]), 2)
        self.assertEqual(find_kth_largest([3, 2, 1, 5, 6, 4], 2), 5)
        self.assertEqual(top_k_frequent([1, 1, 1, 2, 2, 3], 2), [1, 2])
        self.assertEqual(count_components(5, [[0, 1], [1, 2], [3, 4]]), 2)
        self.assertTrue(can_finish(2, [[1, 0]]))
        self.assertFalse(can_finish(2, [[1, 0], [0, 1]]))
        self.assertEqual(oranges_rotting([[2, 1, 1], [1, 1, 0], [0, 1, 1]]), 4)
        self.assertEqual(network_delay_time([[2, 1, 1], [2, 3, 1], [3, 4, 1]], 4, 2), 2)

    def test_backtracking_dp_trie_and_intervals(self):
        self.assertTrue(can_jump([2, 3, 1, 1, 4]))
        self.assertEqual(find_content_children([1, 2, 3], [1, 1]), 1)
        self.assertEqual(len(subsets([1, 2, 3])), 8)
        self.assertEqual(len(permute([1, 2, 3])), 6)
        self.assertEqual(rob([2, 7, 9, 3, 1]), 12)
        self.assertEqual(coin_change([1, 2, 5], 11), 3)
        trie = TrieNaive(); trie.insert("apple")
        self.assertTrue(trie.search("apple"))
        self.assertFalse(trie.search("app"))
        self.assertTrue(trie.starts_with("app"))
        board = [list("oaan"), list("etae"), list("ihkr"), list("iflv")]
        self.assertEqual(set(find_words(board, ["oath", "pea", "eat", "rain"])), {"oath", "eat"})
        self.assertEqual(single_number([4, 1, 2, 1, 2]), 4)
        self.assertEqual(count_bits(5), [0, 1, 1, 2, 1, 2])
        self.assertEqual(merge_intervals([[1, 3], [2, 6], [8, 10], [15, 18]]), [[1, 6], [8, 10], [15, 18]])
        self.assertEqual(length_of_lis([10, 9, 2, 5, 3, 7, 101, 18]), 4)
        self.assertEqual(unique_paths(3, 7), 28)
        self.assertTrue(can_partition([1, 5, 11, 5]))
        self.assertEqual(min_cost_connect_points([[0, 0], [2, 2], [3, 10], [5, 2], [7, 0]]), 20)


if __name__ == "__main__":
    unittest.main()
