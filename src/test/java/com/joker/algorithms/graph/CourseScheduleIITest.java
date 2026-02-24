package com.joker.algorithms.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("课程表 II（拓扑排序）")
class CourseScheduleIITest {

    private CourseScheduleII solution;

    @BeforeEach
    void setUp() {
        solution = new CourseScheduleII();
    }

    @Test
    @DisplayName("两门课无环：唯一合法顺序为 [0, 1]")
    void testTwoCoursesNoCycle() {
        int[] order = solution.findOrder(2, new int[][]{{1, 0}});
        assertArrayEquals(new int[]{0, 1}, order);
    }

    @Test
    @DisplayName("四门课无环：验证拓扑顺序合法性")
    void testFourCoursesNoCycle() {
        int[] order = solution.findOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        assertEquals(4, order.length);
        // 验证每门课出现在其所有前置课之后
        int[] pos = new int[4];
        for (int i = 0; i < order.length; i++) pos[order[i]] = i;
        assert pos[0] < pos[1];
        assert pos[0] < pos[2];
        assert pos[1] < pos[3];
        assert pos[2] < pos[3];
    }

    @Test
    @DisplayName("存在环：无法完成所有课程，返回空数组")
    void testCycleReturnsEmpty() {
        int[] order = solution.findOrder(2, new int[][]{{1, 0}, {0, 1}});
        assertArrayEquals(new int[0], order);
    }

    @Test
    @DisplayName("无依赖关系：任意顺序均合法，返回长度正确")
    void testNoDependencies() {
        int[] order = solution.findOrder(3, new int[0][]);
        assertEquals(3, order.length);
    }

    // ---- 解法二：DFS 三色标记 ----

    @Test
    @DisplayName("DFS：两门课无环，验证拓扑顺序合法性")
    void testDfsTwoCoursesNoCycle() {
        int[] order = solution.findOrderDFS(2, new int[][]{{1, 0}});
        assertEquals(2, order.length);
        // 验证 0 出现在 1 之前
        int[] pos = new int[2];
        for (int i = 0; i < order.length; i++) pos[order[i]] = i;
        assert pos[0] < pos[1];
    }

    @Test
    @DisplayName("DFS：四门课无环，验证所有先修关系")
    void testDfsFourCoursesNoCycle() {
        int[] order = solution.findOrderDFS(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}});
        assertEquals(4, order.length);
        int[] pos = new int[4];
        for (int i = 0; i < order.length; i++) pos[order[i]] = i;
        assert pos[0] < pos[1];
        assert pos[0] < pos[2];
        assert pos[1] < pos[3];
        assert pos[2] < pos[3];
    }

    @Test
    @DisplayName("DFS：存在环，返回空数组")
    void testDfsCycleReturnsEmpty() {
        int[] order = solution.findOrderDFS(2, new int[][]{{1, 0}, {0, 1}});
        assertArrayEquals(new int[0], order);
    }

    @Test
    @DisplayName("DFS：无依赖关系，返回长度正确")
    void testDfsNoDependencies() {
        int[] order = solution.findOrderDFS(3, new int[0][]);
        assertEquals(3, order.length);
    }
}
