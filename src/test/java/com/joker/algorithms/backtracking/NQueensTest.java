package com.joker.algorithms.backtracking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("N 皇后")
class NQueensTest {

    private NQueens solution;

    @BeforeEach
    void setUp() {
        solution = new NQueens();
    }

    @Test
    @DisplayName("N=4：共有 2 个合法解")
    void testN4HasTwoSolutions() {
        assertEquals(2, solution.solveNQueens(4).size());
    }

    @Test
    @DisplayName("N=1：只有 1 个合法解，棋盘为 [Q]")
    void testN1HasOneSolution() {
        List<List<String>> result = solution.solveNQueens(1);
        assertEquals(1, result.size());
        assertEquals(List.of("Q"), result.get(0));
    }

    @Test
    @DisplayName("N=8：经典八皇后问题共有 92 个解")
    void testN8Has92Solutions() {
        assertEquals(92, solution.solveNQueens(8).size());
    }

    @Test
    @DisplayName("解的格式校验：每行恰好有 1 个 Q，行数和列数均等于 N")
    void testBoardFormat() {
        List<List<String>> result = solution.solveNQueens(4);
        for (List<String> board : result) {
            assertEquals(4, board.size());
            for (String row : board) {
                assertEquals(4, row.length());
                assertEquals(1, row.chars().filter(c -> c == 'Q').count());
            }
        }
    }
}
