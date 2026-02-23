package com.joker.algorithms.graph;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 题目：岛屿数量（LeetCode #200）
 * 难度：Medium
 * 模式：DFS / BFS 连通分量
 *
 * 思路：
 *   遍历网格，遇到 '1' 时说明发现一个新岛屿，计数 +1。
 *   随即用 DFS/BFS 将该岛屿所有相连的 '1' 标记为已访问（改为 '0'），
 *   避免重复计数。
 *
 *   解法对比：
 *   - DFS：代码简洁，递归调用栈深度为岛屿大小（极端情况可能栈溢出）
 *   - BFS：显式队列，无栈溢出风险，适合超大网格
 *
 * 时间复杂度：O(m × n)
 * 空间复杂度：O(m × n)（递归栈 / 队列）
 */
public class NumberOfIslands {

    private static final int[][] DIRS = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

    /**
     * 解法一：DFS
     */
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    dfs(grid, r, c); // 沉没整个岛屿
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int r, int c) {
        // 越界或已是水（'0'）则返回
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') return;
        grid[r][c] = '0'; // 标记为已访问
        for (int[] d : DIRS) dfs(grid, r + d[0], c + d[1]);
    }

    /**
     * 解法二：BFS
     */
    public int numIslandsBFS(char[][] grid) {
        int count = 0;
        int rows = grid.length, cols = grid[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    // BFS 沉没整个岛屿
                    Queue<int[]> queue = new LinkedList<>();
                    queue.offer(new int[]{r, c});
                    grid[r][c] = '0';
                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        for (int[] d : DIRS) {
                            int nr = cur[0] + d[0], nc = cur[1] + d[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
