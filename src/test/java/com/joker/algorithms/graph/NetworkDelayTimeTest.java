package com.joker.algorithms.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("网络延迟时间（Dijkstra）")
class NetworkDelayTimeTest {

    private NetworkDelayTime solution;

    @BeforeEach
    void setUp() {
        solution = new NetworkDelayTime();
    }

    @Test
    @DisplayName("标准用例：从节点 2 出发，最长延迟为 2")
    void testStandardCase() {
        int[][] times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}};
        assertEquals(2, solution.networkDelayTime(times, 4, 2));
    }

    @Test
    @DisplayName("单节点图：延迟为 0")
    void testSingleNode() {
        assertEquals(0, solution.networkDelayTime(new int[0][], 1, 1));
    }

    @Test
    @DisplayName("存在不可达节点：返回 -1")
    void testUnreachableNode() {
        int[][] times = {{1, 2, 1}};
        assertEquals(-1, solution.networkDelayTime(times, 2, 2));
    }

    @Test
    @DisplayName("两节点直连：延迟等于边权重")
    void testDirectConnection() {
        int[][] times = {{1, 2, 5}};
        assertEquals(5, solution.networkDelayTime(times, 2, 1));
    }
}
