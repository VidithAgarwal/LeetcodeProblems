// Problem: <name>  (NeetCode 150 / <topic>)
// https://leetcode.com/problems/<slug>/
//
// Approach: <the key idea in one or two sentences>
// Time: O(?)   Space: O(?)
// Mistake / trick to remember: <what I missed the first time, if anything>
//
// Run: java <folder>/<ClassName>.java

import java.util.*;

public class Solution {

    // Paste the LeetCode method here.
    static int solve(int[] nums) {
        return 0;
    }

    // Quick checks: the examples from the problem plus one edge case.
    public static void main(String[] args) {
        check(solve(new int[] {1, 2, 3}) == 0, "example 1");
        check(solve(new int[] {}) == 0, "empty input");
        System.out.println("all checks passed");
    }

    static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("failed: " + name);
    }
}
