# Pattern-First DSA Course — Interview and Study Guide

## 1. Explain it simply

This repository is a structured Data Structures and Algorithms learning course. Instead of collecting random problems, it groups problems by reusable techniques such as two pointers, sliding window, hashing, tree traversal, graphs, heaps and dynamic programming. Each problem is intended to teach the idea, show Java and Python implementations, include test cases, and explain complexity.

It is a learning curriculum and code collection, not a deployed end-user application.

Interview introduction:

> “I structured my DSA practice around problem-solving patterns. The repository contains a pattern catalogue, learning progression, Java and Python tracks, problem explanations, test cases and a visualisation format. The purpose is to help a learner recognise which technique fits a problem and then implement and analyse it consistently.”

## 2. How a learner uses it

1. Start with the pattern index and catalogue to understand the available families.
2. Read the pattern-recognition guide to learn common clues for a technique.
3. Follow the mastery track from fundamentals to more advanced combinations.
4. Open a problem folder and study its explanation and constraints.
5. Trace the algorithm using the Visualize Mode sequence: input, state, action, invariant, next state, output.
6. Implement the solution in Java and/or Python.
7. Run the sample, edge and regression cases.
8. Compare time/space complexity and review common mistakes.
9. Transfer the same pattern to other problems/platforms without copying a memorised answer.

## 3. Repository design

- `courses/java/` and `courses/python/`: language-specific learning material and implementations.
- `problems/`: organised problem solutions and supporting explanations.
- `problem-bank/`: recognition guides, catalogs, test cases and platform mapping.
- `progress/`: progress/learning tracking resources.
- `templates/`: reusable structure for new problems and Visualize Mode explanations.
- `visualize/`: browser-based visualisation material.
- `PATTERN_CATALOG.md`, `PATTERN_INDEX.md`, `PATTERN-MASTERY-TRACK.md`: navigation and course progression.
- `.github/workflows/`: automated validation for source and documentation conventions.

Use the repository's current folder structure as the source of truth when adding new exercises.

## 4. Pattern families

The curriculum includes arrays/hashing, two pointers, sliding window, prefix sums, binary search, stack/monotonic stack, linked lists, tree DFS/BFS, graphs, union-find, topological sorting, heaps, intervals, greedy methods, backtracking, dynamic programming, tries, bit manipulation, mathematical algorithms, segment trees, Fenwick trees, shortest paths and advanced combinations.

The same problem-solving pattern can appear in different problem statements. The important skill is learning to recognise the underlying invariant and data structure.

## 5. Technologies and conventions

| Technology/convention | Purpose |
| --- | --- |
| Java | Strongly typed object-oriented implementations |
| Python | Concise implementations using language-native collections |
| Markdown | Problem explanations, constraints, examples and complexity notes |
| Java compiler | Validates Java source syntax and class structure |
| Python interpreter | Validates Python syntax and enables execution |
| GitHub Actions | Automates repository checks |
| Visualize Mode | Standardises step-by-step tracing of algorithm state |

Every new problem should include sample and edge cases, complexity analysis, mistakes/invariants, and Java/Python parity where both tracks are intended.

## 6. Interview questions

**What is a problem-solving pattern?**  
A reusable approach that solves a family of problems by maintaining a particular state or invariant, often with a known data structure.

**How do you recognise sliding window?**  
Look for a contiguous subarray/substring and a condition that can be maintained while expanding and shrinking a window. Not every contiguous-range problem is sliding window; understand whether the condition supports incremental maintenance.

**When use two pointers?**  
Often when two positions can move through a sequence to reduce search work, for sorted arrays, pair conditions, or in-place partition/reversal tasks.

**Why include both Java and Python?**  
The algorithm is language-independent, while implementation choices differ. Comparing both can strengthen understanding of collections, loops, memory and syntax.

**What is an invariant?**  
A condition that remains true at each stage of an algorithm. It helps prove correctness and reason about which operation is safe next.

**How do you test a solution?**  
Use the normal example, smallest/boundary input, duplicates, negative values, sorted/reverse-sorted input, and no-solution/empty cases when relevant.

## 7. Suggested interview demonstration

1. Pick one easy pattern (for example hashing or two pointers).
2. Explain the recognition clue and invariant.
3. Walk through a small input by hand.
4. Show the Java and Python implementations.
5. Discuss complexity and one edge case.
6. Demonstrate how the tests validate the intended behavior.
7. Explain how you would combine this pattern with another for a harder problem.

## 8. Honest limitations

A comprehensive catalogue does not automatically mean every problem is complete, correct, or equally tested. The repository's workflow checks only what the configured automation covers. For an interview, choose a small number of problems you have personally traced, implemented and tested rather than claiming mastery of every listed pattern or platform.

Platform names and links should be periodically reviewed. Do not imply an official integration with external coding platforms unless a real integration exists.
