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

```java
// 模板：以 i 结尾（或前 i 个）的最优解
dp[0] = base case
for i in 1..n:
    dp[i] = f(dp[0..i-1])

答案：max/min(dp[0..n]) 或 dp[n]
```

**LIS 套路**：
```java
dp[i] = max(dp[j] + 1)，其中 j < i && nums[j] < nums[i]
时间 O(n²) → 二分优化 O(n log n)
```

---

### 1.2 二维 DP
**典型题**：编辑距离 #72、LCS #1143、不同路径 #62

```java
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
```java
if s[i] == t[j]: dp[i][j] = dp[i-1][j-1]
else:            dp[i][j] = 1 + min(dp[i-1][j],   // 删除
                                     dp[i][j-1],   // 插入
                                     dp[i-1][j-1]) // 替换
```

---

### 1.3 背包问题

**0-1 背包**（每个物品只能用一次）：
```java
for i in 1..n:                    // 枚举物品
    for j in W..weight[i]:        // 逆序枚举容量（防重复使用）
        dp[j] = max(dp[j], dp[j - weight[i]] + value[i])
```

**完全背包**（每个物品可无限使用，如零钱兑换）：
```java
for i in 1..n:                    // 枚举物品
    for j in weight[i]..W:        // 正序枚举容量（允许重复使用）
        dp[j] = min(dp[j], dp[j - weight[i]] + 1)
```

**套路识别**：
- 求"恰好装满"→ 初始化 dp[0]=0，其余 INF
- 求"不超过容量的最大值"→ 初始化全 0

**二维费用背包**（两个约束维度，如一和零 #474）：
```java
// dp[i][j] = 最多 i 个 0、j 个 1 时的最多字符串数
for (String s : strs) {
    int zeros = count(s, '0'), ones = count(s, '1');
    for (int i = m; i >= zeros; i--)       // 逆序（0-1背包）
        for (int j = n; j >= ones; j--)
            dp[i][j] = Math.max(dp[i][j], dp[i - zeros][j - ones] + 1);
}
```

---

### 1.4 记忆化搜索（自顶向下 DP）
**典型题**：单词拆分 #139

```java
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

```java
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
```java
int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
// 每次从 (r, c) 扩展四个方向
for (int[] d : dirs) {
    int nr = r + d[0], nc = c + d[1];
    if (合法 && 未访问) { 加入队列 }
}
```

**多源 BFS**（多个起点同时扩展，腐烂的橘子 #994、01矩阵 #542）：
```java
// 关键：将所有源点同时入队，dist 初始化为 0，等价于虚拟超级源点
int[][] dist = new int[m][n];
Queue<int[]> queue = new LinkedList<>();
for (int r = 0; r < m; r++)
    for (int c = 0; c < n; c++)
        if (是源点) { dist[r][c] = 0; queue.offer(new int[]{r, c}); }
        else dist[r][c] = -1;  // 标记未访问

int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
while (!queue.isEmpty()) {
    int[] cur = queue.poll();
    for (int[] d : dirs) {
        int nr = cur[0] + d[0], nc = cur[1] + d[1];
        if (合法 && dist[nr][nc] == -1) {
            dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
            queue.offer(new int[]{nr, nc});
        }
    }
}
```

---

### 2.2 DFS（连通分量 / 路径搜索）

```java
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

```java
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

```java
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

```java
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
```java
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
```java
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
```java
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
```java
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
```java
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
```java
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

```java
int left = 0, right = n - 1;
while (left < right) {
    if (满足条件) { 记录结果; left++; right--; }
    else if (左边不足) left++;
    else right--;
}
```

### 5.2 同向双指针（快慢指针）
**适用**：链表环检测、原地删除

```java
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

### 5.3 三数之和（固定 + 相向双指针）
**典型题**：三数之和 #15、最接近的三数之和 #16

