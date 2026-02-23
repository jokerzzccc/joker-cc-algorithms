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
 * 时间复杂度：O(m × n)
 * 空间复杂度：O(m × n)
 */
public class LongestCommonSubsequence {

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
}
