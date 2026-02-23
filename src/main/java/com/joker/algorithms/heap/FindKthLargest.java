package com.joker.algorithms.heap;

import java.util.PriorityQueue;
import java.util.Random;

/**
 * 题目：数组中的第 K 个最大元素（LeetCode #215）
 * 难度：Medium
 * 模式：小顶堆 / 快速选择
 *
 * 思路：
 *   解法一（小顶堆）：
 *     维护大小为 K 的小顶堆，堆顶就是第 K 大的元素。
 *     堆满后，若新元素比堆顶大则替换堆顶。
 *     最终堆顶即为答案。
 *     适合数据流场景（不需要全部数据到齐）。
 *
 *   解法二（快速选择）：
 *     类似快速排序的 partition，每次将数组分为"大于 pivot"和"小于 pivot"两部分。
 *     第 K 大对应降序第 K 个，即升序第 n-K 个位置。
 *     平均 O(n)，随机化 pivot 避免最坏情况。
 *
 * 时间复杂度：O(n log k) 堆，O(n) 快速选择（平均）
 * 空间复杂度：O(k) 堆，O(1) 快速选择
 */
public class FindKthLargest {

    /**
     * 解法一：小顶堆
     */
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // 小顶堆
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll(); // 弹出最小值，保留 K 个最大
        }
        return minHeap.peek(); // 堆顶就是第 K 大
    }

    /**
     * 解法二：快速选择（随机化 pivot）
     */
    public int findKthLargestQuickSelect(int[] nums, int k) {
        // 第 K 大 = 升序排列中下标 n-k 的元素
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private final Random random = new Random();

    private int quickSelect(int[] nums, int left, int right, int targetIdx) {
        if (left == right) return nums[left];

        // 随机选 pivot，避免最坏情况
        int pivotIdx = left + random.nextInt(right - left + 1);
        swap(nums, pivotIdx, right);

        int pivot = partition(nums, left, right);
        if (pivot == targetIdx) return nums[pivot];
        else if (pivot < targetIdx) return quickSelect(nums, pivot + 1, right, targetIdx);
        else return quickSelect(nums, left, pivot - 1, targetIdx);
    }

    private int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) swap(nums, i++, j);
        }
        swap(nums, i, right);
        return i;
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
