# 算法解题模板 & 套路总结

---

## 一、动态规划（DP）

### 核心思路
1. 定义状态 `dp[i]` 的含义
2. 推导状态转移方程
3. 确定初始值和遍历顺序

---

### 1.1 一维 DP（线性 DP）
**典型题**：LIS #300、零钱兑换 #322、爬楼梯

```
// 模板：以 i 结尾（或前 i 个）的最优解
dp[0] = base case
for i in 1..n:
    dp[i] = f(dp[0..i-1])

答案：max/min(dp[0..n]) 或 dp[n]
```

**LIS 套路**：
```
dp[i] = max(dp[j] + 1)，其中 j < i && nums[j] < nums[i]
时间 O(n²) → 二分优化 O(n log n)
```

---

### 1.2 二维 DP
**典型题**：编辑距离 #72、LCS #1143、不同路径 #62

```
// 模板
dp[0][j] = base case（第一行）
dp[i][0] = base case（第一列）
for i in 1..m:
    for j in 1..n:
        if 匹配条件:
            dp[i][j] = dp[i-1][j-1] + ...
        else:
            dp[i][j] = min/max(dp[i-1][j], dp[i][j-1], ...)
```

**编辑距离核心**：
```
if s[i] == t[j]: dp[i][j] = dp[i-1][j-1]
else:            dp[i][j] = 1 + min(dp[i-1][j],   // 删除
                                     dp[i][j-1],   // 插入
                                     dp[i-1][j-1]) // 替换
```

---

### 1.3 背包问题

**0-1 背包**（每个物品只能用一次）：
```
for i in 1..n:                    // 枚举物品
    for j in W..weight[i]:        // 逆序枚举容量（防重复使用）
        dp[j] = max(dp[j], dp[j - weight[i]] + value[i])
```

**完全背包**（每个物品可无限使用，如零钱兑换）：
```
for i in 1..n:                    // 枚举物品
    for j in weight[i]..W:        // 正序枚举容量（允许重复使用）
        dp[j] = min(dp[j], dp[j - weight[i]] + 1)
```

**套路识别**：
- 求"恰好装满"→ 初始化 dp[0]=0，其余 INF
- 求"不超过容量的最大值"→ 初始化全 0

---

### 1.4 记忆化搜索（自顶向下 DP）
**典型题**：单词拆分 #139

```
Map<Integer, Boolean> memo = new HashMap<>();

boolean dfs(int start) {
    if (start == s.length()) return true;
    if (memo.containsKey(start)) return memo.get(start);

    for (int end = start + 1; end <= s.length(); end++) {
        if (wordSet.contains(s.substring(start, end)) && dfs(end)) {
            memo.put(start, true);
            return true;
        }
    }
    memo.put(start, false);
    return false;
}
```

---

## 二、图论

### 2.1 BFS（层序遍历 / 最短路）
**适用**：无权图最短路、层级关系

```
Queue<Integer> queue = new LinkedList<>();
boolean[] visited = new boolean[n];
queue.offer(start);
visited[start] = true;
int steps = 0;

while (!queue.isEmpty()) {
    int size = queue.size();
    for (int i = 0; i < size; i++) {       // 按层遍历
        int node = queue.poll();
        if (node == target) return steps;
        for (int next : graph[node]) {
            if (!visited[next]) {
                visited[next] = true;
                queue.offer(next);
            }
        }
    }
    steps++;
}
```

**矩阵 BFS 套路**（岛屿、最短路径）：
```
int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
// 每次从 (r, c) 扩展四个方向
for (int[] d : dirs) {
    int nr = r + d[0], nc = c + d[1];
    if (合法 && 未访问) { 加入队列 }
}
```

---

### 2.2 DFS（连通分量 / 路径搜索）

```
boolean[] visited = new boolean[n];

void dfs(int node) {
    visited[node] = true;
    // 处理当前节点
    for (int next : graph[node]) {
        if (!visited[next]) {
            dfs(next);
        }
    }
}
```

---

### 2.3 拓扑排序（Kahn 算法 / BFS）
**适用**：有向无环图（DAG）、依赖关系、课程表

```
// 1. 统计入度
int[] inDegree = new int[n];
for (int[] edge : edges) inDegree[edge[1]]++;

// 2. 入度为 0 的节点入队
Queue<Integer> queue = new LinkedList<>();
for (int i = 0; i < n; i++)
    if (inDegree[i] == 0) queue.offer(i);

// 3. BFS 处理
List<Integer> order = new ArrayList<>();
while (!queue.isEmpty()) {
    int node = queue.poll();
    order.add(node);
    for (int next : graph[node]) {
        if (--inDegree[next] == 0)
            queue.offer(next);
    }
}

// 4. 判断是否存在环
return order.size() == n ? order : new int[0];
```

---

### 2.4 Dijkstra（带权最短路）
**适用**：非负权重图

