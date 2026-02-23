package com.joker.algorithms.dp;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 题目：单词拆分（LeetCode #139）
 * 难度：Medium
 * 模式：记忆化搜索 / 一维 DP
 *
 * 思路：
 *   解法一（记忆化 DFS）：
 *     从位置 start 开始，枚举所有可能的分割点 end，
 *     若 s[start..end] 在字典中，则递归检查 s[end..] 能否被拆分。
 *     用 memo 缓存每个起点的结果，避免重复计算。
 *
 *   解法二（DP）：
 *     dp[i] 表示 s 前 i 个字符能否被字典单词拆分。
 *     dp[i] = true，若存在 j < i 使得 dp[j] = true 且 s[j..i] 在字典中。
 *
 * 时间复杂度：O(n²)
 * 空间复杂度：O(n)
 */
public class WordBreak {

    /**
     * 解法一：记忆化搜索（自顶向下）
     */
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        Map<Integer, Boolean> memo = new HashMap<>();
        return dfs(s, 0, wordSet, memo);
    }

    private boolean dfs(String s, int start, Set<String> wordSet, Map<Integer, Boolean> memo) {
        // 到达字符串末尾，说明完成拆分
        if (start == s.length()) return true;
        if (memo.containsKey(start)) return memo.get(start);

        for (int end = start + 1; end <= s.length(); end++) {
            // 若当前子串在字典中，且剩余部分也能拆分
            if (wordSet.contains(s.substring(start, end)) && dfs(s, end, wordSet, memo)) {
                memo.put(start, true);
                return true;
            }
        }
        memo.put(start, false);
        return false;
    }

    /**
     * 解法二：动态规划（自底向上）
     */
    public boolean wordBreakDP(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[0] = true; // 空字符串可以被拆分

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                // dp[j] 为真，且 s[j..i] 在字典中
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break; // 找到一种拆分方式即可
                }
            }
        }
        return dp[n];
    }
}