```java
// 关键：先排序，固定 i，left/right 向中间夹逼，注意跳过重复
Arrays.sort(nums);
for (int i = 0; i < n - 2; i++) {
    if (i > 0 && nums[i] == nums[i - 1]) continue;  // 外层去重
    int left = i + 1, right = n - 1;
    while (left < right) {
        int sum = nums[i] + nums[left] + nums[right];
        if (sum == 0) {
            result.add(Arrays.asList(nums[i], nums[left], nums[right]));
            while (left < right && nums[left] == nums[left + 1]) left++;   // 内层去重
            while (left < right && nums[right] == nums[right - 1]) right--;
            left++; right--;
        } else if (sum < 0) left++;
        else right--;
    }
}
```

---

## 六、单调栈 / 单调队列

### 6.1 单调栈
**核心**：维护一个单调递增/递减的栈
**适用**：下一个更大元素、柱状图最大矩形

```java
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

### 6.2 单调队列（滑动窗口最值）
**适用**：固定窗口内的最大/最小值，O(n)
**典型题**：滑动窗口最大值 #239、跳跃游戏 VI #1696

```java
// 单调递减双端队列 → 维护窗口内最大值
Deque<Integer> deque = new ArrayDeque<>();  // 存下标
int[] result = new int[n - k + 1];

for (int i = 0; i < n; i++) {
    // 1. 移除已离开窗口的队首元素
    while (!deque.isEmpty() && deque.peekFirst() < i - k + 1)
        deque.pollFirst();
    // 2. 维护单调递减：移除所有比当前值小的队尾元素
    while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i])
        deque.pollLast();
    deque.offerLast(i);
    // 3. 窗口形成后，队首即为最大值
    if (i >= k - 1)
        result[i - k + 1] = nums[deque.peekFirst()];
}
```

**与单调栈的区别**：
- 单调栈：一端进出，处理"历史所有元素"的相对关系
- 单调队列：双端操作，处理"固定窗口内"的最值

---

## 七、二分查找

### 7.1 标准二分（查找精确值）
```java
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

```java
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
```java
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

### 7.4 左/右边界二分（查找首个/末个目标值）
**适用**：有序数组中查找第一个或最后一个满足条件的位置

```java
// 左边界：第一个 >= target 的下标（lower_bound）
int left = 0, right = n;          // 右边界开区间
while (left < right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] < target) left = mid + 1;
    else right = mid;
}
// left == right，即为答案；若 left == n 或 nums[left] != target 则不存在

// 右边界：最后一个 <= target 的下标（upper_bound - 1）
int left = 0, right = n;
while (left < right) {
    int mid = left + (right - left) / 2;
    if (nums[mid] <= target) left = mid + 1;
    else right = mid;
}
// left - 1 即为答案；若 left == 0 或 nums[left-1] != target 则不存在
```

**套路口诀**：
- 找左边界：`nums[mid] < target` 时 `left = mid + 1`，否则 `right = mid`
- 找右边界：`nums[mid] <= target` 时 `left = mid + 1`，否则 `right = mid`，答案取 `left - 1`

---

## 八、树的遍历

### 8.1 DFS 三种顺序
```java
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

```java
// 后序遍历：先处理子树，再汇聚到根
int dfs(TreeNode node) {
    if (node == null) return 0;
    int left = Math.max(0, dfs(node.left));    // 左子树贡献（负数则不选，截断为 0）
    int right = Math.max(0, dfs(node.right));  // 右子树贡献（负数则不选，截断为 0）

    // 用子树结果更新全局答案（经过当前节点的最大路径和）
    ans = Math.max(ans, left + right + node.val);

    // 返回当前子树能提供的最大单侧贡献（只能选左或右，不能拐弯）
    return node.val + Math.max(left, right);
}
```

### 8.3 BFS 层序遍历
```java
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

### 8.4 迭代遍历（栈模拟，面试常考）

```java
// 前序迭代（根→左→右）：先压右再压左
Deque<TreeNode> stack = new ArrayDeque<>();
stack.push(root);
while (!stack.isEmpty()) {
    TreeNode node = stack.pop();
    result.add(node.val);                             // 处理当前节点
    if (node.right != null) stack.push(node.right);  // 先压右（后出）
    if (node.left != null) stack.push(node.left);    // 后压左（先出）
}

// 中序迭代（左→根→右）：一路向左压栈，回溯时处理
Deque<TreeNode> stack = new ArrayDeque<>();
TreeNode cur = root;
while (cur != null || !stack.isEmpty()) {
    while (cur != null) { stack.push(cur); cur = cur.left; }  // 压左链
    cur = stack.pop();
    result.add(cur.val);   // 处理当前节点
    cur = cur.right;       // 转向右子树
}
```

