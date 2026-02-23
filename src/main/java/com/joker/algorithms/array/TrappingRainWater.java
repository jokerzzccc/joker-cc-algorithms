package com.joker.algorithms.array;

/**
 * 题目：接雨水（LeetCode #42）
 * 难度：Hard
 * 模式：双指针 / 前缀最大值数组
 *
 * 思路：
 *   每个位置能接的雨水 = min(左边最高柱, 右边最高柱) - 当前柱高。
 *
 *   解法一（前缀数组 O(n) 空间）：
 *     预计算每个位置左侧最大值 leftMax[i] 和右侧最大值 rightMax[i]。
 *
 *   解法二（双指针 O(1) 空间）：
 *     左右双指针向中间收缩。
 *     哪侧的最大值更小，哪侧就能确定当前位置的积水（因为另一侧至少有更高的柱）。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(n) 解法一，O(1) 解法二
 */
public class TrappingRainWater {

    /**
     * 解法一：前缀/后缀最大值数组
     */
    public int trap(int[] height) {
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // 预计算左侧最大值
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) leftMax[i] = Math.max(leftMax[i - 1], height[i]);

        // 预计算右侧最大值
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMax[i] = Math.max(rightMax[i + 1], height[i]);

        // 累加每个位置的积水
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return ans;
    }

    /**
     * 解法二：双指针（空间最优）
     */
    public int trapTwoPointers(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int ans = 0;

        while (left < right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax < rightMax) {
                // 左侧是瓶颈，当前积水由 leftMax 决定
                ans += leftMax - height[left];
                left++;
            } else {
                ans += rightMax - height[right];
                right--;
            }
        }
        return ans;
    }
}
