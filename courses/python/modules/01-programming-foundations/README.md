# Python — Module 1: Programming Foundations for DSA

**Goal:** write small functions from a blank file, work with lists and strings, trace loops, and understand recursion.

## Lessons

### 1. Variables and basic types
Learn `int`, `float`, `str`, `bool`, assignment, comparisons and integer arithmetic. Python integers grow automatically, but algorithms can still be too slow.

### 2. Conditions and loops
Learn `if / elif / else`, `for`, `while`, `range()`, `break` and `continue`. Understand that `range(n)` produces indexes from 0 through n-1.

### 3. Functions
Learn `def`, parameters, return values and local variables. Prefer returning an answer over printing it inside an algorithm.

### 4. Lists and tuples
Learn indexing, iteration, append, pop, slicing and copying. Be able to explain the difference between `values = original` (same list object) and `values = original[:]` (shallow copy).

### 5. Strings
Learn indexing, slicing, iteration, membership and immutability. Use a list plus `''.join(...)` when building long strings repeatedly.

### 6. Dictionaries and sets
Understand key lookup, membership and frequency counting. Full collection details are in Module 2.

### 7. Basic classes and objects
Learn `__init__`, `self`, attributes and object references so you can understand linked-list and tree nodes.

### 8. Recursion
Every recursive function needs a base case and progress toward it. Trace the call stack and return values.

### 9. Input and output
Practise `input()`, `split()`, `map()` and standard output. LeetCode supplies function arguments, so focus on implementing the required function.

## Example program

Open [foundations.py](examples/foundations.py). It contains small functions for array sum, even count, reversed copy, palindrome and factorial.

## Independent practice

Use [Module 1 exercises](EXERCISES.md) before inspecting the examples.

## Exit test

Move to Module 2 when you can write a function, loop over a list, process a string, handle empty input, explain list aliasing versus copying, and dry-run a recursive function.