---

## 九、堆（优先队列）

### Top K 问题
```java
// 维护大小为 K 的小顶堆
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
for (int num : nums) {
    minHeap.offer(num);
    if (minHeap.size() > k) minHeap.poll();  // 弹出最小值
}
// 堆中剩余 K 个最大值
```

### 合并 K 个有序序列
```java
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

```java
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

## 十一、前缀和

### 核心思路
预计算前缀和数组，将"区间求和"从 O(n) 降为 O(1)。

### 11.1 一维前缀和
**典型题**：区间和查询、子数组和等于 K #560

```java
// 构建前缀和数组
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++)
    prefix[i + 1] = prefix[i] + nums[i];

// 区间 [l, r] 的和
int rangeSum = prefix[r + 1] - prefix[l];
```

**子数组和等于 K 套路**（哈希表优化）：
```java
// prefix[j] - prefix[i] == k → 找有多少个 prefix[i] == prefix[j] - k
Map<Integer, Integer> map = new HashMap<>();
map.put(0, 1); // 空前缀
int sum = 0, count = 0;
for (int num : nums) {
    sum += num;
    count += map.getOrDefault(sum - k, 0);
    map.merge(sum, 1, Integer::sum);
}
```

### 11.2 二维前缀和
**典型题**：矩阵区域和 #304

```java
// 构建
prefix[i][j] = prefix[i-1][j] + prefix[i][j-1] - prefix[i-1][j-1] + matrix[i-1][j-1]

// 查询 (r1,c1) 到 (r2,c2) 的矩形区域和
sum = prefix[r2+1][c2+1] - prefix[r1][c2+1] - prefix[r2+1][c1] + prefix[r1][c1]
```

### 11.3 差分数组（区间批量修改）
**核心**：O(1) 修改区间，O(n) 还原。前缀和的逆操作。
**典型题**：区间加法 #370、航班预订统计 #1109、拼车 #1094

```java
// 构建差分数组
int[] diff = new int[n + 1];  // 多一位防止越界

// 对区间 [l, r] 统一加 val（O(1)）
void update(int l, int r, int val) {
    diff[l] += val;
    diff[r + 1] -= val;
}

// 还原原数组（对差分数组求前缀和）
int[] result = new int[n];
result[0] = diff[0];
for (int i = 1; i < n; i++)
    result[i] = result[i - 1] + diff[i];
```

**套路识别**：题目涉及"对某段区间批量加/减"→ 差分数组；"查询区间和"→ 前缀和

---

## 十二、贪心

### 核心思路
每一步选择当前最优解，期望全局最优。需要证明贪心选择性质。

### 12.1 区间调度（按结束时间排序）
**典型题**：无重叠区间 #435、用最少箭引爆气球 #452

```java
// 按结束时间升序排列
Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

int count = 1;         // 至少选一个区间
int end = intervals[0][1];
for (int i = 1; i < intervals.length; i++) {
    if (intervals[i][0] >= end) {   // 不重叠，可以选
        count++;
        end = intervals[i][1];
    }
}
// 需要移除的区间数 = intervals.length - count
```

### 12.2 跳跃游戏
**典型题**：跳跃游戏 #55、跳跃游戏 II #45

```java
// 跳跃游戏 II：贪心求最少跳跃次数
int jumps = 0, curEnd = 0, farthest = 0;
for (int i = 0; i < n - 1; i++) {
    farthest = Math.max(farthest, i + nums[i]);
    if (i == curEnd) {     // 到达当前跳跃的边界
        jumps++;
        curEnd = farthest;
    }
}
```

### 12.3 分配问题
**典型题**：分发糖果 #135

```java
// 两次遍历：左到右保证右边比左边大的多分，右到左保证左边比右边大的多分
int[] candies = new int[n];
Arrays.fill(candies, 1);
for (int i = 1; i < n; i++)
    if (ratings[i] > ratings[i - 1]) candies[i] = candies[i - 1] + 1;
for (int i = n - 2; i >= 0; i--)
    if (ratings[i] > ratings[i + 1]) candies[i] = Math.max(candies[i], candies[i + 1] + 1);
```

