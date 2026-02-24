package com.joker.algorithms.dp;

/**
 * 题目：最长公共子序列（LeetCode #1143）
 * 难度：Medium
 * 模式：二维 DP
 *
 * 思路：
 *   dp[i][j] 表示 text1 前 i 个字符与 text2 前 j 个字符的最长公共子序列长度。
 *
 *   状态转移：
 *     若 text1[i-1] == text2[j-1]：dp[i][j] = dp[i-1][j-1] + 1（当前字符匹配）
 *     否则：dp[i][j] = max(dp[i-1][j], dp[i][j-1])（跳过其中一个字符）
 *
 *   与编辑距离的区别：
 *     LCS 只允许"跳过"（不考虑替换），编辑距离允许插入/删除/替换。
 *
 *   解法对比：
 *   - 解法一（标准 2D DP）：直观易理解，时间 O(m×n)，空间 O(m×n)
 *   - 解法二（滚动数组优化）：单行 DP + prev 变量，时间 O(m×n)，空间 O(n)
 *
 * 时间复杂度：O(m × n)
 * 空间复杂度：O(m × n) 解法一，O(n) 解法二
 */
public class LongestCommonSubsequence {

    /**
     * 解法一：标准二维 DP
     */
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        // dp[i][j]：text1[0..i-1] 与 text2[0..j-1] 的 LCS 长度
        int[][] dp = new int[m + 1][n + 1];
        // 初始值全为 0（空字符串的 LCS 为 0）

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    // 当前字符匹配，LCS 延长 1
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // 当前字符不匹配，取跳过 text1[i] 或跳过 text2[j] 的较大值
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[m][n];
    }

    /**
     * 解法二：滚动数组优化，空间 O(n)
     * 核心技巧：dp[i][j] 只依赖 dp[i-1][j-1]、dp[i-1][j]、dp[i][j-1]，
     * 用单行数组 + prev 变量保存左上角值（dp[i-1][j-1]）即可
     */
    public int longestCommonSubsequenceOptimized(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            int prev = 0; // 保存 dp[i-1][j-1]，即左上角的值
            for (int j = 1; j <= n; j++) {
                int temp = dp[j]; // 暂存 dp[i-1][j]（下轮变为 dp[i-1][j-1]）
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = prev + 1; // 匹配，从左上角转移
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]); // 取上方或左方较大值
                }
                prev = temp;
            }
        }
        return dp[n];
    }
}
