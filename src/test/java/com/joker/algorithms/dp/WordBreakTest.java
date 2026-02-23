package com.joker.algorithms.dp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("单词拆分")
class WordBreakTest {

    private WordBreak solution;

    @BeforeEach
    void setUp() {
        solution = new WordBreak();
    }

    @Test
    @DisplayName("记忆化搜索：leetcode 可拆分为 leet + code")
    void testMemoCanBreak() {
        assertTrue(solution.wordBreak("leetcode", List.of("leet", "code")));
    }

    @Test
    @DisplayName("记忆化搜索：catsandog 无法被字典拆分")
    void testMemoCannotBreak() {
        assertFalse(solution.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
    }

    @Test
    @DisplayName("记忆化搜索：applepenapple 可重复使用字典单词")
    void testMemoReuseWords() {
        assertTrue(solution.wordBreak("applepenapple", List.of("apple", "pen")));
    }

    @Test
    @DisplayName("DP：leetcode 可拆分")
    void testDpCanBreak() {
        assertTrue(solution.wordBreakDP("leetcode", List.of("leet", "code")));
    }

    @Test
    @DisplayName("DP：catsandog 无法拆分")
    void testDpCannotBreak() {
        assertFalse(solution.wordBreakDP("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
    }

    @Test
    @DisplayName("DP：单字符匹配")
    void testDpSingleChar() {
        assertTrue(solution.wordBreakDP("a", List.of("a")));
    }
}
