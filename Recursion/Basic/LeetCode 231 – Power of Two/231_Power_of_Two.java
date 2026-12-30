
/*
 * LeetCode 231: Power of Two
 *
 * Problem:
 * Given an integer n, return true if it is a power of two.
 * Otherwise, return false.
 *
 * A number is a power of two if:
 *
 * n = 2^x
 *
 * Where x is a non-negative integer.
 *
 * --------------------------------------------------
 * INPUT / OUTPUT
 * --------------------------------------------------
 *
 * Example 1:
 * Input:  n = 1
 * Output: true
 * Explanation: 2^0 = 1
 *
 * Example 2:
 * Input:  n = 16
 * Output: true
 * Explanation: 2^4 = 16
 *
 * Example 3:
 * Input:  n = 3
 * Output: false
 *
 * --------------------------------------------------
 * EDGE CASES
 * --------------------------------------------------
 *
 * n = 0  -> false
 * n = 1  -> true
 * n = 2  -> true
 * n = -2 -> false
 * n = 16 -> true
 * n = 18 -> false
 *
 * --------------------------------------------------
 * APPROACH 1: REPEATED DIVISION
 * --------------------------------------------------
 *
 * Basic Idea:
 *
 * A power of two can be repeatedly divided by 2
 * until the result becomes 1.
 *
 * Steps:
 *
 * 1. If n <= 0, return false.
 * 2. While n is divisible by 2:
 *       Divide n by 2.
 * 3. After the loop:
 *       If n == 1, return true.
 *       Otherwise, return false.
 *
 * Example:
 *
 * n = 16
 *
 * 16 / 2 = 8
 *  8 / 2 = 4
 *  4 / 2 = 2
 *  2 / 2 = 1
 *
 * Final n = 1
 * Result = true
 *
 * Java Implementation:
 */

class Solution1 {
    public boolean isPowerOfTwo(int n) {

        if(n <= 0) return false;

        while(n % 2 == 0) {
            n /= 2;
        }

        return n == 1;
    }
}

/*
 * Time Complexity: O(log n)
 *
 * Every iteration divides n by 2.
 * Therefore, the number of iterations is logarithmic.
 *
 * Space Complexity: O(1)
 *
 * Only the input variable n is modified.
 * No additional data structures are used.
 *
 * --------------------------------------------------
 * APPROACH 2: BIT MANIPULATION
 * --------------------------------------------------
 *
 * Basic Idea:
 *
 * Every positive power of two contains exactly
 * one set bit (1) in its binary representation.
 *
 * Examples:
 *
 * 1  = 0001
 * 2  = 0010
 * 4  = 0100
 * 8  = 1000
 * 16 = 10000
 *
 * Important Property:
 *
 * If n is a power of two:
 *
 * n & (n - 1) == 0
 *
 * Why?
 *
 * Subtracting 1 from a power of two changes
 * its only set bit to 0 and changes all lower
 * bits to 1.
 *
 * Example:
 *
 * n     = 8  = 1000
 * n - 1 = 7  = 0111
 *
 * AND operation:
 *
 *         1000
 *         0111
 *         ----
 *         0000
 *
 * Result = 0
 *
 * Steps:
 *
 * 1. Check whether n is positive.
 * 2. Perform n & (n - 1).
 * 3. If the result is zero, return true.
 * 4. Otherwise, return false.
 *
 * Java Implementation:
 */

class Solution2 {
    public boolean isPowerOfTwo(int n) {

        return n > 0 && (n & (n - 1)) == 0;
    }
}

/*
 * Time Complexity: O(1)
 *
 * Only a constant number of arithmetic
 * and bitwise operations are performed.
 *
 * Space Complexity: O(1)
 *
 * No additional data structures or loops
 * are required.
 *
 * --------------------------------------------------
 * APPROACH COMPARISON
 * --------------------------------------------------
 *
 * Criteria          Repeated Division    Bit Manipulation
 * --------------------------------------------------------
 * Technique         Mathematics          Bit Manipulation
 * Time              O(log n)              O(1)
 * Space             O(1)                  O(1)
 * Loop              Yes                   No
 * Implementation    Simple                Compact
 *
 * --------------------------------------------------
 * BEST APPROACH
 * --------------------------------------------------
 *
 * BEST: APPROACH 2 - BIT MANIPULATION
 *
 * Reasons:
 *
 * 1. O(1) time complexity.
 * 2. O(1) space complexity.
 * 3. No loop or repeated division.
 * 4. Uses the single-set-bit property of powers of two.
 *
 * Approach 1 is also correct and useful for
 * understanding the mathematical property.
 *
 * FINAL CONCLUSION:
 *
 * Best approach = Bit Manipulation
 * Time Complexity = O(1)
 * Space Complexity = O(1)
 *
 * Note:
 * Both approaches are correct.
 */
