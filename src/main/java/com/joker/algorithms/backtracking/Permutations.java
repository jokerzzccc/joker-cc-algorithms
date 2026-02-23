package com.joker.algorithms.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 题目：全排列 / 全排列 II（LeetCode #46 / #47）
 * 难度：Medium
 * 模式：回溯 + used 数组去重
 *
 * 思路：
 *   用 used[] 数组记录哪些元素已被选入当前路径。
 *   每次从未使用的元素中选一个加入路径，递归处理剩余元素。
 *   回溯时撤销选择。
 *
 *   含重复元素时去重（#47）：
 *     先排序，若当前元素与前一个相同，且前一个未被使用（即在同层被跳过），
 *     则跳过当前元素，避免生成重复排列。
 *     条件：nums[i] == nums[i-1] && !used[i-1]
 *
 * 时间复杂度：O(n × n!)
 * 空间复杂度：O(n)（递归栈 + used 数组）
 */
public class Permutations {

    /**
     * 不含重复元素的全排列（#46）
     */
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        // 路径长度等于数组长度时，得到一个完整排列
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // 当前元素已在路径中
            used[i] = true;
            path.add(nums[i]);
            backtrack(nums, used, path, result);
            path.remove(path.size() - 1); // 撤销
            used[i] = false;
        }
    }

    /**
     * 含重复元素的全排列（#47）
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums); // 排序是去重的前提
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrackUnique(nums, used, new ArrayList<>(), result);
        return result;
    }

    private void backtrackUnique(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> result) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            // 去重：同层相同元素只使用第一个
            // used[i-1] == false 表示 nums[i-1] 在本层已被回溯（不是上层选中）
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(nums[i]);
            backtrackUnique(nums, used, path, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
