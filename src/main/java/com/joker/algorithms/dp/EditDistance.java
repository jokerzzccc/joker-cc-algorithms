package com.joker.algorithms.dp;

/**
 * 题目：编辑距离（LeetCode #72）
 * 难度：Medium-Hard
 * 模式：二维 DP
 *
 * 思路：
 *   dp[i][j] 表示将 word1 前 i 个字符转换为 word2 前 j 个字符所需的最少操作数。
 *
 *   状态转移：
 *     若 word1[i-1] == word2[j-1]：dp[i][j] = dp[i-1][j-1]（无需操作）
 *     否则取三种操作的最小值 + 1：
 *       - 替换：dp[i-1][j-1]（把 word1[i] 替换成 word2[j]）
 *       - 删除：dp[i-1][j]  （删掉 word1[i]）
 *       - 插入：dp[i][j-1]  （在 word1[i] 后插入 word2[j]）
 *
 *   初始化：
 *     dp[i][0] = i（将前 i 个字符全删）
 *     dp[0][j] = j（插入 j 个字符）
 *
 * 时间复杂度：O(m × n)
 * 空间复杂度：O(m × n)，可压缩至 O(n)
 */
public class EditDistance {

    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        // 初始化：word1 前 i 个字符 → 空字符串，需删除 i 次
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        // 初始化：空字符串 → word2 前 j 个字符，需插入 j 次
        for (int j = 0; j <= n; j++) dp[0][j] = j;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，无需操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 取替换、删除、插入三者最小值
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],   // 替换
                                   Math.min(dp[i - 1][j],         // 删除
                                            dp[i][j - 1]));       // 插入
                }
            }
        }
        return dp[m][n];
    }
}
