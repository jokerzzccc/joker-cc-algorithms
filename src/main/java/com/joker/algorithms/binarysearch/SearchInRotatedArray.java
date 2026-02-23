package com.joker.algorithms.binarysearch;

/**
 * 题目：搜索旋转排序数组（LeetCode #33）
 * 难度：Medium
 * 模式：二分查找（判断哪半边有序）
 *
 * 思路：
 *   旋转后数组被分为两段有序部分。每次取中点 mid，必有一半是严格有序的。
 *   判断 nums[left] <= nums[mid]：
 *     - 若成立，左半段 [left, mid] 有序
 *     - 否则，右半段 [mid, right] 有序
 *   在有序的半段判断 target 是否在其中，决定下一步搜索方向。
 *
 * 注意：使用 <= 而非 <，处理 nums[left] == nums[mid] 的情况（即 left == mid）。
 *
 * 时间复杂度：O(log n)
 * 空间复杂度：O(1)
 */
public class SearchInRotatedArray {

    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;

            if (nums[left] <= nums[mid]) {
                // 左半段 [left, mid] 有序
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1; // target 在左半段
                } else {
                    left = mid + 1;  // target 在右半段
                }
            } else {
                // 右半段 [mid, right] 有序
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;  // target 在右半段
                } else {
                    right = mid - 1; // target 在左半段
                }
            }
        }
        return -1;
    }
}
