package com.joker.algorithms.heap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("数组中第 K 大元素")
class FindKthLargestTest {

    private FindKthLargest solution;

    @BeforeEach
    void setUp() {
        solution = new FindKthLargest();
    }

    @Test
    @DisplayName("小顶堆：[3,2,1,5,6,4] 第 2 大为 5")
    void testHeapStandard() {
        assertEquals(5, solution.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    @Test
    @DisplayName("小顶堆：[3,2,3,1,2,4,5,5,6] 第 4 大为 4")
    void testHeapWithDuplicates() {
        assertEquals(4, solution.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }

    @Test
    @DisplayName("小顶堆：k=1，返回最大值")
    void testHeapKEqualsOne() {
        assertEquals(6, solution.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 1));
    }

    @Test
    @DisplayName("快速选择：[3,2,1,5,6,4] 第 2 大为 5")
    void testQuickSelectStandard() {
        assertEquals(5, solution.findKthLargestQuickSelect(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    @Test
    @DisplayName("快速选择：k 等于数组长度，返回最小值")
    void testQuickSelectKEqualsLength() {
        assertEquals(1, solution.findKthLargestQuickSelect(new int[]{3, 2, 1, 5, 6, 4}, 6));
    }
}
