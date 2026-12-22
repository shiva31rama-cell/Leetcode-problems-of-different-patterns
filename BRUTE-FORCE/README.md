# Brute-Force and Dry-Run Learning Branch

This branch is the deliberately slower learning track for the existing optimized solutions. It is designed for a learner who can follow code but needs practice deriving and writing the algorithm without looking at the final implementation.

## What is in this branch?

- Every one of the **75 existing problem folders** has a `brute-force/README.md`.
- Each per-problem README explains the simplest baseline, a small dry run, pseudocode-level steps, complexity, and the optimized source to compare against.
- `BRUTE-FORCE/PROBLEM-BY-PROBLEM-BASELINES.md` contains the complete problem index.
- `BRUTE-FORCE/CORE-CODE-EXAMPLES.md` contains clear Java/Python brute-force code examples for representative beginner/intermediate patterns.
- `BRUTE-FORCE/DRY-RUN-ROUTINE.md` teaches a repeatable method for tracing code.

## Learning sequence

```text
1. Read the problem statement and constraints
2. Try to solve it yourself without watching a video
3. Describe the brute-force idea in plain English
4. Dry-run the brute-force idea on a tiny input
5. Implement the brute-force version in Java or Python
6. Test normal, boundary and edge cases
7. Explain why the brute force is slow
8. Study the optimized version on the main branch
9. Compare the data structure / invariant / state transition
10. Close both code files and re-implement from memory
```

## Branch policy

- `main` remains the clean optimized learning track.
- `brute-force-and-dry-run` contains the deliberately straightforward baseline and walkthroughs.
- Do not merge this branch into `main` just to bring brute-force code into the optimized solutions.
- The baseline may be slower by design. Do not submit it when the constraints require the optimized approach.

## Important scope note

For some advanced general-algorithm exercises (for example SCC, articulation points, and generic 2D Fenwick operations), the problem is not a single canonical LeetCode prompt. Their baseline is described as a clear algorithm and dry run; verify exact input/output signatures before turning that pseudocode into a platform submission.

## Start here

1. [Brute-force code examples](BRUTE-FORCE/CORE-CODE-EXAMPLES.md)
2. [Dry-run routine](BRUTE-FORCE/DRY-RUN-ROUTINE.md)
3. [All 75 baseline approaches](BRUTE-FORCE/PROBLEM-BY-PROBLEM-BASELINES.md)
4. [Repository structure](REPO-STRUCTURE.md)
5. [LeetCode and Take U Forward links](problem-bank/EXTERNAL-PROBLEM-RESOURCES.md)


## Open source code directly

Use the [all-problem source index](BASELINE-SOURCE-INDEX.md) to open each of the 75 Java baselines, 75 Python baselines and its matching walkthrough without navigating folder by folder.
