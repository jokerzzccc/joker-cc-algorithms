package com.joker.algorithms.dp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("最长递增子序列")
class LongestIncreasingSubsequenceTest {

    private LongestIncreasingSubsequence solution;

    @BeforeEach
    void setUp() {
        solution = new LongestIncreasingSubsequence();
    }

    @Test
    @DisplayName("标准用例：[10,9,2,5,3,7,101,18] 的 LIS 长度为 4")
    void testStandardCase() {
        assertEquals(4, solution.lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }

    @Test
    @DisplayName("全部相同元素：LIS 长度为 1")
    void testAllSameElements() {
        assertEquals(1, solution.lengthOfLIS(new int[]{0, 0, 0, 0}));
    }

    @Test
    @DisplayName("单个元素：LIS 长度为 1")
    void testSingleElement() {
        assertEquals(1, solution.lengthOfLIS(new int[]{5}));
    }

    @Test
    @DisplayName("严格递增：LIS 长度等于数组长度")
    void testStrictlyIncreasing() {
        assertEquals(5, solution.lengthOfLIS(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    @DisplayName("严格递减：LIS 长度为 1")
    void testStrictlyDecreasing() {
        assertEquals(1, solution.lengthOfLIS(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    @DisplayName("二分优化：标准用例")
    void testOptimizedStandardCase() {
        assertEquals(4, solution.lengthOfLISOptimized(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
    }

    @Test
    @DisplayName("二分优化：全部相同元素")
    void testOptimizedAllSame() {
        assertEquals(1, solution.lengthOfLISOptimized(new int[]{2, 2, 2, 2}));
    }

    @Test
    @DisplayName("二分优化：严格递增")
    void testOptimizedStrictlyIncreasing() {
        assertEquals(5, solution.lengthOfLISOptimized(new int[]{1, 2, 3, 4, 5}));
    }
}
