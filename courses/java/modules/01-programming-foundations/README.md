# Java — Module 1: Programming Foundations for DSA

**Goal:** become able to write a small Java method from a blank file, read arrays and strings, use loops and conditions correctly, and trace a method call.

**Prerequisite:** basic familiarity with opening and running a Java program.

## Lessons

### 1. Variables and types
Learn `int`, `long`, `double`, `char`, `boolean`, assignment, casting and integer overflow. Use `long` when an accumulated sum can exceed the `int` range.

### 2. Conditions and loops
Learn `if / else`, `switch`, `for`, enhanced `for`, and `while`. Practise loop boundaries: first index, last valid index and empty array.

### 3. Methods
Understand parameters, return values, local variables and method calls. A method should do one clear job and return a result rather than mixing logic and printing.

### 4. Arrays
Learn `int[]`, `length`, indexing, traversal, updating and copying. Array indexes are zero-based.

### 5. Strings
Learn `length()`, `charAt()`, `substring()`, `equals()` and why strings are immutable. Use `StringBuilder` when building a string repeatedly.

### 6. Basic classes and objects
Learn fields, constructors and object references. This is enough to understand linked-list nodes and tree nodes; do not spend weeks on advanced OOP before practising DSA.

### 7. Recursion
Every recursive method needs a base case and a progress step. Trace calls and returns on paper. Learn factorial and sum-of-array examples before recursive backtracking.

### 8. Input and output
Practise `Scanner` for simple input and `BufferedReader` / `StringTokenizer` for faster token-based input. LeetCode usually provides method signatures, so you generally implement the method rather than writing a full input parser.

## Example program

Open [FoundationExamples.java](examples/FoundationExamples.java). It contains small, readable methods for summing an array, counting even values, reversing an array copy, checking a palindrome and computing factorial.

## Independent practice

Use [Module 1 exercises](EXERCISES.md). Do not open the example solution until you have attempted each exercise.

## Exit test

You are ready for Module 2 when you can create a class, write a method, loop over an array, process a string, handle an empty input, and explain every variable in your code without reading a prepared solution.
