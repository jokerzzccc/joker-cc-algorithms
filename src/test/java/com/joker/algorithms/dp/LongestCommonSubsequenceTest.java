package com.joker.algorithms.dp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("最长公共子序列")
class LongestCommonSubsequenceTest {

    private LongestCommonSubsequence solution;

    @BeforeEach
    void setUp() {
        solution = new LongestCommonSubsequence();
    }

    @Test
    @DisplayName("标准用例：abcde 与 ace 的 LCS 为 ace，长度 3")
    void testStandardCase() {
        assertEquals(3, solution.longestCommonSubsequence("abcde", "ace"));
    }

    @Test
    @DisplayName("完全相同：LCS 长度等于字符串长度")
    void testIdentical() {
        assertEquals(3, solution.longestCommonSubsequence("abc", "abc"));
    }

    @Test
    @DisplayName("无公共字符：LCS 长度为 0")
    void testNoCommon() {
        assertEquals(0, solution.longestCommonSubsequence("abc", "def"));
    }

    @Test
    @DisplayName("一个为空：LCS 长度为 0")
    void testOneEmpty() {
        assertEquals(0, solution.longestCommonSubsequence("", "abc"));
        assertEquals(0, solution.longestCommonSubsequence("abc", ""));
    }

    @Test
    @DisplayName("单字符匹配：LCS 长度为 1")
    void testSingleCharMatch() {
        assertEquals(1, solution.longestCommonSubsequence("a", "a"));
    }

    @Test
    @DisplayName("单字符不匹配：LCS 长度为 0")
    void testSingleCharNoMatch() {
        assertEquals(0, solution.longestCommonSubsequence("a", "b"));
    }

    // ---- 解法二：滚动数组优化 ----

    @Test
    @DisplayName("滚动数组：标准用例与 2D DP 结果一致")
    void testOptimizedStandardCase() {
        assertEquals(3, solution.longestCommonSubsequenceOptimized("abcde", "ace"));
    }

    @Test
    @DisplayName("滚动数组：完全相同字符串")
    void testOptimizedIdentical() {
        assertEquals(3, solution.longestCommonSubsequenceOptimized("abc", "abc"));
    }

    @Test
    @DisplayName("滚动数组：无公共字符")
    void testOptimizedNoCommon() {
        assertEquals(0, solution.longestCommonSubsequenceOptimized("abc", "def"));
    }

    @Test
    @DisplayName("滚动数组：空字符串边界情况")
    void testOptimizedEmpty() {
        assertEquals(0, solution.longestCommonSubsequenceOptimized("", "abc"));
        assertEquals(0, solution.longestCommonSubsequenceOptimized("abc", ""));
    }
}
