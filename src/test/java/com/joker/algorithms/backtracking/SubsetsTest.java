package com.joker.algorithms.backtracking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("子集")
class SubsetsTest {

    private Subsets solution;

    @BeforeEach
    void setUp() {
        solution = new Subsets();
    }

    @Test
    @DisplayName("三元素数组：共 2^3 = 8 个子集")
    void testThreeElementsSubsetCount() {
        assertEquals(8, solution.subsets(new int[]{1, 2, 3}).size());
    }

    @Test
    @DisplayName("结果必须包含空集和全集")
    void testContainsEmptyAndFull() {
        List<List<Integer>> result = solution.subsets(new int[]{1, 2});
        assertTrue(result.contains(List.of()));
        assertTrue(result.contains(List.of(1, 2)));
    }

    @Test
    @DisplayName("含重复元素 [1,2,2]：去重后共 6 个子集")
    void testDuplicateElementsSubsetCount() {
        assertEquals(6, solution.subsetsWithDup(new int[]{1, 2, 2}).size());
    }

    @Test
    @DisplayName("单元素数组：共 2 个子集（空集和本身）")
    void testSingleElement() {
        assertEquals(2, solution.subsets(new int[]{0}).size());
    }
}
