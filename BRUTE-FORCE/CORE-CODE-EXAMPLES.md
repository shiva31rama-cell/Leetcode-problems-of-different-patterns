# Core Brute-Force Code Examples — Java and Python

These snippets intentionally show the straightforward baseline. They are for learning and comparison, not necessarily acceptable under large LeetCode constraints. Keep indentation at four spaces and use meaningful variable names.

## 1. Two Sum — nested loops

### Java
```java
class BruteForce {
    public int[] twoSum(int[] nums, int target) {
        for (int left = 0; left < nums.length; left++) {
            for (int right = left + 1; right < nums.length; right++) {
                if (nums[left] + nums[right] == target) {
                    return new int[] { left, right };
                }
            }
        }
        return new int[] { -1, -1 };
    }
}
```

### Python
```python
def two_sum_brute_force(nums: list[int], target: int) -> list[int]:
    for left in range(len(nums)):
        for right in range(left + 1, len(nums)):
            if nums[left] + nums[right] == target:
                return [left, right]

    return [-1, -1]
```

Time: O(n²). Extra space: O(1).

## 2. 3Sum — three loops

### Java
```java
import java.util.*;

class BruteForce {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> uniqueTriplets = new HashSet<>();

        for (int first = 0; first < nums.length; first++) {
            for (int second = first + 1; second < nums.length; second++) {
                for (int third = second + 1; third < nums.length; third++) {
                    if (nums[first] + nums[second] + nums[third] == 0) {
                        List<Integer> triplet = Arrays.asList(
                            nums[first], nums[second], nums[third]
                        );
                        Collections.sort(triplet);
                        uniqueTriplets.add(triplet);
                    }
                }
            }
        }

        return new ArrayList<>(uniqueTriplets);
    }
}
```

### Python
```python
def three_sum_brute_force(nums: list[int]) -> list[list[int]]:
    unique_triplets: set[tuple[int, int, int]] = set()

    for first in range(len(nums)):
        for second in range(first + 1, len(nums)):
            for third in range(second + 1, len(nums)):
                if nums[first] + nums[second] + nums[third] == 0:
                    triplet = tuple(sorted((
                        nums[first],
                        nums[second],
                        nums[third],
                    )))
                    unique_triplets.add(triplet)

    return [list(item) for item in unique_triplets]
```

Time: O(n³) plus triplet sorting. Space: O(u) for unique output.

## 3. Longest Substring Without Repeating Characters — try all substrings

### Java
```java
import java.util.HashSet;
import java.util.Set;

class BruteForce {
    public int lengthOfLongestSubstring(String text) {
        int bestLength = 0;

        for (int start = 0; start < text.length(); start++) {
            Set<Character> seen = new HashSet<>();

            for (int end = start; end < text.length(); end++) {
                char current = text.charAt(end);

                if (seen.contains(current)) {
                    break;
                }

                seen.add(current);
                bestLength = Math.max(bestLength, end - start + 1);
            }
        }

        return bestLength;
    }
}
```

### Python
```python
def longest_unique_substring_brute_force(text: str) -> int:
    best_length = 0

    for start in range(len(text)):
        seen: set[str] = set()

        for end in range(start, len(text)):
            current = text[end]

            if current in seen:
                break

            seen.add(current)
            best_length = max(best_length, end - start + 1)

    return best_length
```

Time: O(n²) expected with set membership; extra space O(min(n, alphabet)).

## 4. Minimum Size Subarray Sum — enumerate each start

### Java
```java
class BruteForce {
    public int minSubArrayLen(int target, int[] nums) {
        int bestLength = Integer.MAX_VALUE;

        for (int start = 0; start < nums.length; start++) {
            int sum = 0;

            for (int end = start; end < nums.length; end++) {
                sum += nums[end];

                if (sum >= target) {
                    bestLength = Math.min(bestLength, end - start + 1);
                    break;
                }
            }
        }

        return bestLength == Integer.MAX_VALUE ? 0 : bestLength;
    }
}
```

### Python
```python
def min_subarray_len_brute_force(target: int, nums: list[int]) -> int:
    best_length = len(nums) + 1

    for start in range(len(nums)):
        current_sum = 0

        for end in range(start, len(nums)):
            current_sum += nums[end]

            if current_sum >= target:
                best_length = min(best_length, end - start + 1)
                break

    return 0 if best_length == len(nums) + 1 else best_length
```

This early break relies on the standard problem's positive-number constraint. Time: O(n²), extra space O(1).

## 5. Subarray Sum Equals K — enumerate ranges

### Java
```java
class BruteForce {
    public int subarraySum(int[] nums, int k) {
        int count = 0;

        for (int start = 0; start < nums.length; start++) {
            int sum = 0;

            for (int end = start; end < nums.length; end++) {
                sum += nums[end];

                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }
}
```

### Python
```python
def subarray_sum_brute_force(nums: list[int], target: int) -> int:
    count = 0

    for start in range(len(nums)):
        current_sum = 0

        for end in range(start, len(nums)):
            current_sum += nums[end]

            if current_sum == target:
                count += 1

    return count
```

Time: O(n²), extra space O(1). Works with negative values because all ranges are considered.

## 6. Binary Search — linear scan baseline

### Java
```java
class BruteForce {
    public int search(int[] nums, int target) {
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] == target) {
                return index;
            }
        }

        return -1;
    }
}
```

### Python
```python
def linear_search_baseline(nums: list[int], target: int) -> int:
    for index, value in enumerate(nums):
        if value == target:
            return index

    return -1
```

Time: O(n), extra space O(1).

