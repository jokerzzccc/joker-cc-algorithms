package com.joker.algorithms.linkedlist;

/**
 * 链表节点定义（所有链表相关算法共用）
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    /** 工厂方法：从数组快速构建链表 */
    public static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : vals) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    /** 将链表转为数组（方便测试断言） */
    public int[] toArray() {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        ListNode cur = this;
        while (cur != null) {
            list.add(cur.val);
            cur = cur.next;
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
