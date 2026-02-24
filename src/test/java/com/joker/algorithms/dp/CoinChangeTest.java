package com.joker.algorithms.dp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("零钱兑换")
class CoinChangeTest {

    private CoinChange solution;

    @BeforeEach
    void setUp() {
        solution = new CoinChange();
    }

    @Test
    @DisplayName("标准用例：coins=[1,5,10,25], amount=30，最少 2 枚（25+5）")
    void testStandardCase() {
        assertEquals(2, solution.coinChange(new int[]{1, 5, 10, 25}, 30));
    }

    @Test
    @DisplayName("无法凑出目标金额时返回 -1")
    void testImpossible() {
        assertEquals(-1, solution.coinChange(new int[]{2}, 3));
    }

    @Test
    @DisplayName("金额为零时需要 0 枚硬币")
    void testZeroAmount() {
        assertEquals(0, solution.coinChange(new int[]{1, 2, 5}, 0));
    }

    @Test
    @DisplayName("单一面值：coins=[2], amount=8，需要 4 枚")
    void testSingleCoin() {
        assertEquals(4, solution.coinChange(new int[]{2}, 8));
    }

    @Test
    @DisplayName("贪心策略失效场景：coins=[1,3,4], amount=6，正确答案是 2 枚（3+3）而非 3 枚（4+1+1）")
    void testGreedyFails() {
        assertEquals(2, solution.coinChange(new int[]{1, 3, 4}, 6));
    }

    // ---- 解法二：记忆化 DFS ----

    @Test
    @DisplayName("记忆化 DFS：标准用例与 DP 结果一致")
    void testMemoStandardCase() {
        assertEquals(2, solution.coinChangeMemo(new int[]{1, 5, 10, 25}, 30));
    }

    @Test
    @DisplayName("记忆化 DFS：无法凑出时返回 -1")
    void testMemoImpossible() {
        assertEquals(-1, solution.coinChangeMemo(new int[]{2}, 3));
    }

    @Test
    @DisplayName("记忆化 DFS：金额为零时需要 0 枚")
    void testMemoZeroAmount() {
        assertEquals(0, solution.coinChangeMemo(new int[]{1, 2, 5}, 0));
    }

    @Test
    @DisplayName("记忆化 DFS：贪心失效场景与 DP 一致")
    void testMemoGreedyFails() {
        assertEquals(2, solution.coinChangeMemo(new int[]{1, 3, 4}, 6));
    }
}
