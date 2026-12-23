# Verification Notes

The brute-force branch includes automated checks in `.github/workflows/validate-brute-force.yml`.

The workflow:
- compiles `brute-force/java/BruteForceCore.java`;
- compiles and runs `BruteForceSmokeTest.java`;
- compiles the Python baseline and test file;
- runs the Python unittest suite.

The smoke tests cover representative outputs across arrays, strings, stacks, linked lists, trees, graph traversal, heaps, backtracking, DP, tries, intervals and shortest paths. They are regression checks for the baseline pack, not exhaustive proof for every possible input.

When changing a baseline, add a small regression test that demonstrates the behaviour being changed.
