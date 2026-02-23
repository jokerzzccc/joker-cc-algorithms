package com.joker.algorithms.tree;

/**
 * 题目：二叉树中的最大路径和（LeetCode #124）
 * 难度：Hard
 * 模式：树形 DP（后序遍历 + 全局变量）
 *
 * 思路：
 *   路径可以经过任意节点，但必须是连续的（不能有分叉）。
 *   对每个节点，以它为"拐点"的最大路径 = 左贡献 + 右贡献 + 自身值。
 *   每个节点向父节点的最大贡献 = max(0, 自身值 + max(左贡献, 右贡献))。
 *   （若贡献为负则不选，取 0）
 *
 *   后序遍历：先得到左右子树的最大贡献，再计算当前节点的最大路径并更新全局最大值。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(h)，h 为树高（递归栈）
 */
public class BinaryTreeMaxPathSum {

    private int maxSum;

    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        dfs(root);
        return maxSum;
    }

    /**
     * 返回以 node 为根节点，向下延伸的最大贡献值（单侧路径）
     */
    private int dfs(TreeNode node) {
        if (node == null) return 0;

        // 递归计算左右子树的最大贡献（负贡献取 0，即不选）
        int leftGain = Math.max(0, dfs(node.left));
        int rightGain = Math.max(0, dfs(node.right));

        // 以当前节点为拐点的完整路径和
        int pathThroughNode = node.val + leftGain + rightGain;
        maxSum = Math.max(maxSum, pathThroughNode);

        // 向上只能选一侧（不能拐弯）
        return node.val + Math.max(leftGain, rightGain);
    }
}
