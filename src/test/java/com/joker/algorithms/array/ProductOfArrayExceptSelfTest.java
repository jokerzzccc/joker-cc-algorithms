package com.joker.algorithms.array;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

@DisplayName("除自身以外数组的乘积")
class ProductOfArrayExceptSelfTest {

    private ProductOfArrayExceptSelf solution;

    @BeforeEach
    void setUp() {
        solution = new ProductOfArrayExceptSelf();
    }

    @Test
    @DisplayName("标准用例：[1,2,3,4] → [24,12,8,6]")
    void testStandardCase() {
        assertArrayEquals(
            new int[]{24, 12, 8, 6},
            solution.productExceptSelf(new int[]{1, 2, 3, 4})
        );
    }

    @Test
    @DisplayName("含零元素：有一个零，其他位置乘积为 0，零所在位置乘积为其余元素之积")
    void testContainsZero() {
        // [-1,1,0,-3,3]：零在下标 2，其乘积 = (-1)*1*(-3)*3 = 9；其余位置含零故乘积为 0
        assertArrayEquals(
            new int[]{0, 0, 9, 0, 0},
            solution.productExceptSelf(new int[]{-1, 1, 0, -3, 3})
        );
    }

    @Test
    @DisplayName("两个元素：互换位置")
    void testTwoElements() {
        assertArrayEquals(
            new int[]{2, 1},
            solution.productExceptSelf(new int[]{1, 2})
        );
    }

    @Test
    @DisplayName("全为正数：[1,2,3,4] → [24,12,8,6]（无零无负，逻辑最简单）")
    void testAllPositive() {
        assertArrayEquals(
            new int[]{24, 12, 8, 6},
            solution.productExceptSelf(new int[]{1, 2, 3, 4})
        );
    }
}
