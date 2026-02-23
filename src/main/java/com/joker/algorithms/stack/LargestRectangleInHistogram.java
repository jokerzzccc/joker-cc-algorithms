package com.joker.algorithms.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 题目：柱状图中最大的矩形（LeetCode #84）
 * 难度：Hard
 * 模式：单调递增栈
 *
 * 思路：
 *   枚举每根柱子作为矩形的高，向左右延伸找到第一个比它矮的柱子，
 *   宽度 = 右边界 - 左边界 - 1。
 *
 *   单调递增栈实现：
 *     维护一个栈，存储柱子的下标，保证栈内对应高度单调递增。
 *     当遇到比栈顶更矮的柱子时，弹出栈顶，以栈顶高度为矩形高计算面积：
 *       - 高度 = heights[popped]
 *       - 右边界 = 当前下标 i
 *       - 左边界 = 弹出后的新栈顶（若栈空则左边界为 -1）
 *       - 宽度 = right - left - 1
 *
 *   哨兵技巧：在 heights 两端各加一个 0，避免边界判断。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(n)
 */
public class LargestRectangleInHistogram {

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // 加哨兵：左端和右端各加一个高度为 0 的柱子
        int[] h = new int[n + 2];
        System.arraycopy(heights, 0, h, 1, n);
        // h[0] = 0, h[n+1] = 0（Java 数组默认 0）

        Deque<Integer> stack = new ArrayDeque<>(); // 单调递增栈，存下标
        int maxArea = 0;

        for (int i = 0; i < h.length; i++) {
            // 遇到比栈顶更矮的柱子，弹出并计算面积
            while (!stack.isEmpty() && h[stack.peek()] > h[i]) {
                int height = h[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }
}
