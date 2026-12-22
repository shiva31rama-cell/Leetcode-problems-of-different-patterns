# Dry-Run Routine — Learn to Execute Code by Hand

A dry run is not copying the output. It is manually tracking the important state changes so you can predict what the code does.

## The 7-column trace

| Step | Current input / index | State before | Condition | Action | State after | Output |
|---|---|---|---|---|---|---|

Use only the columns that matter. For a graph, state may be the queue and visited set. For DP, it may be the current row of the DP table. For a sliding window, it may be left, right and the window counts.

## Example: Two Sum

Input: `nums = [2, 7, 11, 15]`, `target = 9`.

### Brute-force nested loops

| i | j | nums[i] | nums[j] | Sum | Decision |
|---:|---:|---:|---:|---:|---|
| 0 | 1 | 2 | 7 | 9 | Match; return [0,1] |

The algorithm stops at the first matching pair.

### Optimized hash-map version

| i | Current value | Complement | Map before lookup | Action |
|---:|---:|---:|---|---|
| 0 | 2 | 7 | {} | 7 not found; store 2→0 |
| 1 | 7 | 2 | {2:0} | 2 found; return [0,1] |

The dry run makes the key invariant visible: the map stores only values from earlier indices.

## Example: Sliding window

Input: `s = "abcabcbb"`.

Track `left`, `right`, and the character set. Expand the right boundary while unique. When a duplicate enters, move left until the duplicate leaves. The best window is "abc", length 3.

## Example: Prefix sum + frequency map

Input: `nums=[1,1,1]`, `k=2`.

Prefix sums are 1, 2, 3. At each index, look for `prefix-k` in the frequency map. When prefix is 2, previous prefix 0 contributes one subarray. When prefix is 3, previous prefix 1 contributes another. Answer=2.

## How to practise implementation without looking

1. Read only the function signature and problem statement.
2. Write the input and expected output on paper.
3. Write the state variables before coding.
4. Predict at least 3 iterations manually.
5. Implement the code with no source file visible.
6. Run the example and compare with your trace.
7. When wrong, identify the first incorrect state transition; do not randomly edit lines.
8. Re-implement the same problem the next day.

## Common trace mistakes

- Skipping the state before a condition.
- Updating a pointer before using the current value.
- Forgetting whether indices are 0-based or 1-based.
- Not tracking duplicate values.
- Confusing the DP state meaning with the final answer.
- Marking a graph node visited too late or too early.
- Ignoring simultaneous updates (for example, Rotting Oranges changes all newly rotten cells at the same minute).

## Interview explanation template

"I start with ___. It takes ___ because ___. The bottleneck is ___. I can improve it using ___. I maintain ___ as the invariant/state. For this input, the key transitions are ___. The time complexity is ___ and the extra space is ___."
