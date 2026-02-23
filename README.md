# Java 算法教程

基于 Java 17 的算法实现教程，面向 LeetCode Medium 到 Medium-Hard 难度。

每道题包含：**中文思路解析 · 多解法对比 · 时间/空间复杂度分析 · 完整单元测试**

---

## 快速开始

```bash
# 编译
mvn compile

# 运行所有测试
mvn test
```

> 当前测试：**112 用例，全部通过**

---

## 项目结构

```
src/
├── main/java/com/joker/algorithms/
│   ├── array/          # 数组、滑动窗口、双指针
│   ├── linkedlist/     # 链表
│   ├── tree/           # 二叉树
│   ├── graph/          # 图论
│   ├── dp/             # 动态规划
│   ├── backtracking/   # 回溯搜索
│   ├── binarysearch/   # 二分查找
│   ├── stack/          # 栈、单调栈
│   ├── heap/           # 堆、优先队列
│   └── unionfind/      # 并查集（集成于 graph）
└── test/java/com/joker/algorithms/
    └── （镜像 main 目录结构）
```

---

## 算法清单

### 动态规划（DP）

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `LongestIncreasingSubsequence` | 最长递增子序列 | [#300](https://leetcode.cn/problems/longest-increasing-subsequence/) | Medium | 一维 DP / 贪心+二分 |
| `CoinChange` | 零钱兑换 | [#322](https://leetcode.cn/problems/coin-change/) | Medium | 完全背包 |
| `EditDistance` | 编辑距离 | [#72](https://leetcode.cn/problems/edit-distance/) | Medium-Hard | 二维 DP |
| `WordBreak` | 单词拆分 | [#139](https://leetcode.cn/problems/word-break/) | Medium | 记忆化搜索 / 一维 DP |
| `LongestCommonSubsequence` | 最长公共子序列 | [#1143](https://leetcode.cn/problems/longest-common-subsequence/) | Medium | 二维 DP |

### 图论

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `CourseScheduleII` | 课程表 II | [#210](https://leetcode.cn/problems/course-schedule-ii/) | Medium | 拓扑排序（Kahn/BFS） |
| `NumberOfIslands` | 岛屿数量 | [#200](https://leetcode.cn/problems/number-of-islands/) | Medium | DFS / BFS 连通分量 |
| `NetworkDelayTime` | 网络延迟时间 | [#743](https://leetcode.cn/problems/network-delay-time/) | Medium | Dijkstra 最短路 |
| `NumberOfProvinces` | 省份数量 | [#547](https://leetcode.cn/problems/number-of-provinces/) | Medium | 并查集 / DFS |

### 回溯 / 搜索

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `Permutations` | 全排列 / 全排列 II | [#46](https://leetcode.cn/problems/permutations/) / [#47](https://leetcode.cn/problems/permutations-ii/) | Medium | 回溯 + used 数组去重 |
| `Subsets` | 子集 / 子集 II | [#78](https://leetcode.cn/problems/subsets/) / [#90](https://leetcode.cn/problems/subsets-ii/) | Medium | 回溯 + start 参数 + 同层剪枝 |
| `NQueens` | N 皇后 | [#51](https://leetcode.cn/problems/n-queens/) | Hard | 回溯 + 三维约束剪枝 |

### 数组 & 滑动窗口

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `SlidingWindowMaximum` | 滑动窗口最大值 | [#239](https://leetcode.cn/problems/sliding-window-maximum/) | Hard | 单调双端队列 |
| `LongestSubstringWithoutRepeating` | 无重复字符的最长子串 | [#3](https://leetcode.cn/problems/longest-substring-without-repeating-characters/) | Medium | 滑动窗口 |
| `TrappingRainWater` | 接雨水 | [#42](https://leetcode.cn/problems/trapping-rain-water/) | Hard | 双指针 / 前后缀最大值 |
| `ProductOfArrayExceptSelf` | 除自身以外数组的乘积 | [#238](https://leetcode.cn/problems/product-of-array-except-self/) | Medium | 前缀积 × 后缀积 |

### 二叉树

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `BinaryTreeMaxPathSum` | 二叉树中的最大路径和 | [#124](https://leetcode.cn/problems/binary-tree-maximum-path-sum/) | Hard | 树形 DP（后序遍历） |
| `LowestCommonAncestor` | 二叉树的最近公共祖先 | [#236](https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | DFS 后序 |
| `SerializeDeserializeBinaryTree` | 二叉树的序列化与反序列化 | [#297](https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/) | Hard | BFS 层序编解码 |

### 栈 & 单调栈

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `LargestRectangleInHistogram` | 柱状图中最大的矩形 | [#84](https://leetcode.cn/problems/largest-rectangle-in-histogram/) | Hard | 单调递增栈 + 哨兵 |

### 堆 & 二分

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `FindKthLargest` | 数组中的第 K 个最大元素 | [#215](https://leetcode.cn/problems/kth-largest-element-in-an-array/) | Medium | 小顶堆 / 快速选择 |
| `SearchInRotatedArray` | 搜索旋转排序数组 | [#33](https://leetcode.cn/problems/search-in-rotated-sorted-array/) | Medium | 二分（判断有序半段） |

### 链表

| 文件 | 题目 | LeetCode | 难度 | 核心模式 |
|------|------|:--------:|:----:|---------|
| `MergeKSortedLists` | 合并 K 个升序链表 | [#23](https://leetcode.cn/problems/merge-k-sorted-lists/) | Hard | 优先队列（小顶堆） |

---

## 解题模式速查

| 题目关键词 | 对应模式 | 参考实现 |
|-----------|---------|---------|
| 最长/最短子数组、子串 | 滑动窗口 | `LongestSubstringWithoutRepeating` |
| 有序数组查找 | 二分查找 | `SearchInRotatedArray` |
| 所有方案枚举（排列/组合/子集） | 回溯 | `Permutations` / `Subsets` |
| 最优子结构、重叠子问题 | 动态规划 | `CoinChange` / `EditDistance` |
| 下一个更大元素、矩形面积最大 | 单调栈 | `LargestRectangleInHistogram` |
| 无权图最短路、层级关系 | BFS | `NumberOfIslands` |
| 带权图最短路 | Dijkstra | `NetworkDelayTime` |
| 依赖关系排序、判断环 | 拓扑排序 | `CourseScheduleII` |
| 连通性判断、集合合并 | 并查集 | `NumberOfProvinces` |
| 树的路径最值 | 树形 DP（后序） | `BinaryTreeMaxPathSum` |
| 第 K 大/小元素 | 快速选择 / 小顶堆 | `FindKthLargest` |
| 合并多路有序数据 | 优先队列 | `MergeKSortedLists` |

---

## 代码规范

**实现类**（`src/main/`）

```java
/**
 * 题目：xxx（LeetCode #xxx）
 * 难度：Medium / Hard
 * 模式：xxx
 *
 * 思路：详细描述（3-5 句）
 *
 * 解法对比：
 *   - 解法一：xxx，时间 O(?)，空间 O(?)
 *   - 解法二：xxx，时间 O(?)，空间 O(?)（更优）
 *
 * 时间复杂度：O(?)
 * 空间复杂度：O(?)
 */
public class XxxAlgorithm {
    // 关键步骤有中文行内注释
}
```

**测试类**（`src/test/`）

- 方法名：英文驼峰（`testStandardCase`）
- 中文描述：`@DisplayName("...")`
- 覆盖：正常用例 + 边界用例（空输入、单元素、极值等）

---

## 技术栈

- Java 17
- Maven 3.x
- JUnit 5.10
