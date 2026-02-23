package com.joker.algorithms.tree;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 题目：二叉树的序列化与反序列化（LeetCode #297）
 * 难度：Hard
 * 模式：BFS 层序编解码
 *
 * 思路：
 *   序列化：BFS 层序遍历，将节点值依次写入字符串，null 节点用 "#" 表示。
 *   反序列化：按层序依次恢复节点，用队列维护待填充子节点的父节点列表。
 *
 *   格式示例：
 *     树 [1,2,3,null,null,4,5] → "1,2,3,#,#,4,5"
 *
 *   为什么用 BFS 而不是 DFS：
 *     BFS 序列化结果与 LeetCode 格式一致，直观易理解。
 *     DFS 前序也可以，但需要处理更多边界情况。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(n)
 */
public class SerializeDeserializeBinaryTree {

    private static final String NULL_MARKER = "#";
    private static final String DELIMITER = ",";

    /**
     * 序列化：树 → 字符串（BFS 层序）
     */
    public String serialize(TreeNode root) {
        if (root == null) return NULL_MARKER;

        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                sb.append(NULL_MARKER).append(DELIMITER);
            } else {
                sb.append(node.val).append(DELIMITER);
                // null 子节点也需要入队，以便序列化时记录位置
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }
        // 去掉末尾多余的逗号
        return sb.substring(0, sb.length() - 1);
    }

    /**
     * 反序列化：字符串 → 树（BFS 层序还原）
     */
    public TreeNode deserialize(String data) {
        if (NULL_MARKER.equals(data)) return null;

        String[] vals = data.split(DELIMITER);
        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;

        while (!queue.isEmpty() && i < vals.length) {
            TreeNode parent = queue.poll();

            // 填充左子节点
            if (!NULL_MARKER.equals(vals[i])) {
                parent.left = new TreeNode(Integer.parseInt(vals[i]));
                queue.offer(parent.left);
            }
            i++;

            // 填充右子节点
            if (i < vals.length && !NULL_MARKER.equals(vals[i])) {
                parent.right = new TreeNode(Integer.parseInt(vals[i]));
                queue.offer(parent.right);
            }
            i++;
        }
        return root;
    }
}