```
// 小顶堆：[距离, 节点]
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
int[] dist = new int[n];
Arrays.fill(dist, INF);
dist[start] = 0;
pq.offer(new int[]{0, start});

while (!pq.isEmpty()) {
    int[] cur = pq.poll();
    int d = cur[0], u = cur[1];
    if (d > dist[u]) continue;      // 跳过过期状态
    for (int[] edge : graph[u]) {   // [邻居, 权重]
        int v = edge[0], w = edge[1];
        if (dist[u] + w < dist[v]) {
            dist[v] = dist[u] + w;
            pq.offer(new int[]{dist[v], v});
        }
    }
}
```

---

### 2.5 并查集（Union-Find）
**适用**：连通性判断、合并集合

```
int[] parent = new int[n];
int[] rank = new int[n];

// 初始化：每个节点指向自身
for (int i = 0; i < n; i++) parent[i] = i;

// 查找（路径压缩）
int find(int x) {
    if (parent[x] != x)
        parent[x] = find(parent[x]);
    return parent[x];
}

// 合并（按秩合并）
boolean union(int x, int y) {
    int px = find(x), py = find(y);
    if (px == py) return false;      // 已连通
    if (rank[px] < rank[py]) { int t = px; px = py; py = t; }
    parent[py] = px;
    if (rank[px] == rank[py]) rank[px]++;
    return true;
}
```

---

## 三、回溯 / 搜索

### 核心框架
```
void backtrack(路径, 选择列表) {
    if (终止条件) {
        result.add(new ArrayList<>(路径));
        return;
    }
    for (选择 in 选择列表) {
        if (剪枝条件) continue;
        路径.add(选择);         // 做选择
        backtrack(路径, 新选择列表);
        路径.remove(last);      // 撤销选择
    }
}
```

---

### 3.1 全排列（元素不重复）#46
```
// 关键：used 数组标记已选择元素
boolean[] used = new boolean[n];

void backtrack(int[] nums, List<Integer> path) {
    if (path.size() == nums.length) { result.add(...); return; }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        used[i] = true;
        path.add(nums[i]);
        backtrack(nums, path);
        path.remove(path.size() - 1);
        used[i] = false;
    }
}
```

**含重复元素**：先排序，再加剪枝 `if (i > 0 && nums[i] == nums[i-1] && !used[i-1]) continue;`

---

### 3.2 子集 / 组合（从 start 开始枚举）
```
// 关键：start 参数避免重复，每次从 i+1 开始
void backtrack(int[] nums, int start, List<Integer> path) {
    result.add(new ArrayList<>(path));   // 每个状态都是一个子集
    for (int i = start; i < nums.length; i++) {
        // 含重复时剪枝：if (i > start && nums[i] == nums[i-1]) continue;
        path.add(nums[i]);
        backtrack(nums, i + 1, path);
        path.remove(path.size() - 1);
    }
}
```

---

### 3.3 N 皇后约束剪枝
```
// 三个集合标记冲突列、主对角线、反对角线
Set<Integer> cols, diag1, diag2;

void backtrack(int row) {
    if (row == n) { 记录结果; return; }
    for (int col = 0; col < n; col++) {
        if (cols.contains(col)) continue;
        if (diag1.contains(row - col)) continue;   // 主对角线
        if (diag2.contains(row + col)) continue;   // 反对角线
        放置皇后，更新集合;
        backtrack(row + 1);
        撤销，更新集合;
    }
}
```

---

## 四、滑动窗口

### 不定长窗口（最长/最短子数组）
```
int left = 0, right = 0;
// 维护窗口内的状态（哈希表、计数等）

while (right < n) {
    // 扩大窗口
    window.add(s[right]);
    right++;

    // 收缩窗口（当不满足条件时）
    while (window 不满足条件) {
        window.remove(s[left]);
        left++;
    }

    // 更新答案
    ans = max(ans, right - left);
}
```

**定长窗口**（固定大小 k）：
```
// 进入窗口
window.add(s[right]);
// 离开窗口
if (right >= k) window.remove(s[right - k]);
// 记录答案
if (right >= k - 1) ans = max(ans, window.max());
```

---

## 五、双指针

### 5.1 相向双指针（两端向中间）
**适用**：有序数组、接雨水、回文判断

```
int left = 0, right = n - 1;
while (left < right) {
    if (满足条件) { 记录结果; left++; right--; }
    else if (左边不足) left++;
    else right--;
}
```

### 5.2 同向双指针（快慢指针）
**适用**：链表环检测、原地删除

```
// 链表环检测（Floyd）
ListNode slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {
        // 有环，找入口
        slow = head;
        while (slow != fast) { slow = slow.next; fast = fast.next; }
        return slow; // 环入口
    }
}
return null; // 无环
```

---

## 六、单调栈

### 核心：维护一个单调递增/递减的栈
**适用**：下一个更大元素、柱状图最大矩形

