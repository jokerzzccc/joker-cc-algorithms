package com.joker.algorithms.backtracking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("全排列")
class PermutationsTest {

    private Permutations solution;

    @BeforeEach
    void setUp() {
        solution = new Permutations();
    }

    @Test
    @DisplayName("三个不重复元素：共 3! = 6 种排列")
    void testThreeDistinctElements() {
        assertEquals(6, solution.permute(new int[]{1, 2, 3}).size());
    }

    @Test
    @DisplayName("单个元素：只有 1 种排列")
    void testSingleElement() {
        List<List<Integer>> result = solution.permute(new int[]{1});
        assertEquals(1, result.size());
        assertEquals(List.of(1), result.get(0));
    }

    @Test
    @DisplayName("含重复元素 [1,1,2]：去重后共 3 种排列")
    void testDuplicateElements() {
        assertEquals(3, solution.permuteUnique(new int[]{1, 1, 2}).size());
    }

    @Test
    @DisplayName("无重复元素时去重版与普通版结果数量相同")
    void testUniqueWithNoduplicates() {
        assertEquals(6, solution.permuteUnique(new int[]{1, 2, 3}).size());
    }

    @Test
    @DisplayName("结果包含所有预期的排列")
    void testContainsExpectedPermutations() {
        List<List<Integer>> result = solution.permute(new int[]{1, 2, 3});
        assertTrue(result.contains(List.of(1, 2, 3)));
        assertTrue(result.contains(List.of(3, 2, 1)));
        assertTrue(result.contains(List.of(2, 1, 3)));
    }
}
