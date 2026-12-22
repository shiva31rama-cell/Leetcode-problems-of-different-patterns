# Pattern-First DSA Interview Preparation — Java + Python

A structured, pattern-first Data Structures and Algorithms curriculum for placement preparation. The repository is designed to help a learner move from programming-language fundamentals to recognizing, explaining, implementing, testing, and adapting DSA patterns in interviews.

> **Important:** This repository is a learning workspace, not proof that every listed problem has been solved independently. Use the progress tracker honestly and mark mastery only after solving without assistance.

## Learning architecture

```text
Module 0 — Setup, Big-O and problem-solving method
        ↓
Module 1 — Java / Python programming foundations
        ↓
Module 2 — Language collections and DSA syntax
        ↓
Module 3 — Core data structures and patterns
        ↓
Module 4 — Trees, graphs and traversal
        ↓
Module 5 — Recursion, backtracking and dynamic programming
        ↓
Module 6 — Advanced algorithms and data structures
        ↓
Module 7 — Mixed interview practice and mock assessments
```

The Java and Python tracks teach the same algorithmic ideas independently. They are not line-by-line translations.

## Start here

1. Read [COURSE-ARCHITECTURE.md](COURSE-ARCHITECTURE.md).
2. Choose a language: [Java course](courses/java/README.md) or [Python course](courses/python/README.md).
3. Complete Module 1 before relying on advanced LeetCode patterns.
4. Use [PATTERN-MASTERY-TRACK.md](PATTERN-MASTERY-TRACK.md) for the order of study.
5. Learn to classify an unseen problem with [Pattern Recognition Guide](problem-bank/PATTERN-RECOGNITION-GUIDE.md).
6. Work through the [Problem Catalog](problem-bank/PROBLEM_CATALOG.md).
7. Record actual mastery in [Learning Tracker](progress/LEARNING_TRACKER.md).
8. Use [Interview Preparation Guide](INTERVIEW-PREPARATION.md) to practise explaining solutions aloud.

## Course modules

| Module | Focus | What you should be able to do |
|---|---|---|
| 0 | Setup, complexity, problem-solving workflow | Read constraints, estimate complexity, and plan a solution |
| 1 | Language foundations | Write functions, loops, arrays/lists, strings, recursion and input/output |
| 2 | Collections and syntax | Select maps, sets, stacks, queues, heaps and sorting tools |
| 3 | Core patterns | Recognize hashing, pointers, windows, prefix sums, binary search and stacks |
| 4 | Trees and graphs | Traverse structures, model graphs, find components and shortest paths |
| 5 | Backtracking and DP | Model choices, recursion, states, transitions and memoization |
| 6 | Advanced DSA | Apply Fenwick/segment trees, advanced graph algorithms and advanced DP |
| 7 | Interview practice | Solve mixed problems, explain trade-offs and analyse complexity |

Detailed language-specific module outlines:
- [Java modules and syntax roadmap](courses/java/README.md)
- [Python modules and syntax roadmap](courses/python/README.md)
- [Java simple-to-medium plan](courses/java/SIMPLE-TO-MEDIUM-ROADMAP.md)
- [Python simple-to-medium plan](courses/python/SIMPLE-TO-MEDIUM-ROADMAP.md)

## Pattern coverage

The repository currently has 37 major pattern families, from hashing and two pointers through graph algorithms, range-query structures, string/digit/bitmask DP and advanced graph combinations. See [PATTERN_CATALOG.md](PATTERN_CATALOG.md) and [PATTERN_INDEX.md](PATTERN_INDEX.md) for the taxonomy.

## Standard problem-module structure

The preferred structure for new modules is:

```text
problem-name/
├── README.md
├── java/
│   └── Solution.java
├── python/
│   └── solution.py
└── tests/
    └── test_cases.md
```

Some older modules retain LeetCode-specific class/file names (for example, `NumArray.java` or `min_stack.py`). These are documented as legacy naming exceptions. Do not break valid platform-required signatures merely to force identical filenames.

Each problem explanation should cover:
- Topic meaning and recognition clues
- Constraints and brute-force baseline
- Optimized approach and why it works
- Invariant or DP state / transition
- Java and Python implementation
- Time and space complexity
- Normal, boundary and edge tests
- Visualize Mode
- Common mistakes and interview follow-up variations

## How to solve each problem

```text
Read the statement and constraints
          ↓
Explain the brute-force approach
          ↓
Identify the bottleneck
          ↓
Choose a data structure / pattern
          ↓
Define the invariant or state
          ↓
Dry-run a small example
          ↓
Implement and test
          ↓
Prove correctness informally
          ↓
Analyse time and space
          ↓
Explain aloud as in an interview
```

## Visualize Mode

The expected trace is:

`Input → State → Action → Invariant → Next State → Output`

See [VISUALIZE-MODE.md](VISUALIZE-MODE.md), [Visualize template](templates/VISUALIZE-SECTION.md), and [interactive demo](visualize/index.html).

## Validation

GitHub Actions currently checks Python syntax, Java compilation for standard `Solution.java` files, and selected advanced-module structure / Visualize sections. It does **not** execute every algorithm against all documented examples. A green workflow is therefore a syntax/structure signal, not a complete correctness guarantee.

See [workflow definition](.github/workflows/validate-dsa.yml).

## Placement interview resources

- [Interview preparation and answer framework](INTERVIEW-PREPARATION.md)
- [Pattern recognition guide](problem-bank/PATTERN-RECOGNITION-GUIDE.md)
- [Test cases and sample outputs](problem-bank/TEST-CASES-AND-OUTPUTS.md)
- [Expanded cross-platform practice roadmap](problem-bank/EXPANDED-PRACTICE-ROADMAP.md)
- [Advanced families solution map](problem-bank/ADVANCED-FAMILIES-SOLUTION-MAP.md)

## Repository status at the current audited revision

The inventory contains 75 problem directories. All 75 contain a README, 72 contain the standard Java `Solution.java` filename, 73 contain the standard Python `solution.py` filename, and 36 contain a dedicated `tests/test_cases.md`. Several older modules use alternative language filenames or rely on the central test catalogue. The tracker is a learner-maintained record; repository presence does not mean personal mastery.

## Suggested weekly practice rhythm

- 4 days: learn one pattern and solve 1–2 problems.
- 1 day: revisit older patterns without notes.
- 1 day: mixed timed practice and verbal explanation.
- 1 day: review mistakes and update the tracker.

The target is independent problem-solving ability, not inflated problem counts.
