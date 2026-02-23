package com.joker.algorithms.backtracking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 题目：N 皇后（LeetCode #51）
 * 难度：Hard（回溯模板的极致应用）
 * 模式：回溯 + 三维约束剪枝
 *
 * 思路：
 *   逐行放置皇后，每行只放一个。
 *   用三个集合记录已被占用的列、主对角线、反对角线：
 *     - 列冲突：col 相同
 *     - 主对角线冲突：row - col 相同
 *     - 反对角线冲突：row + col 相同
 *   每次尝试在当前行的每一列放置，若三个约束均不冲突则递归下一行。
 *
 * 时间复杂度：O(n!)
 * 空间复杂度：O(n)
 */
public class NQueens {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        int[] queens = new int[n]; // queens[row] = col，表示第 row 行的皇后在第 col 列
        Set<Integer> cols = new HashSet<>();   // 已占用的列
        Set<Integer> diag1 = new HashSet<>();  // 已占用的主对角线（row - col）
        Set<Integer> diag2 = new HashSet<>();  // 已占用的反对角线（row + col）
        backtrack(n, 0, queens, cols, diag1, diag2, result);
        return result;
    }

    private void backtrack(int n, int row, int[] queens,
                           Set<Integer> cols, Set<Integer> diag1, Set<Integer> diag2,
                           List<List<String>> result) {
        if (row == n) {
            result.add(buildBoard(queens, n));
            return;
        }
        for (int col = 0; col < n; col++) {
            // 检查三个约束
            if (cols.contains(col)) continue;
            if (diag1.contains(row - col)) continue; // 主对角线
            if (diag2.contains(row + col)) continue; // 反对角线

            // 放置皇后
            queens[row] = col;
            cols.add(col);
            diag1.add(row - col);
            diag2.add(row + col);

            backtrack(n, row + 1, queens, cols, diag1, diag2, result);

            // 撤销
            cols.remove(col);
            diag1.remove(row - col);
            diag2.remove(row + col);
        }
    }

    private List<String> buildBoard(int[] queens, int n) {
        List<String> board = new ArrayList<>();
        for (int row = 0; row < n; row++) {
            char[] line = new char[n];
            java.util.Arrays.fill(line, '.');
            line[queens[row]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }
}
