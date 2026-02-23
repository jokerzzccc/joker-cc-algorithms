package com.joker.algorithms.stack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("柱状图中最大的矩形")
class LargestRectangleInHistogramTest {

    private LargestRectangleInHistogram solution;

    @BeforeEach
    void setUp() {
        solution = new LargestRectangleInHistogram();
    }

    @Test
    @DisplayName("标准用例：[2,1,5,6,2,3]，最大矩形面积为 10")
    void testStandardCase() {
        assertEquals(10, solution.largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3}));
    }

    @Test
    @DisplayName("全部等高：面积 = 高度 × 宽度")
    void testAllSameHeight() {
        assertEquals(4, solution.largestRectangleArea(new int[]{2, 2}));
    }

    @Test
    @DisplayName("单柱：面积等于柱高")
    void testSingleBar() {
        assertEquals(5, solution.largestRectangleArea(new int[]{5}));
    }

    @Test
    @DisplayName("递增序列：最大矩形为最矮柱乘以宽度或最高柱单独")
    void testIncreasing() {
        // [1,2,3,4,5]：最优是 [3,4,5] 高 3，面积 9
        assertEquals(9, solution.largestRectangleArea(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("含零高度柱：零将柱状图分割为两段，最大面积为 2")
    void testWithZeroHeight() {
        // [2, 0, 2]：零隔断，左右各一根高度 2 的柱子，最大矩形面积 = 2×1 = 2
        assertEquals(2, solution.largestRectangleArea(new int[]{2, 0, 2}));
    }
}
