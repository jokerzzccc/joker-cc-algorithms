package com.joker.algorithms.linkedlist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayName("合并 K 个升序链表")
class MergeKSortedListsTest {

    private MergeKSortedLists solution;

    @BeforeEach
    void setUp() {
        solution = new MergeKSortedLists();
    }

    @Test
    @DisplayName("三条链表合并：结果有序")
    void testMergeThreeLists() {
        ListNode[] lists = {
            ListNode.of(1, 4, 5),
            ListNode.of(1, 3, 4),
            ListNode.of(2, 6)
        };
        assertArrayEquals(
            new int[]{1, 1, 2, 3, 4, 4, 5, 6},
            solution.mergeKLists(lists).toArray()
        );
    }

    @Test
    @DisplayName("空链表数组：返回 null")
    void testEmptyArray() {
        assertNull(solution.mergeKLists(new ListNode[0]));
    }

    @Test
    @DisplayName("包含空链表的数组：忽略空链表")
    void testArrayWithNullLists() {
        ListNode[] lists = {null};
        assertNull(solution.mergeKLists(lists));
    }

    @Test
    @DisplayName("单条链表：原样返回")
    void testSingleList() {
        ListNode[] lists = {ListNode.of(1, 2, 3)};
        assertArrayEquals(new int[]{1, 2, 3}, solution.mergeKLists(lists).toArray());
    }

    @Test
    @DisplayName("两条链表各含一个元素：合并后有序")
    void testTwoSingleNodeLists() {
        ListNode[] lists = {ListNode.of(2), ListNode.of(1)};
        assertArrayEquals(new int[]{1, 2}, solution.mergeKLists(lists).toArray());
    }

    // ---- 解法二：分治合并 ----

    @Test
    @DisplayName("分治：三条链表合并结果与堆方法一致")
    void testDCMergeThreeLists() {
        ListNode[] lists = {
            ListNode.of(1, 4, 5),
            ListNode.of(1, 3, 4),
            ListNode.of(2, 6)
        };
        assertArrayEquals(
            new int[]{1, 1, 2, 3, 4, 4, 5, 6},
            solution.mergeKListsDC(lists).toArray()
        );
    }

    @Test
    @DisplayName("分治：空链表数组返回 null")
    void testDCEmptyArray() {
        assertNull(solution.mergeKListsDC(new ListNode[0]));
    }

    @Test
    @DisplayName("分治：单条链表原样返回")
    void testDCSingleList() {
        ListNode[] lists = {ListNode.of(1, 2, 3)};
        assertArrayEquals(new int[]{1, 2, 3}, solution.mergeKListsDC(lists).toArray());
    }

    @Test
    @DisplayName("分治：两条单节点链表合并后有序")
    void testDCTwoSingleNodeLists() {
        ListNode[] lists = {ListNode.of(2), ListNode.of(1)};
        assertArrayEquals(new int[]{1, 2}, solution.mergeKListsDC(lists).toArray());
    }
}
