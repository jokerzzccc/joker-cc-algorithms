package com.joker.algorithms.dp;

import java.util.Arrays;

/**
 * 题目：最长递增子序列（LeetCode #300）
 * 难度：Medium
 * 模式：一维 DP / 二分优化
 *
 * 思路：
 *   解法一（DP O(n²)）：
 *     dp[i] 表示以 nums[i] 结尾的最长递增子序列长度。
 *     对每个 i，枚举 j < i，若 nums[j] < nums[i]，则 dp[i] = max(dp[i], dp[j]+1)。
 *
 *   解法二（二分 O(n log n)）：
 *     维护一个 tails 数组，tails[i] 表示长度为 i+1 的递增子序列末尾的最小值。
 *     对每个 num，二分找到第一个 >= num 的位置并替换，若超出末尾则追加。
 *     tails 数组长度即为答案。
 *
 * 时间复杂度：O(n²) 解法一，O(n log n) 解法二
 * 空间复杂度：O(n)
 */
public class LongestIncreasingSubsequence {

    /**
     * 解法一：动态规划 O(n²)
     * 易于理解，适合入门
     */
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        // 每个元素单独构成长度为 1 的子序列
        Arrays.fill(dp, 1);

        int ans = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                // nums[i] 可以接在 nums[j] 后面
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    /**
     * 解法二：贪心 + 二分 O(n log n)
     * tails[i] = 长度为 i+1 的所有递增子序列中，末尾元素的最小值
     * 贪心思想：末尾越小，后续可接的元素越多
     */
    public int lengthOfLISOptimized(int[] nums) {
        // tails[i] 表示长度 i+1 的子序列末尾最小值
        int[] tails = new int[nums.length];
        int len = 0; // 当前最长子序列长度

        for (int num : nums) {
            // 二分查找：tails 中第一个 >= num 的位置
            int lo = 0, hi = len;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < num) lo = mid + 1;
                else hi = mid;
            }
            // lo 是替换位置
            tails[lo] = num;
            // 若 lo == len，说明 num 比所有末尾都大，序列可延长
            if (lo == len) len++;
        }
        return len;
    }
}
