package com.joker.algorithms.dp;

import java.util.Arrays;

/**
 * 题目：零钱兑换（LeetCode #322）
 * 难度：Medium
 * 模式：完全背包 DP
 *
 * 思路：
 *   经典完全背包问题。每枚硬币可无限使用。
 *   dp[i] 表示凑成金额 i 所需的最少硬币数。
 *   状态转移：dp[i] = min(dp[i - coin] + 1)，对所有 coin <= i 成立。
 *   初始化：dp[0] = 0，其余设为 INF（表示不可达）。
 *   正序遍历金额（完全背包允许重复使用）。
 *
 * 时间复杂度：O(amount × n)，n 为硬币种数
 * 空间复杂度：O(amount)
 */
public class CoinChange {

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
}
