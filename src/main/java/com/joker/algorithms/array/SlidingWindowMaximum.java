package com.joker.algorithms.array;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 题目：滑动窗口最大值（LeetCode #239）
 * 难度：Hard
 * 模式：单调双端队列（Monotonic Deque）
 *
 * 思路：
 *   暴力法每次遍历窗口内所有元素求最大值，O(nk)。
 *   优化：维护一个单调递减的双端队列，队列中存储元素的下标。
 *
 *   队列维护规则：
 *     - 新元素入队前，从队尾弹出所有比它小的元素（它们永远不会是最大值）
 *     - 队首元素若已滑出窗口，从队首移除
 *     - 队首始终是当前窗口的最大值下标
 *
 * 时间复杂度：O(n)，每个元素最多入队、出队各一次
 * 空间复杂度：O(k)
 */
public class SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        // 单调递减双端队列，存下标
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // 1. 移除队首已滑出窗口的下标
            if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // 2. 从队尾移除所有比 nums[i] 小的元素（维护单调递减）
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            // 3. 窗口已满时记录最大值（队首）
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
}
