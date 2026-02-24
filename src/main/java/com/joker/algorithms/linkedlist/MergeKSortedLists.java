package com.joker.algorithms.linkedlist;

import java.util.PriorityQueue;

/**
 * 题目：合并 K 个升序链表（LeetCode #23）
 * 难度：Hard
 * 模式：优先队列（小顶堆）
 *
 * 思路：
 *   解法对比：
 *   - 解法一（优先队列 / 小顶堆）：堆中维护 k 个链表头节点，每次取最小，
 *     时间 O(n log k)，空间 O(k)。适合链表数 k 较大的场景。
 *   - 解法二（分治合并）：递归将 k 个链表两两配对合并，每轮合并后链表数减半，
 *     时间 O(n log k)，空间 O(log k)（递归栈）。代码更简洁。
 *
 * 时间复杂度：O(n log k)，n 为总节点数，k 为链表数
 * 空间复杂度：O(k) 解法一，O(log k) 解法二
 */
public class MergeKSortedLists {

    /**
     * 解法一：优先队列（小顶堆）
     */
    public ListNode mergeKLists(ListNode[] lists) {
        // 小顶堆，按节点值排序
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);

        // 将每个链表的头节点加入堆
        for (ListNode head : lists) {
            if (head != null) pq.offer(head);
        }

        ListNode dummy = new ListNode(0); // 哑节点，简化边界处理
        ListNode cur = dummy;

        while (!pq.isEmpty()) {
            ListNode node = pq.poll();    // 取出最小节点
            cur.next = node;
            cur = cur.next;
            if (node.next != null) pq.offer(node.next); // 将下一个节点加入堆
        }
        return dummy.next;
    }

    /**
     * 解法二：分治合并
     * 递归地将 k 个链表两两配对合并，每轮链表数减半，共 log k 轮
     */
    public ListNode mergeKListsDC(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        return divideAndConquer(lists, 0, lists.length - 1);
    }

    private ListNode divideAndConquer(ListNode[] lists, int left, int right) {
        if (left == right) return lists[left];
        int mid = left + (right - left) / 2;
        ListNode l1 = divideAndConquer(lists, left, mid);
        ListNode l2 = divideAndConquer(lists, mid + 1, right);
        return mergeTwoLists(l1, l2);
    }

    /**
     * 合并两个有序链表（辅助方法）
     */
    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        cur.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}
