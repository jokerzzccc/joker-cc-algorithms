package com.joker.algorithms.graph;

import java.util.ArrayList;
import java.util.Collections;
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
 *   解法对比：
 *   - 解法一（Kahn 算法 / BFS）：统计入度，入度为 0 的先入队，BFS 处理。
 *     直接得到拓扑序，容易获取层级信息，时间 O(V+E)，空间 O(V+E)
 *   - 解法二（DFS 三色标记）：白(0)未访问、灰(1)访问中、黑(2)已完成。
 *     灰→灰说明有环，后序加入翻转得到拓扑序，时间 O(V+E)，空间 O(V+E)
 *
 * 时间复杂度：O(V + E)，V 为课程数，E 为依赖关系数
 * 空间复杂度：O(V + E)
 */
public class CourseScheduleII {

    /**
     * 解法一：Kahn 算法（BFS 拓扑排序）
     */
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

    /**
     * 解法二：DFS 三色标记拓扑排序
     * 颜色：0 = 未访问（白），1 = 访问中（灰，在递归栈中），2 = 已完成（黑）
     * 灰节点遇到灰节点 → 发现环
     * 后序加入列表，最后翻转得到拓扑序
     */
    public int[] findOrderDFS(int numCourses, int[][] prerequisites) {
        // 构建邻接表
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]); // prereq → course
        }

        int[] color = new int[numCourses];
        List<Integer> postOrder = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            if (color[i] == 0) {
                if (!dfs(graph, i, color, postOrder)) return new int[0]; // 有环
            }
        }

        // 翻转后序得到拓扑序
        Collections.reverse(postOrder);
        int[] result = new int[numCourses];
        for (int i = 0; i < numCourses; i++) result[i] = postOrder.get(i);
        return result;
    }

    private boolean dfs(List<List<Integer>> graph, int u, int[] color, List<Integer> postOrder) {
        color[u] = 1; // 标灰：进入递归栈
        for (int v : graph.get(u)) {
            if (color[v] == 1) return false;    // 灰→灰：发现环
            if (color[v] == 0 && !dfs(graph, v, color, postOrder)) return false;
        }
        color[u] = 2; // 标黑：离开递归栈
        postOrder.add(u); // 后序加入
        return true;
    }
}