---

## 十三、位运算

### 核心技巧
```java
x & (x - 1)    // 消除最低位的 1（Brian Kernighan）
x & (-x)       // 提取最低位的 1（lowbit）
x ^ x == 0     // 异或自消
x ^ 0 == x     // 异或恒等
```

### 13.1 只出现一次的数字
**典型题**：#136（一个）、#137（位计数）、#260（两个）

```java
// #136：其他数字出现两次，一个出现一次 → 全部异或
int result = 0;
for (int num : nums) result ^= num;
return result;
```

```java
// #260：两个不同的数各出现一次 → 异或后按某位分组
int xor = 0;
for (int num : nums) xor ^= num;
int diff = xor & (-xor);  // 取最低位的 1，两个数在该位不同
int a = 0, b = 0;
for (int num : nums) {
    if ((num & diff) == 0) a ^= num;
    else b ^= num;
}
```

### 13.2 位操作常用套路
```java
// 判断第 k 位是否为 1
(n >> k) & 1

// 设置第 k 位为 1
n | (1 << k)

// 清除第 k 位
n & ~(1 << k)

// 统计 1 的个数（位计数 / popcount）
int count = 0;
while (n != 0) { n &= (n - 1); count++; }

// 判断是否是 2 的幂
n > 0 && (n & (n - 1)) == 0
```

---

## 十四、区间问题

### 核心套路
1. 按左端点（或右端点）排序
2. 遍历时维护当前区间的边界

### 14.1 合并区间 #56
```java
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
List<int[]> merged = new ArrayList<>();
for (int[] interval : intervals) {
    if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
        merged.add(interval);  // 不重叠，新增
    } else {
        merged.get(merged.size() - 1)[1] =
            Math.max(merged.get(merged.size() - 1)[1], interval[1]); // 合并
    }
}
```

### 14.2 插入区间 #57
```java
// 三段式处理：左侧不重叠 → 重叠合并 → 右侧不重叠
List<int[]> result = new ArrayList<>();
int i = 0;
// 1. 左侧完全不重叠
while (i < n && intervals[i][1] < newInterval[0])
    result.add(intervals[i++]);
// 2. 重叠区间合并
while (i < n && intervals[i][0] <= newInterval[1]) {
    newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
    newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
    i++;
}
result.add(newInterval);
// 3. 右侧完全不重叠
while (i < n) result.add(intervals[i++]);
```

### 14.3 会议室问题（扫描线）
**典型题**：会议室 II #253（最小会议室数）

```java
// 差分/扫描线：将开始和结束拆成事件
int[] starts = new int[n], ends = new int[n];
for (int i = 0; i < n; i++) {
    starts[i] = intervals[i][0];
    ends[i] = intervals[i][1];
}
Arrays.sort(starts);
Arrays.sort(ends);

int rooms = 0, maxRooms = 0, j = 0;
for (int i = 0; i < n; i++) {
    if (starts[i] < ends[j]) rooms++;       // 需要新房间
    else j++;                                // 复用已结束的房间
    maxRooms = Math.max(maxRooms, rooms);
}
```

---

## 十五、Trie（前缀树）

**适用**：字符串前缀匹配、自动补全、单词搜索
**典型题**：实现 Trie #208、单词搜索 II #212、添加与搜索单词 #211

```java
class Trie {
    private Trie[] children = new Trie[26];
    private boolean isEnd = false;

    // 插入单词
    public void insert(String word) {
        Trie node = this;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null)
                node.children[idx] = new Trie();
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    // 精确查找
    public boolean search(String word) {
        Trie node = searchPrefix(word);
        return node != null && node.isEnd;
    }

    // 前缀查找
    public boolean startsWith(String prefix) {
        return searchPrefix(prefix) != null;
    }

    // 公共辅助：沿前缀路径走到底
    private Trie searchPrefix(String prefix) {
        Trie node = this;
        for (char c : prefix.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) return null;
            node = node.children[idx];
        }
        return node;
    }
}
```