```
// 单调递减栈 → 求右边第一个更大元素
Deque<Integer> stack = new ArrayDeque<>();
int[] result = new int[n];

for (int i = 0; i < n; i++) {
    // 当栈顶元素 < 当前元素，栈顶找到了"右边第一个更大"
    while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
        result[stack.pop()] = nums[i];
    }
    stack.push(i);
}
```

**柱状图最大矩形套路**：
- 单调递增栈
- 遍历到比栈顶小的元素时，弹出栈顶，计算以栈顶为高的矩形面积
- 左边界 = 新栈顶，右边界 = 当前 i

---

## 七、二分查找

### 7.1 标准二分（查找精确值）
```
int left = 0, right = n - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] == target) return mid;
    else if (nums[mid] < target) left = mid + 1;
    else right = mid - 1;
}
return -1;
```

### 7.2 二分答案（在值域上二分）
**适用**：最小化最大值、最大化最小值

```
// "是否可行"函数
boolean canAchieve(int mid) { ... }

int left = min_val, right = max_val;
while (left < right) {
    int mid = left + (right - left) / 2;
    if (canAchieve(mid)) right = mid;   // 找左边界
    else left = mid + 1;
}
return left;
```

### 7.3 旋转数组二分 #33
```
// 关键：判断哪半边有序
if (nums[left] <= nums[mid]) {
    // 左半有序
    if (nums[left] <= target && target < nums[mid]) right = mid - 1;
    else left = mid + 1;
} else {
    // 右半有序
    if (nums[mid] < target && target <= nums[right]) left = mid + 1;
    else right = mid - 1;
}
```

---

## 八、树的遍历

### 8.1 DFS 三种顺序
```
void dfs(TreeNode node) {
    if (node == null) return;
    // 前序：处理 node（根→左→右）
    dfs(node.left);
    // 中序：处理 node（左→根→右）
    dfs(node.right);
    // 后序：处理 node（左→右→根）
}
```

### 8.2 树形 DP（后序 + 返回值）
**典型题**：最大路径和 #124、最近公共祖先 #236

```
// 后序遍历：先处理子树，再汇聚到根
int dfs(TreeNode node) {
    if (node == null) return 0;
    int left = dfs(node.left);    // 左子树结果
    int right = dfs(node.right);  // 右子树结果

    // 用子树结果更新全局答案
    ans = Math.max(ans, left + right + node.val);

    // 返回当前子树能提供的最大贡献
    return node.val + Math.max(left, right);
}
```

### 8.3 BFS 层序遍历
```
Queue<TreeNode> queue = new LinkedList<>();
queue.offer(root);
while (!queue.isEmpty()) {
    int size = queue.size();
    List<Integer> level = new ArrayList<>();
    for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        level.add(node.val);
        if (node.left != null) queue.offer(node.left);
        if (node.right != null) queue.offer(node.right);
    }
    result.add(level);
}
```

---

## 九、堆（优先队列）

### Top K 问题
```
// 维护大小为 K 的小顶堆
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
for (int num : nums) {
    minHeap.offer(num);
    if (minHeap.size() > k) minHeap.poll();  // 弹出最小值
}
// 堆中剩余 K 个最大值
```

### 合并 K 个有序序列
```
// 小顶堆：[值, 来自哪个序列, 该序列下一个位置]
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
// 初始化：每个序列的第一个元素入堆
while (!pq.isEmpty()) {
    int[] cur = pq.poll();
    // 将 cur 所在序列的下一个元素入堆
}
```

---

## 十、快速选择（Top K）

**适用**：第 K 大/小元素，O(n) 平均

```
int quickSelect(int[] nums, int left, int right, int k) {
    int pivot = partition(nums, left, right);
    if (pivot == k) return nums[k];
    else if (pivot < k) return quickSelect(nums, pivot + 1, right, k);
    else return quickSelect(nums, left, pivot - 1, k);
}

int partition(int[] nums, int left, int right) {
    int pivot = nums[right];
    int i = left;
    for (int j = left; j < right; j++) {
        if (nums[j] >= pivot) swap(nums, i++, j);   // 降序分区（求第K大）
    }
    swap(nums, i, right);
    return i;
}
```

---

## 模式速查表

| 关键词 | 对应模式 |
|--------|---------|
| 最长/最短子数组 | 滑动窗口 |
| 有序数组查找 | 二分查找 |
| 两数之和（有序） | 双指针 |
| 下一个更大元素 | 单调栈 |
| 矩形面积最大 | 单调栈 |
| 最短路（无权） | BFS |
| 最短路（有权） | Dijkstra |
| 依赖关系排序 | 拓扑排序 |
| 连通性判断 | 并查集 / DFS |
| 所有方案枚举 | 回溯 |
| 最优子结构 | 动态规划 |
| 子数组/子串计数 | 前缀和 |
| 树的路径最值 | 树形DP（后序） |
| 第 K 大/小 | 快速选择 / 小顶堆 |