## 7. Search in Rotated Sorted Array — scan every value

### Java
```java
class BruteForce {
    public int search(int[] nums, int target) {
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] == target) {
                return index;
            }
        }

        return -1;
    }
}
```

### Python
```python
def search_rotated_brute_force(nums: list[int], target: int) -> int:
    for index, value in enumerate(nums):
        if value == target:
            return index

    return -1
```

Time: O(n), extra space O(1).

## 8. Daily Temperatures — scan to the right

### Java
```java
class BruteForce {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] answer = new int[temperatures.length];

        for (int day = 0; day < temperatures.length; day++) {
            for (int future = day + 1; future < temperatures.length; future++) {
                if (temperatures[future] > temperatures[day]) {
                    answer[day] = future - day;
                    break;
                }
            }
        }

        return answer;
    }
}
```

### Python
```python
def daily_temperatures_brute_force(temperatures: list[int]) -> list[int]:
    answer = [0] * len(temperatures)

    for day in range(len(temperatures)):
        for future in range(day + 1, len(temperatures)):
            if temperatures[future] > temperatures[day]:
                answer[day] = future - day
                break

    return answer
```

Time: O(n²), output space O(n).

## 9. Kth Largest Element — sort the full array

### Java
```java
import java.util.Arrays;

class BruteForce {
    public int findKthLargest(int[] nums, int k) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        Arrays.sort(copy);
        return copy[copy.length - k];
    }
}
```

### Python
```python
def kth_largest_brute_force(nums: list[int], k: int) -> int:
    ordered = sorted(nums)
    return ordered[len(ordered) - k]
```

Time: O(n log n), copy/output space O(n).

## 10. Jump Game — recursive branching

### Java
```java
class BruteForce {
    public boolean canJump(int[] nums) {
        return canReach(nums, 0);
    }

    private boolean canReach(int[] nums, int index) {
        if (index >= nums.length - 1) {
            return true;
        }

        int furthest = Math.min(index + nums[index], nums.length - 1);

        for (int next = index + 1; next <= furthest; next++) {
            if (canReach(nums, next)) {
                return true;
            }
        }

        return false;
    }
}
```

### Python
```python
def can_jump_brute_force(nums: list[int]) -> bool:
    def can_reach(index: int) -> bool:
        if index >= len(nums) - 1:
            return True

        furthest = min(index + nums[index], len(nums) - 1)

        for next_index in range(index + 1, furthest + 1):
            if can_reach(next_index):
                return True

        return False

    return can_reach(0)
```

Worst-case time is exponential; recursion depth is O(n).

## 11. Subsets — enumerate bitmasks

### Java
```java
import java.util.*;

class BruteForce {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int totalMasks = 1 << nums.length;

        for (int mask = 0; mask < totalMasks; mask++) {
            List<Integer> subset = new ArrayList<>();

            for (int bit = 0; bit < nums.length; bit++) {
                if ((mask & (1 << bit)) != 0) {
                    subset.add(nums[bit]);
                }
            }

            result.add(subset);
        }

        return result;
    }
}
```

### Python
```python
def subsets_brute_force(nums: list[int]) -> list[list[int]]:
    result: list[list[int]] = []
    total_masks = 1 << len(nums)

    for mask in range(total_masks):
        subset = []

        for bit in range(len(nums)):
            if mask & (1 << bit):
                subset.append(nums[bit])

        result.append(subset)

    return result
```

Time: O(n·2^n), output is exponential.

## 12. House Robber — recursion without memoization

### Java
```java
class BruteForce {
    public int rob(int[] nums) {
        return bestFrom(nums, 0);
    }

    private int bestFrom(int[] nums, int index) {
        if (index >= nums.length) {
            return 0;
        }

        int skip = bestFrom(nums, index + 1);
        int take = nums[index] + bestFrom(nums, index + 2);

        return Math.max(skip, take);
    }
}
```

### Python
```python
def house_robber_brute_force(nums: list[int]) -> int:
    def best_from(index: int) -> int:
        if index >= len(nums):
            return 0

        skip = best_from(index + 1)
        take = nums[index] + best_from(index + 2)

        return max(skip, take)

    return best_from(0)
```

Time: O(2^n), recursion space O(n).

## 13. Longest Increasing Subsequence — enumerate subsequences

### Java
```java
class BruteForce {
    public int lengthOfLIS(int[] nums) {
        return longest(nums, 0, Integer.MIN_VALUE);
    }

    private int longest(int[] nums, int index, int previous) {
        if (index == nums.length) {
            return 0;
        }

        int skip = longest(nums, index + 1, previous);
        int take = 0;

        if (nums[index] > previous) {
            take = 1 + longest(nums, index + 1, nums[index]);
        }

        return Math.max(skip, take);
    }
}
```

### Python
```python
def lis_brute_force(nums: list[int]) -> int:
    def longest(index: int, previous: int | None) -> int:
        if index == len(nums):
            return 0

        skip = longest(index + 1, previous)
        take = 0

        if previous is None or nums[index] > previous:
            take = 1 + longest(index + 1, nums[index])

        return max(skip, take)

    return longest(0, None)
```

Time: O(2^n), recursion space O(n).

## How to use these examples

For every problem in the repository:
1. Write the straightforward approach first.
2. Trace it on the example from its per-problem `brute-force/README.md`.
3. Implement it without looking at this file.
4. Only then inspect the optimized Java/Python source in the normal problem folder.
5. Explain exactly what repeated work the optimized algorithm removes.

Do not attempt to memorize these snippets. The goal is to learn the state and loop/recursion structure well enough to write them from a blank file.
