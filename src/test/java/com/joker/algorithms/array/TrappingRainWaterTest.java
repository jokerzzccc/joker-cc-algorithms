package com.joker.algorithms.array;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("接雨水")
class TrappingRainWaterTest {

    private TrappingRainWater solution;

    @BeforeEach
    void setUp() {
        solution = new TrappingRainWater();
    }

    @Test
    @DisplayName("前缀数组：标准用例，接水量为 6")
    void testPrefixStandard() {
        assertEquals(6, solution.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
    }

    @Test
    @DisplayName("前缀数组：另一标准用例，接水量为 9")
    void testPrefixAnother() {
        assertEquals(9, solution.trap(new int[]{4, 2, 0, 3, 2, 5}));
    }

    @Test
    @DisplayName("前缀数组：无法接水（单调递减）")
    void testPrefixNoWater() {
        assertEquals(0, solution.trap(new int[]{3, 2, 1}));
    }

    @Test
    @DisplayName("双指针：与前缀数组结果一致")
    void testTwoPointersMatchesPrefix() {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        assertEquals(solution.trap(height.clone()), solution.trapTwoPointers(height.clone()));
    }

    @Test
    @DisplayName("双指针：接水量为 9")
    void testTwoPointersAnother() {
        assertEquals(9, solution.trapTwoPointers(new int[]{4, 2, 0, 3, 2, 5}));
    }
}
