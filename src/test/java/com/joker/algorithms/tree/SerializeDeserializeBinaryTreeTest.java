package com.joker.algorithms.tree;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayName("二叉树的序列化与反序列化")
class SerializeDeserializeBinaryTreeTest {

    private SerializeDeserializeBinaryTree solution;

    @BeforeEach
    void setUp() {
        solution = new SerializeDeserializeBinaryTree();
    }

    /** 辅助：比较两棵树结构和值是否相同 */
    private boolean isSameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val && isSameTree(a.left, b.left) && isSameTree(a.right, b.right);
    }

    @Test
    @DisplayName("标准树：序列化后反序列化，树结构不变")
    void testRoundTripStandard() {
        TreeNode root = new TreeNode(1,
            new TreeNode(2),
            new TreeNode(3, new TreeNode(4), new TreeNode(5))
        );
        String data = solution.serialize(root);
        TreeNode restored = solution.deserialize(data);
        assertEquals(true, isSameTree(root, restored));
    }

    @Test
    @DisplayName("空树：序列化为 '#'，反序列化后为 null")
    void testNullTree() {
        String data = solution.serialize(null);
        assertEquals("#", data);
        assertNull(solution.deserialize(data));
    }

    @Test
    @DisplayName("单节点：序列化后反序列化，值正确")
    void testSingleNode() {
        TreeNode root = new TreeNode(42);
        TreeNode restored = solution.deserialize(solution.serialize(root));
        assertEquals(42, restored.val);
        assertNull(restored.left);
        assertNull(restored.right);
    }

    @Test
    @DisplayName("只有左子树：反序列化后右子树为 null")
    void testLeftOnly() {
        TreeNode root = new TreeNode(1, new TreeNode(2), null);
        TreeNode restored = solution.deserialize(solution.serialize(root));
        assertEquals(true, isSameTree(root, restored));
    }
}
