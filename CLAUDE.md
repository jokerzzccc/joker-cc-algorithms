# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Compile
mvn compile

# Run all tests
mvn test

# Run a single test class
mvn test -Dtest=TrappingRainWaterTest

# Run a specific test method
mvn test -Dtest=TrappingRainWaterTest#testTrap

# Clean build and package
mvn clean package
```

## Architecture

**Java 17 + JUnit 5 Maven project** implementing LeetCode medium/hard algorithm patterns as a learning resource.

### Package Structure

Source: `src/main/java/com/joker/algorithms/`
Tests: `src/test/java/com/joker/algorithms/` (mirrors main structure)

Categories: `array/`, `backtracking/`, `binarysearch/`, `dp/`, `graph/`, `heap/`, `linkedlist/`, `stack/`, `tree/`, `unionfind/`

Shared base classes:
- `tree/TreeNode.java` — used by all tree algorithms
- `linkedlist/ListNode.java` — used by all linked list algorithms

### Algorithm Class Conventions

Each algorithm class:
- Exposes **multiple solution approaches** as separate public methods (e.g., `trap()` and `trapTwoPointers()`) to illustrate trade-offs
- Has class-level Javadoc with: LeetCode problem number, difficulty, algorithm pattern, approach explanation, time/space complexity
- Uses **Chinese inline comments** explaining key logic steps

### Test Conventions

Each test class uses `@DisplayName` with Chinese descriptions for readable test output. Tests cover typical cases, edge cases, and comparison of multiple approaches via `@BeforeEach` setup.

### Algorithm Templates

`.claude/plans/algorithm-templates.md` contains a 570-line reference covering all implemented patterns (DP, graph, backtracking, sliding window, two pointers, monotonic stack, binary search, tree DP, heap/Quick Select). Consult this before implementing new algorithms to stay consistent with existing patterns.
