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
 *   解法对比：
 *   - 解法一（标准 2D DP）：直观易理解，时间 O(m×n)，空间 O(m×n)
 *   - 解法二（滚动数组优化）：只保留两行，时间 O(m×n)，空间 O(n)
 *
 * 时间复杂度：O(m × n)
 * 空间复杂度：O(m × n) 解法一，O(n) 解法二
 */
public class EditDistance {

    /**
     * 解法一：标准二维 DP
     */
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

    /**
     * 解法二：滚动数组优化，空间 O(n)
     * 每行只依赖上一行，因此用两个一维数组交替即可
     */
    public int minDistanceOptimized(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[] prev = new int[n + 1]; // 上一行
        int[] curr = new int[n + 1]; // 当前行

        // 初始化第 0 行：空字符串 → word2 前 j 个字符
        for (int j = 0; j <= n; j++) prev[j] = j;

        for (int i = 1; i <= m; i++) {
            curr[0] = i; // 第 i 行第 0 列：word1 前 i 个字符 → 空字符串
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    curr[j] = prev[j - 1]; // 字符相同，无需操作
                } else {
                    curr[j] = 1 + Math.min(prev[j - 1],         // 替换
                                   Math.min(prev[j],             // 删除
                                            curr[j - 1]));       // 插入
                }
            }
            // 滚动：当前行变为上一行
            int[] temp = prev;
            prev = curr;
            curr = temp;
        }
        return prev[n];
    }
}
