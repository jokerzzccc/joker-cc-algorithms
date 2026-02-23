package com.joker.algorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * 题目：网络延迟时间（LeetCode #743）
 * 难度：Medium
 * 模式：Dijkstra 单源最短路
 *
 * 思路：
 *   从节点 k 出发，求到达所有节点的最短距离，答案为所有最短距离的最大值。
 *   若存在不可达节点，返回 -1。
 *
 *   Dijkstra 步骤：
 *     1. 初始化 dist[] = INF，dist[k] = 0
 *     2. 用小顶堆（最短距离优先）驱动 BFS
 *     3. 每次弹出距离最小的节点，松弛其邻居
 *     4. 跳过已处理的过期状态（堆中距离 > dist[u]）
 *
 * 时间复杂度：O((V + E) log V)
 * 空间复杂度：O(V + E)
 */
public class NetworkDelayTime {

    public int networkDelayTime(int[][] times, int n, int k) {
        // 构建邻接表：graph[u] = [{v, w}, ...]
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for (int[] t : times) graph.get(t[0]).add(new int[]{t[1], t[2]});

        // 初始化距离数组
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // 小顶堆：[当前距离, 节点编号]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            // 跳过过期状态（已找到更短路径）
            if (d > dist[u]) continue;

            for (int[] edge : graph.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }

        // 取所有节点最短距离的最大值
        int ans = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1; // 存在不可达节点
            ans = Math.max(ans, dist[i]);
        }
        return ans;
    }
}
