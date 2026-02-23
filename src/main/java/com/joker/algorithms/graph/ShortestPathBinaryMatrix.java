package com.joker.algorithms.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 题目：二进制矩阵中的最短路径（LeetCode #1091）
 * 难度：Medium
 * 模式：BFS 最短路（无权图）
 *
 * 思路：
 *   在 n×n 的二进制网格中，从左上角 (0,0) 到右下角 (n-1,n-1) 的最短畅通路径。
 *   路径只能经过值为 0 的格子，可以沿 8 个方向移动（上下左右 + 四条对角线）。
 *   无权图中 BFS 天然保证第一次到达终点时路径最短。
 *
 *   解法对比：
 *   - 标准 BFS：按层扩展，第一次到达终点即为最短路径，时间 O(n²)
 *   - A* 搜索：用切比雪夫距离做启发函数，可加速搜索但最坏仍为 O(n²)
 *
 * 时间复杂度：O(n²)
 * 空间复杂度：O(n²)
 */
public class ShortestPathBinaryMatrix {

    // 8 个方向：上下左右 + 四条对角线
    private static final int[][] DIRS = {
        {0, 1}, {0, -1}, {1, 0}, {-1, 0},
        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    /**
     * 解法一：标准 BFS
     *
     * @param grid n×n 二进制矩阵，0 表示可通行，1 表示障碍
     * @return 最短路径长度（格子数），无法到达返回 -1
     */
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        // 起点或终点被堵则无解
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        grid[0][0] = 1; // 用 1 标记已访问（原值为 0 才入队）
        int pathLen = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                int r = cur[0], c = cur[1];
                // 到达终点
                if (r == n - 1 && c == n - 1) return pathLen;
                // 向 8 个方向扩展
                for (int[] d : DIRS) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1; // 标记已访问
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            pathLen++;
        }
        return -1; // 无法到达
    }

    /**
     * 解法二：不修改原数组的 BFS（使用独立 visited 数组）
     */
    public int shortestPathBinaryMatrixSafe(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) return -1;

        boolean[][] visited = new boolean[n][n];
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        visited[0][0] = true;
        int pathLen = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cur = queue.poll();
                int r = cur[0], c = cur[1];
                if (r == n - 1 && c == n - 1) return pathLen;
                for (int[] d : DIRS) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n
                            && grid[nr][nc] == 0 && !visited[nr][nc]) {
                        visited[nr][nc] = true;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            pathLen++;
        }
        return -1;
    }
}
