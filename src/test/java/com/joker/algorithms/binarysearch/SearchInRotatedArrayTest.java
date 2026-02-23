package com.joker.algorithms.binarysearch;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("搜索旋转排序数组")
class SearchInRotatedArrayTest {

    private SearchInRotatedArray solution;

    @BeforeEach
    void setUp() {
        solution = new SearchInRotatedArray();
    }

    @Test
    @DisplayName("目标在旋转后的左半段")
    void testTargetInLeftPart() {
        assertEquals(4, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
    }

    @Test
    @DisplayName("目标不存在：返回 -1")
    void testTargetNotFound() {
        assertEquals(-1, solution.search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
    }

    @Test
    @DisplayName("单元素且等于目标：返回 0")
    void testSingleElementFound() {
        assertEquals(0, solution.search(new int[]{1}, 1));
    }

    @Test
    @DisplayName("单元素不等于目标：返回 -1")
    void testSingleElementNotFound() {
        assertEquals(-1, solution.search(new int[]{1}, 0));
    }

    @Test
    @DisplayName("未旋转（有序）：正常二分查找")
    void testNotRotated() {
        assertEquals(2, solution.search(new int[]{1, 2, 3, 4, 5}, 3));
    }

    @Test
    @DisplayName("目标在旋转后的右半段")
    void testTargetInRightPart() {
        assertEquals(1, solution.search(new int[]{3, 1, 2}, 1));
    }
}