**复杂度**：插入/查询均 O(L)，L 为字符串长度；空间 O(总字符数 × 26)

---

## 十六、区间 DP

### 核心思路
`dp[i][j]` 表示区间 `[i, j]` 的最优解，遍历顺序：**先枚举区间长度，再枚举左端点**。

```java
// 初始化：单个元素（长度为 1）
for (int i = 0; i < n; i++) dp[i][i] = base_case;

// 枚举区间长度（从 2 到 n）
for (int len = 2; len <= n; len++) {
    for (int i = 0; i <= n - len; i++) {
        int j = i + len - 1;
        dp[i][j] = INF;
        for (int k = i; k < j; k++) {   // 枚举分割点
            dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k+1][j] + cost(i, k, j));
        }
    }
}
```

**戳气球 #312**（`dp[i][j]` = 消灭开区间 `(i,j)` 内所有气球的最大硬币，i/j 是边界不戳）：
```java
// 枚举最后一个被戳的气球 k
dp[i][j] = max(dp[i][k] + nums[i]*nums[k]*nums[j] + dp[k][j])  // i < k < j
```

**最长回文子序列 #516**：
```java
// dp[i][j] = s[i..j] 的最长回文子序列长度；dp[i][i] = 1
if (s[i] == s[j]) dp[i][j] = dp[i+1][j-1] + 2;
else              dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
```

---

## 十七、状态压缩 DP（Bitmask DP）

### 核心思路
用整数的二进制位表示集合状态，适用于元素数量 ≤ 20 的枚举子集问题。

```java
// dp[mask][i] = 经过 mask 表示的节点集合且最后到达节点 i 的最小代价
int[][] dp = new int[1 << n][n];
for (int[] row : dp) Arrays.fill(row, INF);
dp[1 << start][start] = 0;

for (int mask = 0; mask < (1 << n); mask++) {
    for (int last = 0; last < n; last++) {
        if ((mask & (1 << last)) == 0 || dp[mask][last] == INF) continue;
        for (int next = 0; next < n; next++) {
            if ((mask & (1 << next)) != 0) continue;  // 已访问
            int newMask = mask | (1 << next);
            dp[newMask][next] = Math.min(dp[newMask][next],
                                         dp[mask][last] + dist[last][next]);
        }
    }
}
```

**常用位操作**：
```java
(mask >> i) & 1            // 判断第 i 位是否为 1
mask | (1 << i)            // 加入第 i 个元素
mask ^ (1 << i)            // 删除第 i 个元素（已知该位为 1）
Integer.bitCount(mask)     // 集合大小（元素个数）

// 枚举 mask 的所有非空子集
for (int sub = mask; sub > 0; sub = (sub - 1) & mask) { ... }
```

---

## 十八、Bellman-Ford / SPFA

### 适用场景
含负权边的最短路；检测负权环；有跳数限制的最短路（如最便宜的航班 #787）

**Bellman-Ford**（O(VE)，最多松弛 V-1 轮）：
```java
int[] dist = new int[n];
Arrays.fill(dist, INF);
dist[start] = 0;

for (int i = 0; i < n - 1; i++) {       // 最多 V-1 轮
    for (int[] edge : edges) {           // edge = [from, to, weight]
        int u = edge[0], v = edge[1], w = edge[2];
        if (dist[u] != INF && dist[u] + w < dist[v])
            dist[v] = dist[u] + w;
    }
}
// 第 V 轮仍能松弛 → 存在负权环
```

**SPFA（队列优化版，平均 O(E)）**：
```java
Queue<Integer> queue = new LinkedList<>();
boolean[] inQueue = new boolean[n];
int[] dist = new int[n];
Arrays.fill(dist, INF);
dist[start] = 0;
queue.offer(start);
inQueue[start] = true;

while (!queue.isEmpty()) {
    int u = queue.poll();
    inQueue[u] = false;
    for (int[] edge : graph[u]) {        // edge = [to, weight]
        int v = edge[0], w = edge[1];
        if (dist[u] + w < dist[v]) {
            dist[v] = dist[u] + w;
            if (!inQueue[v]) { queue.offer(v); inQueue[v] = true; }
        }
    }
}
```

