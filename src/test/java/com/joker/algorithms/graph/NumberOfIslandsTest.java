package com.joker.algorithms.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("岛屿数量")
class NumberOfIslandsTest {

    private NumberOfIslands solution;

    @BeforeEach
    void setUp() {
        solution = new NumberOfIslands();
    }

    @Test
    @DisplayName("DFS：连通的陆地构成 1 个岛屿")
    void testDfsOneIsland() {
        char[][] grid = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };
        assertEquals(1, solution.numIslands(grid));
    }

    @Test
    @DisplayName("DFS：三块不相连陆地构成 3 个岛屿")
    void testDfsThreeIslands() {
        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        assertEquals(3, solution.numIslands(grid));
    }

    @Test
    @DisplayName("BFS：环形陆地仍是 1 个岛屿")
    void testBfsOneIslandRing() {
        char[][] grid = {
            {'1', '1', '1'},
            {'0', '1', '0'},
            {'1', '1', '1'}
        };
        assertEquals(1, solution.numIslandsBFS(grid));
    }

    @Test
    @DisplayName("BFS：全是水，岛屿数为 0")
    void testBfsAllWater() {
        char[][] grid = {
            {'0', '0'},
            {'0', '0'}
        };
        assertEquals(0, solution.numIslandsBFS(grid));
    }
}
