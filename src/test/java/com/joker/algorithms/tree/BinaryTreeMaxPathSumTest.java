package com.joker.algorithms.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("二叉树中的最大路径和")
class BinaryTreeMaxPathSumTest {

    private BinaryTreeMaxPathSum solution;

    @BeforeEach
    void setUp() {
        solution = new BinaryTreeMaxPathSum();
    }

    @Test
    @DisplayName("标准用例：路径 15→20→7，最大路径和为 42")
    void testStandardCase() {
        //       -10
        //       / \
        //      9  20
        //        /  \
        //       15   7
        TreeNode root = new TreeNode(-10,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        assertEquals(42, solution.maxPathSum(root));
    }

    @Test
    @DisplayName("单节点：最大路径和等于节点值")
    void testSingleNode() {
        assertEquals(1, solution.maxPathSum(new TreeNode(1)));
    }

    @Test
    @DisplayName("全为负数：最大路径和为最大的单节点值")
    void testAllNegative() {
        TreeNode root = new TreeNode(-3, new TreeNode(-1), new TreeNode(-2));
        assertEquals(-1, solution.maxPathSum(root));
    }

    @Test
    @DisplayName("路径可以只包含单个节点（子树贡献为负时不选）")
    void testPathCanSkipNegativeSubtree() {
        //    2
        //   / \
        // -1  -2
        TreeNode root = new TreeNode(2, new TreeNode(-1), new TreeNode(-2));
        assertEquals(2, solution.maxPathSum(root));
    }
}
