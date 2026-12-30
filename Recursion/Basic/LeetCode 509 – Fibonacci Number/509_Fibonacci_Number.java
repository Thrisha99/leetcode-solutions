
/*
 * LeetCode 509: Fibonacci Number
 *
 * Problem:
 * The Fibonacci sequence is a sequence where each number
 * is the sum of the two preceding numbers.
 *
 * Fibonacci Formula:
 * F(n) = F(n-1) + F(n-2)
 *
 * Base Cases:
 * F(0) = 0
 * F(1) = 1
 *
 * --------------------------------------------------
 * INPUT / OUTPUT
 * --------------------------------------------------
 *
 * Example 1:
 * Input:  n = 2
 * Output: 1
 *
 * Explanation:
 * F(2) = F(1) + F(0)
 *      = 1 + 0
 *      = 1
 *
 * Example 2:
 * Input:  n = 4
 * Output: 3
 *
 * Explanation:
 * F(4) = F(3) + F(2)
 *      = 2 + 1
 *      = 3
 *
 * --------------------------------------------------
 * EDGE CASES
 * --------------------------------------------------
 *
 * 1. n = 0 -> Output: 0
 * 2. n = 1 -> Output: 1
 * 3. n = 2 -> Output: 1
 * 4. n = 3 -> Output: 2
 * 5. Maximum constraint n = 30 -> Output: 832040
 *
 * --------------------------------------------------
 * APPROACH: ITERATIVE DYNAMIC PROGRAMMING
 * (TABULATION WITH CONSTANT SPACE)
 * --------------------------------------------------
 *
 * Basic Idea:
 *
 * Calculate Fibonacci numbers from left to right.
 *
 * Instead of storing the entire Fibonacci sequence,
 * maintain only the previous two numbers.
 *
 * Variables:
 *
 * f = Previous Fibonacci number (F(i-2))
 * s = Current Fibonacci number (F(i-1))
 * t = Next Fibonacci number (F(i))
 *
 * Algorithm:
 *
 * 1. If n <= 1, return n directly.
 *
 * 2. Initialize:
 *    f = 0
 *    s = 1
 *
 * 3. Start iteration from i = 2 until i = n.
 *
 * 4. Calculate:
 *    t = f + s
 *
 * 5. Update:
 *    f = s
 *    s = t
 *
 * 6. Return s.
 *
 * --------------------------------------------------
 * PSEUDOCODE
 * --------------------------------------------------
 *
 * FIB(n):
 *
 *     if n <= 1:
 *         return n
 *
 *     f = 0
 *     s = 1
 *
 *     for i = 2 to n:
 *
 *         t = f + s
 *         f = s
 *         s = t
 *
 *     return s
 *
 * --------------------------------------------------
 * JAVA IMPLEMENTATION
 * --------------------------------------------------
 */

class Solution {
    public int fib(int n) {

        if(n <= 1) return n;

        int f = 0;
        int s = 1;

        for(int i = 2; i <= n; i++) {

            int t = f + s;

            f = s;
            s = t;
        }

        return s;
    }
}

/*
 * --------------------------------------------------
 * TIME COMPLEXITY
 * --------------------------------------------------
 *
 * O(n)
 *
 * The loop executes from 2 to n.
 *
 * Therefore, approximately n-1 iterations are performed.
 *
 * Each iteration performs constant-time operations:
 * addition and variable assignments.
 *
 * --------------------------------------------------
 * SPACE COMPLEXITY
 * --------------------------------------------------
 *
 * O(1)
 *
 * Only three integer variables are used:
 * f, s, and t.
 *
 * No array or additional data structure is required.
 *
 * --------------------------------------------------
 * FINAL APPROACH
 * --------------------------------------------------
 *
 * Technique:
 * Dynamic Programming - Tabulation
 *
 * Optimization:
 * Space Optimized DP
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Key Idea:
 * Store only the previous two Fibonacci numbers
 * instead of maintaining the entire sequence.
 */
