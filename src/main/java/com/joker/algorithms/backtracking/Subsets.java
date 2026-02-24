package com.joker.algorithms.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 题目：子集 / 子集 II（LeetCode #78 / #90）
 * 难度：Medium
 * 模式：回溯 + start 参数 + 同层剪枝
 *
 * 思路：
 *   子集问题用 start 参数避免重复（每次只从 start 往后选），
 *   每个状态（包括中间状态）都是一个合法子集，直接加入结果。
 *
 *   解法对比：
 *   - 解法一（#78 无重复）：标准回溯，从 start 枚举，时间 O(n × 2ⁿ)，空间 O(n)
 *   - 解法二（#90 含重复）：先排序，在同层剪枝 i > start && nums[i] == nums[i-1]，
 *     时间 O(n × 2ⁿ)，空间 O(n)
 *     （注意与全排列去重条件的区别：全排列用 !used[i-1]，子集用 i > start）
 *
 * 时间复杂度：O(n × 2ⁿ)
 * 空间复杂度：O(n)
 */
public class Subsets {

    /**
     * 不含重复元素的子集（#78）
     */
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path)); // 每个路径都是一个子集
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path, result); // 从 i+1 开始，避免重复选
            path.remove(path.size() - 1);
        }
    }

    /**
     * 含重复元素的子集（#90）
     */
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); // 排序使相同元素相邻
        List<List<Integer>> result = new ArrayList<>();
        backtrackUnique(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrackUnique(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            // 同层跳过重复元素（i > start 说明是同层，不是上层选了 nums[i-1]）
            if (i > start && nums[i] == nums[i - 1]) continue;
            path.add(nums[i]);
            backtrackUnique(nums, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}
