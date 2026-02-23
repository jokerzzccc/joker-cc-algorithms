package com.joker.algorithms.linkedlist;

import java.util.PriorityQueue;

/**
 * 题目：合并 K 个升序链表（LeetCode #23）
 * 难度：Hard
 * 模式：优先队列（小顶堆）
 *
 * 思路：
 *   用小顶堆维护每个链表当前的头节点。
 *   每次从堆中取出最小节点，接到结果链表末尾，
 *   然后将该节点的下一个节点加入堆（若存在）。
 *   重复直到堆空。
 *
 * 时间复杂度：O(n log k)，n 为总节点数，k 为链表数
 * 空间复杂度：O(k)（堆大小）
 */
public class MergeKSortedLists {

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
}
