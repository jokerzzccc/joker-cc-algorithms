package com.joker.algorithms.backtracking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("组合总和 II")
class CombinationSumIITest {

    private CombinationSumII solution;

    @BeforeEach
    void setUp() {
        solution = new CombinationSumII();
    }

    @Test
    @DisplayName("[10,1,2,7,6,1,5] target=8：返回 4 个组合")
    void testBasicCase() {
        List<List<Integer>> result = solution.combinationSum2(
                new int[]{10, 1, 2, 7, 6, 1, 5}, 8);
        assertEquals(4, result.size());
        assertTrue(result.contains(List.of(1, 1, 6)));
        assertTrue(result.contains(List.of(1, 2, 5)));
        assertTrue(result.contains(List.of(1, 7)));
        assertTrue(result.contains(List.of(2, 6)));
    }

    @Test
    @DisplayName("[2,5,2,1,2] target=5：返回 2 个组合")
    void testWithDuplicates() {
        List<List<Integer>> result = solution.combinationSum2(
                new int[]{2, 5, 2, 1, 2}, 5);
        assertEquals(2, result.size());
        assertTrue(result.contains(List.of(1, 2, 2)));
        assertTrue(result.contains(List.of(5)));
    }

    @Test
    @DisplayName("无解情况：target 大于所有元素之和")
    void testNoSolution() {
        List<List<Integer>> result = solution.combinationSum2(
                new int[]{1, 2, 3}, 100);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("单个元素恰好等于 target")
    void testSingleMatch() {
        List<List<Integer>> result = solution.combinationSum2(
                new int[]{3, 1, 2}, 3);
        assertEquals(2, result.size());
        assertTrue(result.contains(List.of(3)));
        assertTrue(result.contains(List.of(1, 2)));
    }

    @Test
    @DisplayName("计数回溯：与标准解法结果一致")
    void testCountingApproach() {
        int[] candidates = {10, 1, 2, 7, 6, 1, 5};
        int target = 8;
        List<List<Integer>> result1 = solution.combinationSum2(candidates.clone(), target);
        List<List<Integer>> result2 = solution.combinationSum2Counting(candidates.clone(), target);
        assertEquals(result1.size(), result2.size());
    }

    @Test
    @DisplayName("全部相同元素 [1,1,1,1] target=2")
    void testAllSameElements() {
        List<List<Integer>> result = solution.combinationSum2(
                new int[]{1, 1, 1, 1}, 2);
        assertEquals(1, result.size());
        assertEquals(List.of(1, 1), result.get(0));
    }
}
