# Pattern-First DSA Interview Preparation — Java + Python

A structured Data Structures and Algorithms learning repository for placement preparation. It is designed to build the ability to **recognize a problem pattern, derive a brute-force solution, dry-run it, implement it independently, optimize it, test it, and explain it clearly in an interview**.

## Start here

1. Read [Course Architecture](COURSE-ARCHITECTURE.md).
2. Open the [Courses index](courses/README.md).
3. Complete Module 1 (programming foundations) in your primary language.
4. Complete Module 2 (collections and DSA tools).
5. Follow [Pattern Modules and Roadmap](problem-bank/PATTERN-MODULES-AND-ROADMAP.md).
6. Practise from the [Problem Catalog](problem-bank/PROBLEM_CATALOG.md).
7. Record independent attempts in [Learning Tracker](progress/LEARNING_TRACKER.md).
8. Use [Interview Preparation](INTERVIEW-PREPARATION.md) and the [Interview Quick Reference](INTERVIEW-QUICK-REFERENCE.md) to practise explaining solutions aloud.

## Course modules

| Module | Focus | Expected outcome |
|---|---|---|
| 0 | Setup, Big-O and problem-solving method | Read constraints, identify input/output needs and estimate complexity |
| 1 | Programming foundations | Write functions, loops, arrays/lists, strings, recursion and basic input/output |
| 2 | Collections and DSA syntax | Choose maps, sets, stacks, queues/deques, heaps and sorting/search tools |
| 3 | Core DSA patterns | Recognize hashing, pointers, windows, prefix sums, binary search, stacks and intervals |
| 4 | Linked lists, trees and graphs | Implement pointer operations, traversals, connectivity and shortest paths |
| 5 | Greedy, backtracking and dynamic programming | Model choices, invariants, DP states and transitions |
| 6 | Advanced structures and algorithms | Use Fenwick/segment trees, advanced tries, graph algorithms and advanced DP |
| 7 | Mixed interview practice | Solve unseen problems under time limits and explain trade-offs |

### Language tracks

- [Java course](courses/java/README.md)
- [Python course](courses/python/README.md)

Both tracks cover the same algorithmic concepts but use language-native syntax and structures. Choose one as your main interview language until you can implement the core patterns without looking.

## Repository structure

See [REPO-STRUCTURE.md](REPO-STRUCTURE.md) for the complete folder map. Each problem is stored separately with a learning README, Java solution, Python solution and dedicated test-case document.

Preferred structure:

```text
problem-name/
├── README.md
├── java/Solution.java
├── python/solution.py
└── tests/test_cases.md
```

A few older modules retain platform-compatible names such as `MinStack.java` or `NumArray.java`; those are documented exceptions.

## How to study each problem

```text
Read the statement and constraints
          ↓
Write the brute-force idea
          ↓
Dry-run a small example
          ↓
Implement without looking
          ↓
Test edge cases
          ↓
Explain why brute force is slow
          ↓
Study the optimized invariant / data structure
          ↓
Re-implement from a blank file
          ↓
Explain correctness and complexity aloud
```

The separate [brute-force-and-dry-run branch](https://github.com/shiva31rama-cell/Leetcode-problems-of-different-patterns/tree/brute-force-and-dry-run) contains a baseline walkthrough and Java/Python brute-force source for each of the 78 problems. It is a learning baseline, not the code to submit for large constraints.

## Pattern coverage

The repository covers core and advanced families including hashing, two pointers, sliding window, prefix sums, binary search, stacks, linked lists, trees, graph traversal, Union-Find, topological sorting, heaps, greedy, backtracking, dynamic programming, tries, bit manipulation, segment/Fenwick trees, shortest paths, interval scheduling and advanced graph combinations.

Useful indexes:
- [Pattern Catalog](PATTERN_CATALOG.md)
- [Pattern Index](PATTERN_INDEX.md)
- [Pattern Mastery Track](PATTERN-MASTERY-TRACK.md)
- [Pattern Recognition Guide](problem-bank/PATTERN-RECOGNITION-GUIDE.md)
- [Advanced Families Solution Map](problem-bank/ADVANCED-FAMILIES-SOLUTION-MAP.md)

## Practice links and placement resources

- [LeetCode + Take U Forward articles/videos + placement drives + preparation links](problem-bank/EXTERNAL-PROBLEM-RESOURCES.md)
- [Take U Forward A2Z sheet](https://takeuforward.org/prep-hub/strivers-a2z-dsa-sheet)
- [Take U Forward YouTube channel](https://www.youtube.com/@takeUforward)
- [Interview Preparation Guide](INTERVIEW-PREPARATION.md)
- [Interview Quick Reference](INTERVIEW-QUICK-REFERENCE.md)

The external resource page links directly to the matching LeetCode prompt. It uses a Take U Forward video URL when an exact match is available, and otherwise links to the official topic playlist or sheet rather than inventing a video.

## Visualize Mode

Each problem explanation should help trace:

`Input → State → Action → Invariant → Next State → Output`

See [VISUALIZE-MODE.md](VISUALIZE-MODE.md), [visualization template](templates/VISUALIZE-SECTION.md) and [interactive Visualize demo](visualize/index.html).

## Testing and CI

The current inventory contains **78 problem directories**, each with a README, Java source, Python source and dedicated `tests/test_cases.md` documentation. The standard filename counts are 75 `java/Solution.java` files and 76 `python/solution.py` files; a small number of older modules use alternative filenames.

GitHub Actions checks Python syntax, compiles Java sources and verifies repository structure / test-document coverage. The Markdown test documents are expected input/output cases. CI also runs executable Python assertions for nine foundational problems from hashing, two pointers, sliding window and prefix sums. The remaining problem-specific Markdown cases are not all executed as runtime assertions yet. A green CI result therefore does not prove correctness for all 78 problems.

See [workflow](.github/workflows/validate-dsa.yml) and [executable core Python tests](scripts/test_core_solutions.py).

## Learner progress

The repository does not assume that code presence means personal mastery. Update [progress/LEARNING_TRACKER.md](progress/LEARNING_TRACKER.md) only after solving a problem yourself, ideally without viewing the source.

The standard is simple: understand it, dry-run it, implement it from a blank file, test it, and explain it.


## Direct problem links, videos and placement resources

- [Problem Resource Map](problem-bank/PROBLEM-RESOURCE-MAP.md) — clickable LeetCode links and matching Take U Forward videos/searches for the core and advanced problem inventory.
- [Placement Preparation and Recent Drives](PREPARATION-AND-PLACEMENT-DRIVES.md) — current official career portals, recent drive references, candidate experiences, DSA, CS fundamentals and aptitude resources.
- [Interview Preparation Guide](INTERVIEW-PREPARATION.md)
- [Interview Quick Reference](INTERVIEW-QUICK-REFERENCE.md)
- [Pattern Modules and Roadmap](problem-bank/PATTERN-MODULES-AND-ROADMAP.md)

## Brute-force-first practice branch

A separate branch keeps intentionally slower baseline approaches away from the optimized `main` solutions. It includes Java/Python reference packs for the 39 core problems, 39 core dry runs, advanced-family baseline maps, 36 advanced dry-run notes and its own compile/smoke-test workflow.

- [Open the brute-force-and-dry-runs branch](https://github.com/shiva31rama-cell/Leetcode-problems-of-different-patterns/tree/brute-force-and-dry-runs)
- [Branch workflow](https://github.com/shiva31rama-cell/Leetcode-problems-of-different-patterns/actions/workflows/validate-brute-force.yml)
