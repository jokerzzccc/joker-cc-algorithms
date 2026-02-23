package com.joker.algorithms.graph;

/**
 * 题目：省份数量（LeetCode #547）
 * 难度：Medium
 * 模式：并查集 / DFS 连通分量
 *
 * 思路：
 *   isConnected[i][j] = 1 表示城市 i 和 j 直接相连。
 *   求连通分量的数量，即"省份"数量。
 *
 *   解法一（并查集）：
 *     初始每个城市是独立集合，遍历所有边，合并相连城市。
 *     最终统计有多少个根节点（独立集合）。
 *
 *   解法二（DFS）：
 *     遍历每个城市，若未访问则从该城市 DFS 访问所有可达城市，计数 +1。
 *
 * 时间复杂度：O(n²)（遍历邻接矩阵）
 * 空间复杂度：O(n)
 */
public class NumberOfProvinces {

    /**
     * 解法一：并查集
     */
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) union(parent, i, j);
            }
        }

        // 统计根节点数量（即省份数）
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (find(parent, i) == i) count++;
        }
        return count;
    }

    private int find(int[] parent, int x) {
        // 路径压缩
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    private void union(int[] parent, int x, int y) {
        parent[find(parent, x)] = find(parent, y);
    }

    /**
     * 解法二：DFS
     */
    public int findCircleNumDFS(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(isConnected, visited, i);
                count++;
            }
        }
        return count;
    }

    private void dfs(int[][] isConnected, boolean[] visited, int i) {
        visited[i] = true;
        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[i][j] == 1 && !visited[j]) dfs(isConnected, visited, j);
        }
    }
}