**有 K 步限制的套路（#787）**：Bellman-Ford 限制松弛轮数为 K，每轮使用上轮快照防止同轮内多次跳跃。

---

## 十九、Floyd-Warshall（全对最短路）

**适用**：节点数 ≤ 500，求所有节点对最短路，O(V³)

```java
int[][] dist = new int[n][n];
for (int[] row : dist) Arrays.fill(row, INF);
for (int i = 0; i < n; i++) dist[i][i] = 0;
for (int[] edge : edges) dist[edge[0]][edge[1]] = edge[2];  // 初始化边权

// 枚举中间节点 k（顺序不能改变）
for (int k = 0; k < n; k++)
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            if (dist[i][k] != INF && dist[k][j] != INF)
                dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

// dist[i][i] < 0 → 存在负权环
```

---

## 二十、树状数组（Binary Indexed Tree / Fenwick Tree）

**适用**：单点更新 + 前缀和查询，O(log n)；代码比线段树更简洁

```java
int[] bit = new int[n + 1];  // 下标从 1 开始

// 单点更新：将位置 i 的值加 delta
void update(int i, int delta) {
    for (; i <= n; i += i & (-i))   // lowbit(i) = i & (-i)，每次跳到父节点
        bit[i] += delta;
}

// 前缀查询：[1, i] 的和
int query(int i) {
    int sum = 0;
    for (; i > 0; i -= i & (-i))   // 每次去掉最低位的 1
        sum += bit[i];
    return sum;
}

// 区间查询 [l, r]
int rangeQuery(int l, int r) {
    return query(r) - query(l - 1);
}
```

**逆序对套路**（离散化 + 树状数组，O(n log n)）：
```java
// 离散化后从右往左遍历：
// query(nums[i] - 1) = 已处理中比 nums[i] 小的数量（即 nums[i] 右边的逆序对数）
// update(nums[i], 1) 将 nums[i] 计入 BIT
```

**树状数组 vs 线段树对比**：
- 树状数组：代码 ~10 行，仅支持"可差分"的前缀查询（区间和）
- 线段树：代码 ~30 行，支持区间最值、区间批量更新（懒标记），功能更强

---

## 二十一、线段树（Segment Tree）

**适用**：区间查询 + 单点/区间更新，O(log n)；支持区间最值等不可差分操作

```java
int[] tree = new int[4 * n];

// 建树
void build(int[] nums, int node, int start, int end) {
    if (start == end) { tree[node] = nums[start]; return; }
    int mid = (start + end) / 2;
    build(nums, 2*node, start, mid);
    build(nums, 2*node+1, mid+1, end);
    tree[node] = tree[2*node] + tree[2*node+1];  // 可改为 Math.min/max
}

// 单点更新
void update(int node, int start, int end, int idx, int val) {
    if (start == end) { tree[node] = val; return; }
    int mid = (start + end) / 2;
    if (idx <= mid) update(2*node, start, mid, idx, val);
    else            update(2*node+1, mid+1, end, idx, val);
    tree[node] = tree[2*node] + tree[2*node+1];
}

// 区间查询 [l, r]
int query(int node, int start, int end, int l, int r) {
    if (r < start || end < l) return 0;              // 完全不相交
    if (l <= start && end <= r) return tree[node];   // 完全包含
    int mid = (start + end) / 2;
    return query(2*node, start, mid, l, r)
         + query(2*node+1, mid+1, end, l, r);
}
```

---

## 二十二、KMP 字符串匹配

**适用**：在文本串中查找模式串的所有位置，O(n+m)

```java
// 构建 next 数组（部分匹配表）
// next[i] = 模式串 p[0..i] 的最长真前缀 == 真后缀的长度
int[] buildNext(String p) {
    int m = p.length();
    int[] next = new int[m];
    for (int i = 1, k = 0; i < m; i++) {
        while (k > 0 && p.charAt(k) != p.charAt(i)) k = next[k - 1];  // 回退
        if (p.charAt(k) == p.charAt(i)) k++;
        next[i] = k;
    }
    return next;
}

// KMP 匹配，返回所有匹配起始位置
List<Integer> kmp(String text, String pattern) {
    int[] next = buildNext(pattern);
    List<Integer> res = new ArrayList<>();
    for (int i = 0, k = 0; i < text.length(); i++) {
        while (k > 0 && text.charAt(i) != pattern.charAt(k)) k = next[k - 1];
        if (text.charAt(i) == pattern.charAt(k)) k++;
        if (k == pattern.length()) {
            res.add(i - k + 1);   // 找到匹配，起始位置
            k = next[k - 1];      // 继续寻找下一个
        }
    }
    return res;
}
```

