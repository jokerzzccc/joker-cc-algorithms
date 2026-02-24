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

`.claude/plans/algorithm-templates.md` contains 23 章、约 1330 行的算法模板速查手册，覆盖已实现模式及待扩展高级模式（DP、图论、回溯、滑动窗口、双指针、单调栈/队列、二分查找、树形 DP、堆/快速选择、前缀和/差分、贪心、位运算、区间问题、Trie、区间 DP、状态压缩 DP、Bellman-Ford/SPFA、Floyd-Warshall、树状数组、线段树、KMP、DFS 三色拓扑排序）。实现新算法前请先参考此文件以保持风格一致。
