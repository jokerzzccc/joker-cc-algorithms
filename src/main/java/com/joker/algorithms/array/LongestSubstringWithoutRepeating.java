package com.joker.algorithms.array;

import java.util.HashMap;
import java.util.Map;

/**
 * 题目：无重复字符的最长子串（LeetCode #3）
 * 难度：Medium
 * 模式：滑动窗口
 *
 * 思路：
 *   维护一个滑动窗口 [left, right]，保证窗口内无重复字符。
 *   用哈希表记录每个字符最近出现的位置。
 *   当 right 遇到已在窗口内的字符时，将 left 跳到该字符上次出现位置的下一个。
 *   每次更新答案为窗口长度 right - left + 1 的最大值。
 *
 * 时间复杂度：O(n)
 * 空间复杂度：O(min(m, n))，m 为字符集大小
 */
public class LongestSubstringWithoutRepeating {

    public int lengthOfLongestSubstring(String s) {
        // 记录字符最近出现的位置（索引）
        Map<Character, Integer> lastIndex = new HashMap<>();
        int ans = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // 若字符已在窗口内，将 left 移到冲突字符的下一位
            if (lastIndex.containsKey(c) && lastIndex.get(c) >= left) {
                left = lastIndex.get(c) + 1;
            }
            lastIndex.put(c, right);
            ans = Math.max(ans, right - left + 1);
        }
        return ans;
    }
}
