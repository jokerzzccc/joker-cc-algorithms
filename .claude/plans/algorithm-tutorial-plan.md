# 算法教程项目计划（Java · LeetCode 中上难度）

## 用户需求确认

- **组织形式**：混合（分类 + 模式说明）
- **重点分类**：动态规划（DP）、图论、回溯 / 搜索
- **注释语言**：中文
- **内容深度**：实现 + 详细解析（代码 + 图文注释 + 复杂度分析 + 多种解法对比）

---

## 项目结构

```
joker-claude-project-04-algorithms/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/joker/algorithms/
    │   ├── array/          # 数组 & 双指针 & 滑动窗口
    │   ├── linkedlist/     # 链表
    │   ├── tree/           # 二叉树
    │   ├── graph/          # 图论（重点）
    │   ├── dp/             # 动态规划（重点）
    │   ├── backtracking/   # 回溯搜索（重点）
    │   ├── binarysearch/   # 二分查找
    │   ├── stack/          # 栈 & 单调栈
    │   ├── heap/           # 堆 & 优先队列
    │   └── unionfind/      # 并查集（目录已建，实现待扩展；当前并查集代码在 graph/NumberOfProvinces.java）
    └── test/java/com/joker/algorithms/
        └── （镜像 main 目录结构）
```

---

## 技术栈

- **Java 17**
- **Maven 3.x**（pom.xml 含 JUnit 5）
- **JUnit 5**（每个算法配套单元测试，覆盖率 ≥ 80%）

---

## 算法清单（按重点分类优先）

### 动态规划（DP）— 重点，5 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `LongestIncreasingSubsequence.java` | 最长递增子序列 | #300 | 1D DP / 二分优化 |
| `CoinChange.java` | 零钱兑换 | #322 | 完全背包 |
| `EditDistance.java` | 编辑距离 | #72 | 2D DP |
| `WordBreak.java` | 单词拆分 | #139 | 记忆化搜索 |
| `LongestCommonSubsequence.java` | 最长公共子序列 | #1143 | 2D DP |

### 图论 — 重点，5 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `CourseScheduleII.java` | 课程表 II | #210 | 拓扑排序（BFS/Kahn） |
| `NumberOfIslands.java` | 岛屿数量 | #200 | DFS / BFS 连通分量 |
| `ShortestPathBinaryMatrix.java` | 最短路径 | #1091 | BFS 最短路 |
| `NetworkDelayTime.java` | 网络延迟时间 | #743 | Dijkstra 最短路 |
| `NumberOfProvinces.java` | 省份数量 | #547 | 并查集 / DFS |

### 回溯 / 搜索 — 重点，4 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `Permutations.java` | 全排列 I / II | #46 / #47 | 回溯 + used 数组 + 去重 |
| `Subsets.java` | 子集 I / II | #78 / #90 | 回溯 + start 参数 + 同层剪枝 |
| `CombinationSumII.java` | 组合总和 II | #40 | 回溯 + 剪枝 |
| `NQueens.java` | N 皇后 | #51 | 回溯 + 约束剪枝 |

### 数组 & 滑动窗口 — 4 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `SlidingWindowMaximum.java` | 滑动窗口最大值 | #239 | 单调双端队列 |
| `LongestSubstringWithoutRepeating.java` | 无重复最长子串 | #3 | 滑动窗口 |
| `TrappingRainWater.java` | 接雨水 | #42 | 双指针 |
| `ProductOfArrayExceptSelf.java` | 除自身以外数组乘积 | #238 | 前缀积 |

### 树 — 3 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `BinaryTreeMaxPathSum.java` | 二叉树最大路径和 | #124 | 树形DP |
| `LowestCommonAncestor.java` | 最近公共祖先 | #236 | DFS 后序 |
| `SerializeDeserializeBinaryTree.java` | 序列化与反序列化 | #297 | BFS + 编解码 |

### 其他 — 4 题
| 文件 | 题目 | LeetCode | 模式 |
|------|------|----------|------|
| `LargestRectangleInHistogram.java` | 柱状图最大矩形 | #84 | 单调栈 |
| `FindKthLargest.java` | 第 K 大元素 | #215 | 快速选择 / 小顶堆 |
| `SearchInRotatedArray.java` | 搜索旋转排序数组 | #33 | 二分查找 |
| `MergeKSortedLists.java` | 合并 K 个升序链表 | #23 | 优先队列 |

---

## 每个文件内容规范

```java
/**
 * 题目：xxx（LeetCode #xxx）
 * 难度：Medium / Medium-Hard
 * 模式：xxx（如：回溯剪枝、滑动窗口）
 *
 * 思路：
 *   详细描述核心思路，3-5 句话
 *
 * 解法对比：
 *   - 解法一：xxx，时间 O(?)，空间 O(?)
 *   - 解法二：xxx，时间 O(?)，空间 O(?)（更优）
 *
 * 时间复杂度：O(?)
 * 空间复杂度：O(?)
 */
public class XxxAlgorithm {
    // 关键步骤有中文注释
}
```

---

## 实现阶段

| 阶段 | 内容 | 状态 |
|------|------|------|
| Phase 1 | pom.xml + 目录结构 + README.md | ✅ 完成 |
| Phase 2 | 重点：DP（5）+ 图论（5）+ 回溯（4）| ✅ 完成（14 题）|
| Phase 3 | 数组（4）+ 树（3）+ 其他（4）| ✅ 完成（11 题，累计 25 题全部实现）|
| Phase 4 | `mvn test` 全部通过 | ✅ 完成（149 tests, 0 failures）|
| Phase 5 | 模板补充：区间DP、Bitmask DP、Bellman-Ford、Floyd-Warshall、树状数组、线段树、KMP、DFS三色拓扑排序 | ✅ 完成（模板已就绪，Java 实现待扩展）|

---

## 待扩展方向

以下模式已在 `algorithm-templates.md` 中有完整模板，可按需添加 Java 实现：

### 基础扩展（模板已就绪）

| 模式 | 候选题目 | 模板章节 |
|------|---------|---------|
| 前缀和 | 子数组和等于 K #560、二维区域和 #304 | 十一 |
| 贪心 | 无重叠区间 #435、跳跃游戏 II #45 | 十二 |
| 位运算 | 只出现一次的数字 #136/#260 | 十三 |
| 区间问题 | 合并区间 #56、会议室 II #253 | 十四 |
| Trie | 实现 Trie #208、单词搜索 II #212 | 十五 |

### 高级扩展（模板已就绪）

| 模式 | 候选题目 | 模板章节 |
|------|---------|---------|
| 区间 DP | 戳气球 #312、最长回文子序列 #516 | 十六 |
| 状态压缩 DP | 最短路径访问所有节点 #847 | 十七 |
| Bellman-Ford / SPFA | 最便宜的航班 #787 | 十八 |
| Floyd-Warshall | 最小城市邻居数 #1334 | 十九 |
| 树状数组 | 区域和检索（可修改）#307、逆序对 | 二十 |
| 线段树 | 区域和检索（可修改）#307 | 二十一 |
| KMP | 实现 strStr() #28、重复的子字符串 #459 | 二十二 |
| DFS 三色拓扑排序 | 课程表 #207、冗余连接 II #685 | 二十三 |

---

## 验证方式

```bash
mvn compile
mvn test
```
