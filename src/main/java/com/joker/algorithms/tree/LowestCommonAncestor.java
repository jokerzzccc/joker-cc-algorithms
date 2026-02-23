package com.joker.algorithms.tree;

/**
 * 题目：二叉树的最近公共祖先（LeetCode #236）
 * 难度：Medium
 * 模式：DFS 后序遍历
 *
 * 思路：
 *   递归在左右子树中分别寻找 p 和 q。
 *   - 若当前节点是 p 或 q，直接返回当前节点
 *   - 若左右子树各返回一个非空节点，说明 p 和 q 分别在两侧，当前节点即为 LCA
 *   - 若只有一侧返回非空，则 LCA 在那一侧
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(h)，h 为树高
 */
public class LowestCommonAncestor {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // 遇到 null 或目标节点直接返回
        if (root == null || root == p || root == q) return root;

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // p 和 q 分别在左右子树 → 当前节点是 LCA
        if (left != null && right != null) return root;

        // 只在一侧找到，LCA 在该侧
        return left != null ? left : right;
    }
}
