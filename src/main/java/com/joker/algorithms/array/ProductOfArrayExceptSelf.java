package com.joker.algorithms.array;

/**
 * 题目：除自身以外数组的乘积（LeetCode #238）
 * 难度：Medium
 * 模式：前缀积 × 后缀积
 *
 * 思路：
 *   answer[i] = 左边所有元素的乘积 × 右边所有元素的乘积。
 *   第一次遍历：从左到右计算前缀积（不含自身）。
 *   第二次遍历：从右到左用一个变量维护后缀积，与前缀积相乘。
 *   不使用除法，O(1) 额外空间（输出数组不计）。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(1)（输出数组不计入）
 */
public class ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // 第一步：计算前缀积（answer[i] = nums[0..i-1] 的乘积）
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        // 第二步：从右向左累乘后缀积
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffix;   // 前缀积 × 后缀积
            suffix *= nums[i];     // 更新后缀积
        }
        return answer;
    }
}
