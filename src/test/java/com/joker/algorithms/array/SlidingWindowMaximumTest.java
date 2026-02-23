package com.joker.algorithms.array;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

@DisplayName("滑动窗口最大值")
class SlidingWindowMaximumTest {

    private SlidingWindowMaximum solution;

    @BeforeEach
    void setUp() {
        solution = new SlidingWindowMaximum();
    }

    @Test
    @DisplayName("标准用例：k=3，窗口依次滑动")
    void testStandardCase() {
        assertArrayEquals(
            new int[]{3, 3, 5, 5, 6, 7},
            solution.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)
        );
    }

    @Test
    @DisplayName("k=1：每个窗口只有一个元素，结果等于原数组")
    void testWindowSizeOne() {
        assertArrayEquals(
            new int[]{1, 3, -1, -3, 5},
            solution.maxSlidingWindow(new int[]{1, 3, -1, -3, 5}, 1)
        );
    }

    @Test
    @DisplayName("k 等于数组长度：只有一个窗口，结果为数组最大值")
    void testWindowEqualsArrayLength() {
        assertArrayEquals(
            new int[]{3},
            solution.maxSlidingWindow(new int[]{1, 3, -1}, 3)
        );
    }

    @Test
    @DisplayName("全部相同元素：每个窗口最大值相同")
    void testAllSameElements() {
        assertArrayEquals(
            new int[]{2, 2, 2},
            solution.maxSlidingWindow(new int[]{2, 2, 2, 2, 2}, 3)
        );
    }

    @Test
    @DisplayName("严格递减数组：每个窗口最大值为窗口第一个元素")
    void testDecreasing() {
        assertArrayEquals(
            new int[]{5, 4, 3},
            solution.maxSlidingWindow(new int[]{5, 4, 3, 2, 1}, 3)
        );
    }
}
