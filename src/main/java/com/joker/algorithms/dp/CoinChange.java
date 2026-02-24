package com.joker.algorithms.dp;

import java.util.Arrays;

/**
 * 题目：零钱兑换（LeetCode #322）
 * 难度：Medium
 * 模式：完全背包 DP
 *
 * 思路：
 *   经典完全背包问题。每枚硬币可无限使用。
 *
 *   解法对比：
 *   - 解法一（自底向上 DP）：dp[i] = 凑成金额 i 的最少硬币数，
 *     正序遍历（完全背包），时间 O(amount × n)，空间 O(amount)
 *   - 解法二（记忆化 DFS）：自顶向下递归，memo[amount] 缓存结果，
 *     时间 O(amount × n)，空间 O(amount)
 *
 * 时间复杂度：O(amount × n)，n 为硬币种数
 * 空间复杂度：O(amount)
 */
public class CoinChange {

    /**
     * 解法一：自底向上 DP（完全背包）
     */
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        // INF 表示当前金额不可达，用 amount+1 作为哨兵（不会溢出）
        Arrays.fill(dp, amount + 1);
        dp[0] = 0; // 金额为 0 不需要任何硬币

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    // 选用面值 coin 的硬币，从 dp[i-coin] 转移而来
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // 若 dp[amount] 仍是哨兵值，说明无法凑出
        return dp[amount] > amount ? -1 : dp[amount];
    }

    /**
     * 解法二：记忆化 DFS（自顶向下）
     * 与解法一逻辑等价，但递归结构更直观
     */
    public int coinChangeMemo(int[] coins, int amount) {
        // memo[i] = 凑成金额 i 的最少硬币数，-2 表示未计算
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2);
        memo[0] = 0;
        return dfs(coins, amount, memo);
    }

    private int dfs(int[] coins, int amount, int[] memo) {
        if (amount < 0) return -1;
        if (memo[amount] != -2) return memo[amount]; // 已计算过，直接返回

        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            // 递归求解：使用一枚 coin 后的子问题
            int sub = dfs(coins, amount - coin, memo);
            if (sub >= 0) min = Math.min(min, sub + 1);
        }
        // 无法凑出则记 -1
        memo[amount] = (min == Integer.MAX_VALUE) ? -1 : min;
        return memo[amount];
    }
}
