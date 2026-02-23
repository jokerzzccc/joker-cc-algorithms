package com.joker.algorithms.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 题目：组合总和 II（LeetCode #40）
 * 难度：Medium
 * 模式：回溯 + 排序 + 同层剪枝
 *
 * 思路：
 *   从候选数组中找出所有和为 target 的组合，每个数字只能使用一次。
 *   先排序使相同元素相邻，用 start 参数避免向前选择。
 *   同层去重：在同一递归层，若 candidates[i] == candidates[i-1]（且 i > start），
 *   则跳过，避免产生重复组合。
 *   剪枝优化：由于排序后递增，当 candidates[i] > remaining 时直接 break。
 *
 *   解法对比：
 *   - 排序 + 同层剪枝（本解法）：直观高效，时间 O(2ⁿ)
 *   - 计数回溯：统计每个数字出现次数，枚举使用 0~count 个，适合重复元素极多时
 *
 * 时间复杂度：O(2ⁿ)
 * 空间复杂度：O(n)（递归深度 + 路径）
 */
public class CombinationSumII {

    /**
     * 解法一：排序 + 同层剪枝
     */
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); // 排序使相同元素相邻，便于去重和剪枝
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start,
                           List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            // 剪枝：后续元素更大，不可能凑出 remaining
            if (candidates[i] > remaining) break;
            // 同层去重：跳过与前一个相同的元素
            if (i > start && candidates[i] == candidates[i - 1]) continue;

            path.add(candidates[i]);
            backtrack(candidates, remaining - candidates[i], i + 1, path, result);
            path.remove(path.size() - 1); // 撤销选择
        }
    }

    /**
     * 解法二：计数回溯
     * 统计每个数字的出现次数，枚举每个数字使用 0 ~ count 个
     */
    public List<List<Integer>> combinationSum2Counting(int[] candidates, int target) {
        // 统计每个数字的出现次数（利用排序后线性扫描）
        Arrays.sort(candidates);
        List<int[]> counts = new ArrayList<>(); // [数字, 出现次数]
        for (int num : candidates) {
            if (counts.isEmpty() || counts.get(counts.size() - 1)[0] != num) {
                counts.add(new int[]{num, 1});
            } else {
                counts.get(counts.size() - 1)[1]++;
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        backtrackCounting(counts, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrackCounting(List<int[]> counts, int remaining, int index,
                                   List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        if (index == counts.size()) return;

        int num = counts.get(index)[0];
        int maxCount = counts.get(index)[1];

        // 枚举当前数字使用 0 ~ min(maxCount, remaining/num) 个
        for (int count = 0; count <= Math.min(maxCount, remaining / num); count++) {
            // 添加 count 个 num（前面循环已添加 count-1 个）
            if (count > 0) path.add(num);
            backtrackCounting(counts, remaining - num * count, index + 1, path, result);
        }
        // 撤销所有添加的 num
        for (int count = Math.min(maxCount, remaining / num); count > 0; count--) {
            path.remove(path.size() - 1);
        }
    }
}
