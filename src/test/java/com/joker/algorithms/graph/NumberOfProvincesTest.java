package com.joker.algorithms.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("省份数量（并查集）")
class NumberOfProvincesTest {

    private NumberOfProvinces solution;

    @BeforeEach
    void setUp() {
        solution = new NumberOfProvinces();
    }

    @Test
    @DisplayName("并查集：城市 1、2 相连，城市 3 独立，共 2 个省份")
    void testUnionFindTwoProvinces() {
        int[][] isConnected = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        assertEquals(2, solution.findCircleNum(isConnected));
    }

    @Test
    @DisplayName("并查集：三个城市互不相连，共 3 个省份")
    void testUnionFindThreeProvinces() {
        int[][] isConnected = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        assertEquals(3, solution.findCircleNum(isConnected));
    }

    @Test
    @DisplayName("DFS：城市 1、2 相连，城市 3 独立，共 2 个省份")
    void testDfsTwoProvinces() {
        int[][] isConnected = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};
        assertEquals(2, solution.findCircleNumDFS(isConnected));
    }

    @Test
    @DisplayName("单个城市：只有 1 个省份")
    void testSingleCity() {
        int[][] isConnected = {{1}};
        assertEquals(1, solution.findCircleNum(isConnected));
    }
}
