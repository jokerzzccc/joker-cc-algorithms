package com.joker.algorithms.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 题目：课程表 II（LeetCode #210）
 * 难度：Medium
 * 模式：拓扑排序（Kahn 算法，BFS）
 *
 * 思路：
 *   课程之间存在先修关系，本质是有向图的拓扑排序。
 *   若图中存在环，则无法完成所有课程（返回空数组）。
 *
 *   Kahn 算法步骤：
 *     1. 统计每个节点的入度
 *     2. 将入度为 0 的节点加入队列（可以直接学习）
 *     3. BFS：弹出节点，减少其邻居入度；若邻居入度变为 0，则入队
 *     4. 若最终选课数 == numCourses，说明无环；否则有环
 *
 * 时间复杂度：O(V + E)，V 为课程数，E 为依赖关系数
 * 空间复杂度：O(V + E)
 */
public class CourseScheduleII {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // 构建邻接表和入度数组
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());

        for (int[] pre : prerequisites) {
            int course = pre[0], prereq = pre[1];
            graph.get(prereq).add(course); // prereq → course
            inDegree[course]++;
        }

        // 将所有入度为 0 的课程入队
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        // BFS 拓扑排序
        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            // 减少邻居入度，入度为 0 则可以学习
            for (int next : graph.get(course)) {
                if (--inDegree[next] == 0) queue.offer(next);
            }
        }

        // 若排序完的课程数不等于总数，说明有环
        return idx == numCourses ? order : new int[0];
    }
}
