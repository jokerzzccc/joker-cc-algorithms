package com.joker.algorithms.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("二进制矩阵最短路径")
class ShortestPathBinaryMatrixTest {

    private ShortestPathBinaryMatrix solution;

    @BeforeEach
    void setUp() {
        solution = new ShortestPathBinaryMatrix();
    }

    @Test
    @DisplayName("2×2 全通矩阵：对角线走 2 步")
    void testTwoByTwoAllOpen() {
        int[][] grid = {
            {0, 0},
            {0, 0}
        };
        assertEquals(2, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("3×3 矩阵：对角线直达 3 步")
    void testThreeByThreeDiagonal() {
        int[][] grid = {
            {0, 1, 0},
            {1, 0, 1},
            {0, 1, 0}
        };
        assertEquals(3, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("3×3 需要绕路的情况")
    void testThreeByThreeDetour() {
        int[][] grid = {
            {0, 0, 0},
            {1, 1, 0},
            {1, 1, 0}
        };
        assertEquals(4, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("起点被堵：返回 -1")
    void testStartBlocked() {
        int[][] grid = {
            {1, 0},
            {0, 0}
        };
        assertEquals(-1, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("终点被堵：返回 -1")
    void testEndBlocked() {
        int[][] grid = {
            {0, 0},
            {0, 1}
        };
        assertEquals(-1, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("无路可达：返回 -1")
    void testNoPath() {
        int[][] grid = {
            {0, 1, 0},
            {1, 1, 0},
            {0, 0, 0}
        };
        assertEquals(-1, solution.shortestPathBinaryMatrixSafe(grid));
    }

    @Test
    @DisplayName("1×1 矩阵：起点即终点，路径长度为 1")
    void testSingleCell() {
        int[][] grid = {{0}};
        assertEquals(1, solution.shortestPathBinaryMatrixSafe(grid));
    }

    // ---- 解法一：标准 BFS（修改原数组标记访问） ----

    @Test
    @DisplayName("标准 BFS：2×2 全通矩阵对角线走 2 步")
    void testStandardBfsTwoByTwo() {
        int[][] grid = {{0, 0}, {0, 0}};
        assertEquals(2, solution.shortestPathBinaryMatrix(grid));
    }

    @Test
    @DisplayName("标准 BFS：起点被堵返回 -1")
    void testStandardBfsStartBlocked() {
        int[][] grid = {{1, 0}, {0, 0}};
        assertEquals(-1, solution.shortestPathBinaryMatrix(grid));
    }

    @Test
    @DisplayName("标准 BFS：1×1 矩阵路径长度为 1")
    void testStandardBfsSingleCell() {
        int[][] grid = {{0}};
        assertEquals(1, solution.shortestPathBinaryMatrix(grid));
    }

    @Test
    @DisplayName("标准 BFS：3×3 需要绕路的情况")
    void testStandardBfsDetour() {
        int[][] grid = {
            {0, 0, 0},
            {1, 1, 0},
            {1, 1, 0}
        };
        assertEquals(4, solution.shortestPathBinaryMatrix(grid));
    }
}
