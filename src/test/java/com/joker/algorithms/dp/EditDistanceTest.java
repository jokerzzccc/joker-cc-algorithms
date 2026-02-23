package com.joker.algorithms.dp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("编辑距离")
class EditDistanceTest {

    private EditDistance solution;

    @BeforeEach
    void setUp() {
        solution = new EditDistance();
    }

    @Test
    @DisplayName("horse → ros：需要 3 步操作")
    void testHorseToRos() {
        assertEquals(3, solution.minDistance("horse", "ros"));
    }

    @Test
    @DisplayName("intention → execution：需要 5 步操作")
    void testIntentionToExecution() {
        assertEquals(5, solution.minDistance("intention", "execution"));
    }

    @Test
    @DisplayName("两个空字符串：编辑距离为 0")
    void testBothEmpty() {
        assertEquals(0, solution.minDistance("", ""));
    }

    @Test
    @DisplayName("一个为空：编辑距离等于另一个的长度（全部插入或删除）")
    void testOneEmpty() {
        assertEquals(3, solution.minDistance("abc", ""));
        assertEquals(3, solution.minDistance("", "abc"));
    }

    @Test
    @DisplayName("完全相同：编辑距离为 0")
    void testIdentical() {
        assertEquals(0, solution.minDistance("abc", "abc"));
    }

    @Test
    @DisplayName("单字符替换：编辑距离为 1")
    void testSingleCharReplace() {
        assertEquals(1, solution.minDistance("a", "b"));
    }
}