---

## 二十三、DFS 版拓扑排序（三色标记）

**适用**：检测有向图中是否存在环；得到逆拓扑序

```java
// 颜色：0 = 未访问（白）；1 = 访问中（灰，在递归栈中）；2 = 已完成（黑）
int[] color = new int[n];
List<Integer> order = new ArrayList<>();
boolean hasCycle = false;

void dfs(int u) {
    if (hasCycle) return;
    color[u] = 1;                                          // 标灰：进入递归栈
    for (int v : graph[u]) {
        if (color[v] == 1) { hasCycle = true; return; }   // 灰→灰：发现环
        if (color[v] == 0) dfs(v);                        // 白→继续搜索
    }
    color[u] = 2;   // 标黑：离开递归栈
    order.add(u);   // 后序加入
}

for (int i = 0; i < n; i++)
    if (color[i] == 0) dfs(i);
Collections.reverse(order);  // 翻转后序得到拓扑序
```

**与 Kahn（BFS）对比**：

| | Kahn（BFS） | DFS 三色 |
|--|--|--|
| 拓扑序 | 直接得到 | 需翻转后序 |
| 检测环 | `order.size() != n` | 遇到灰色节点 |
| 层级信息 | 容易获取 | 不易获取 |
| 代码简洁度 | 略长 | 略短 |

---

## 模式速查表

| 关键词 | 对应模式 |
|--------|---------|
| 最长/最短子数组 | 滑动窗口 |
| 有序数组查找 | 二分查找 |
| 查找第一个/最后一个目标 | 左/右边界二分 |
| 两数之和（有序） | 双指针 |
| 三数之和/多数之和 | 排序 + 相向双指针 |
| 下一个更大元素 | 单调栈 |
| 矩形面积最大 | 单调栈 |
| 滑动窗口最大值 | 单调队列 |
| 最短路（无权） | BFS |
| 多个起点最短距离 | 多源 BFS |
| 最短路（有权） | Dijkstra |
| 依赖关系排序 | 拓扑排序 |
| 连通性判断 | 并查集 / DFS |
| 所有方案枚举 | 回溯 |
| 最优子结构 | 动态规划 |
| 恰好装满 / 物品选择限制 | 背包 DP（0-1 / 完全）|
| 字符串拆分 / 分割可行性 | 记忆化搜索 / DP |
| 两个约束维度的背包 | 二维费用背包 |
| 子数组/子串计数 | 前缀和 |
| 区间批量修改 | 差分数组 |
| 树的路径最值 | 树形DP（后序） |
| 第 K 大/小 | 快速选择 / 小顶堆 |
| 区间和查询 | 前缀和 |
| 活动安排/最少移除 | 贪心（区间调度） |
| 区间合并/插入 | 排序 + 线性扫描 |
| 最少会议室 | 扫描线 / 差分 |
| 只出现一次 | 位运算（异或） |
| 是否 2 的幂 | 位运算 |
| 子数组和等于 K | 前缀和 + 哈希表 |
| 单词前缀匹配/自动补全 | Trie |
| 区间内最优分割/合并 | 区间 DP |
| 集合状态枚举（元素 ≤ 20）| 状态压缩 DP |
| 含负权边的最短路 | Bellman-Ford / SPFA |
| 有跳数限制的最短路 | Bellman-Ford（限松弛轮数）|
| 所有节点对最短路 | Floyd-Warshall |
| 单点更新 + 前缀和查询 | 树状数组（BIT）|
| 区间更新 + 区间最值查询 | 线段树 |
| 逆序对计数 | 树状数组 + 离散化 |
| 字符串模式匹配（精确查找）| KMP |
| 检测有向图环 | DFS 三色标记 |
