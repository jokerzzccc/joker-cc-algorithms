package com.joker.algorithms.array;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("无重复字符的最长子串")
class LongestSubstringWithoutRepeatingTest {

    private LongestSubstringWithoutRepeating solution;

    @BeforeEach
    void setUp() {
        solution = new LongestSubstringWithoutRepeating();
    }

    @Test
    @DisplayName("abcabcbb：最长无重复子串为 abc，长度 3")
    void testAbcabcbb() {
        assertEquals(3, solution.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    @DisplayName("bbbbb：所有字符相同，最长长度为 1")
    void testAllSame() {
        assertEquals(1, solution.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    @DisplayName("pwwkew：最长无重复子串为 wke，长度 3")
    void testPwwkew() {
        assertEquals(3, solution.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    @DisplayName("空字符串：最长长度为 0")
    void testEmpty() {
        assertEquals(0, solution.lengthOfLongestSubstring(""));
    }

    @Test
    @DisplayName("单字符：最长长度为 1")
    void testSingleChar() {
        assertEquals(1, solution.lengthOfLongestSubstring("a"));
    }

    @Test
    @DisplayName("全部不重复：最长长度等于字符串长度")
    void testAllUnique() {
        assertEquals(5, solution.lengthOfLongestSubstring("abcde"));
    }
}
