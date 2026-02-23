package com.joker.algorithms.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("二叉树的最近公共祖先")
class LowestCommonAncestorTest {

    private LowestCommonAncestor solution;

    @BeforeEach
    void setUp() {
        solution = new LowestCommonAncestor();
    }

    @Test
    @DisplayName("p 和 q 在根节点两侧：LCA 为根节点")
    void testLcaIsRoot() {
        //       3
        //      / \
        //     5   1
        //    / \ / \
        //   6  2 0  8
        TreeNode n6 = new TreeNode(6);
        TreeNode n2 = new TreeNode(2);
        TreeNode n0 = new TreeNode(0);
        TreeNode n8 = new TreeNode(8);
        TreeNode n5 = new TreeNode(5, n6, n2);
        TreeNode n1 = new TreeNode(1, n0, n8);
        TreeNode root = new TreeNode(3, n5, n1);

        assertEquals(root, solution.lowestCommonAncestor(root, n5, n1));
    }

    @Test
    @DisplayName("p 是 q 的祖先：LCA 为 p 自身")
    void testPIsAncestorOfQ() {
        TreeNode n6 = new TreeNode(6);
        TreeNode n2 = new TreeNode(2);
        TreeNode n5 = new TreeNode(5, n6, n2);
        TreeNode root = new TreeNode(3, n5, new TreeNode(1));

        assertEquals(n5, solution.lowestCommonAncestor(root, n5, n2));
    }

    @Test
    @DisplayName("两个相邻兄弟节点：LCA 为它们的父节点")
    void testSiblingNodes() {
        TreeNode left = new TreeNode(2);
        TreeNode right = new TreeNode(3);
        TreeNode root = new TreeNode(1, left, right);

        assertEquals(root, solution.lowestCommonAncestor(root, left, right));
    }
}
