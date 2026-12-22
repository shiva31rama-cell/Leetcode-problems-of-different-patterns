# Repository Structure and Navigation

This repository is a learning course, not merely a flat collection of solved questions. Use the root files to understand the course, language folders to learn syntax, problem folders to study implementations, and progress files to record what you can solve independently.

## Root structure

```text
Leetcode-problems-of-different-patterns/
│
├── README.md                         # Start here: overview and navigation
├── COURSE-ARCHITECTURE.md             # Modules, prerequisites and exit criteria
├── REPO-STRUCTURE.md                  # This file
├── PATTERN-MASTERY-TRACK.md            # Recommended study order
├── PATTERN_CATALOG.md                  # Pattern families and combinations
├── PATTERN_INDEX.md                    # Pattern recognition index
├── ROADMAP.md                          # DSA topic roadmap
├── SYNTAX-REFERENCE.md                 # Java/Python syntax reference
├── VISUALIZE-MODE.md                   # Dry-run / visual trace standard
├── INTERVIEW-PREPARATION.md             # Placement interview method
├── INTERVIEW-QUICK-REFERENCE.md         # Fast interview revision
│
├── courses/
│   ├── java/
│   │   ├── README.md                   # Java course modules
│   │   ├── PATTERN-EXAMPLES.md
│   │   └── SIMPLE-TO-MEDIUM-ROADMAP.md
│   └── python/
│       ├── README.md                   # Python course modules
│       ├── PATTERN-EXAMPLES.md
│       └── SIMPLE-TO-MEDIUM-ROADMAP.md
│
├── problems/
│   ├── 01-hashing/
│   ├── 02-two-pointers/
│   ├── 03-sliding-window/
│   ├── ...
│   ├── 25-mst/
│   ├── 27-segment-tree/
│   ├── 28-fenwick-tree/
│   ├── 29-advanced-trie/
│   ├── 30-floyd-warshall/
│   ├── 31-bellman-ford/
│   ├── 32-k-way-merge/
│   ├── 33-quickselect/
│   ├── 34-interval-scheduling/
│   ├── 35-string-dp/
│   ├── 36-digit-dp/
│   ├── 37-bitmask-dp/
│   └── 38-advanced-graph-combinations/
│
├── problem-bank/
│   ├── PROBLEM_CATALOG.md
│   ├── PATTERN-RECOGNITION-GUIDE.md
│   ├── PATTERN-MODULES-AND-ROADMAP.md
│   ├── EXPANDED-PRACTICE-ROADMAP.md
│   ├── ADVANCED-FAMILIES-SOLUTION-MAP.md
│   ├── TEST-CASES-AND-OUTPUTS.md
│   ├── PLATFORM-PROBLEM-MAP.md
│   ├── PLATFORM-INTEGRATION.md
│   └── EXTERNAL-PROBLEM-RESOURCES.md
│
├── progress/
│   ├── LEARNING_TRACKER.md             # Your real, independent progress
│   └── PHASE-2-STATUS.md
│
├── templates/                          # Reusable problem explanation templates
├── visualize/                          # Visualize Mode demo
└── .github/workflows/
    └── validate-dsa.yml                # Repository CI checks
```

## A problem folder

Preferred layout for a new problem:

```text
001-two-sum/
├── README.md
├── java/
│   └── Solution.java
├── python/
│   └── solution.py
└── tests/
    └── test_cases.md
```

### What belongs in each file?

| File | Purpose |
|---|---|
| `README.md` | Problem statement link, recognition clues, brute force, optimized idea, invariant, dry run, complexity, edge cases and interview follow-ups |
| `java/Solution.java` | Clean Java implementation with consistent indentation and descriptive names |
| `python/solution.py` | Clean Python implementation of the same algorithm |
| `tests/test_cases.md` | Normal, boundary, duplicate, negative, empty and no-solution tests where relevant |

Some older folders use platform/descriptive filenames such as `MinStack.java`, `min_stack.py` or `NumArray.java`. Those names are retained to avoid breaking existing links and class signatures. The audit identified a few such legacy exceptions. Do not rename them blindly.

## Recommended study navigation

1. Start at [README](README.md).
2. Complete [Module 0–2 architecture](COURSE-ARCHITECTURE.md) and the selected language basics.
3. Study the pattern roadmap.
4. Open the corresponding problem directory.
5. Attempt the problem before reading the optimized source.
6. Switch to the `brute-force-and-dry-run` branch for the baseline and trace.
7. Compare the brute-force and optimized versions.
8. Run examples and update the progress tracker honestly.

## Naming rules for future additions

- Use a two-digit topic number: `01-hashing`, `02-two-pointers`.
- Use a three-digit problem number inside each pattern: `001-two-sum`.
- Use lowercase kebab-case for folders.
- Use `Solution.java` and `solution.py` unless the platform contract requires another public class/file name.
- Keep Java indentation at 4 spaces and Python indentation at 4 spaces.
- Do not mix brute-force and optimized code in the same source file. Use separate files/branch.
- Keep one problem per folder, one main idea per implementation, and tests alongside the problem.
- Update the catalog and CI manifest when adding or renaming a problem.

## Current structural audit

Latest audit found 78 problem directories:
- 78 problem READMEs
- 75 standard `java/Solution.java` paths
- 76 standard `python/solution.py` paths
- 78 dedicated `tests/test_cases.md` paths

Some earlier modules use alternate file names; the counts above measure the standard naming contract, not whether those modules contain any Java/Python code. The main branch has one primary branch and the separate educational baseline branch is `brute-force-and-dry-run`.

## What should not be done

- Do not put Java and Python implementations together in a single source file.
- Do not put multiple unrelated problems in one Java/Python class.
- Do not call a syntax-only CI run a correctness test.
- Do not mark a problem mastered just because an accepted solution exists in the repository.
- Do not copy a video solution line-by-line; use it to check your reasoning after your own attempt.


## Hands-on language modules

The practical course modules are kept separately from LeetCode problem solutions:

- `courses/java/modules/01-programming-foundations/` — Java basics, examples and exercises.
- `courses/java/modules/02-collections-and-dsa-tools/` — Java collections, examples and exercises.
- `courses/python/modules/01-programming-foundations/` — Python basics, examples and exercises.
- `courses/python/modules/02-collections-and-dsa-tools/` — Python collections, examples and exercises.

See [Courses index](courses/README.md).


## Executable checks

`scripts/test_core_solutions.py` contains Python runtime assertions for nine foundational problems: Two Sum, Valid Anagram, Group Anagrams, Longest Consecutive Sequence, Two Sum II, 3Sum, Longest Substring Without Repeating Characters, Minimum Size Subarray Sum and Subarray Sum Equals K. GitHub Actions runs these tests. This is an initial executable subset; the other problems still have documented Markdown test vectors and should be converted to automated tests incrementally.
