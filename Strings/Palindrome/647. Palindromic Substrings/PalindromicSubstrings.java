public class PalindromicSubstrings {
    
}

/*
 * LeetCode Problem: 647
 * Problem Name: Palindromic Substrings
 * Topic: Strings
 * Pattern: Expand Around Center
 * Difficulty: Medium
 *
 * ---------------------------------------------------------
 * PROBLEM DESCRIPTION
 * ---------------------------------------------------------
 *
 * Given a string s, return the number of palindromic
 * substrings in it.
 *
 * A string is a palindrome if it reads the same forward
 * and backward.
 *
 * A substring is a contiguous sequence of characters
 * within a string.
 *
 * IMPORTANT:
 * Every occurrence must be counted separately.
 *
 * Example:
 * Input:  s = "aaa"
 * Output: 6
 *
 * Explanation:
 * Palindromic substrings:
 * "a"   -> index 0
 * "a"   -> index 1
 * "a"   -> index 2
 * "aa"  -> indices 0-1
 * "aa"  -> indices 1-2
 * "aaa" -> indices 0-2
 *
 * Total = 6
 *
 * ---------------------------------------------------------
 * APPROACH 1: BRUTE FORCE
 * ---------------------------------------------------------
 *
 * 1. Generate every possible substring.
 * 2. Check whether each substring is a palindrome.
 * 3. If it is a palindrome, increase count.
 *
 * Time Complexity: O(n^3)
 * Auxiliary Space: O(1), excluding substring allocations.
 *
 * ---------------------------------------------------------
 * APPROACH 2: DYNAMIC PROGRAMMING
 * ---------------------------------------------------------
 *
 * 1. Create a 2D boolean DP array.
 * 2. dp[i][j] indicates whether substring s[i...j]
 *    is a palindrome.
 * 3. A substring is a palindrome when:
 *    - Its first and last characters are equal.
 *    - Its inner substring is also a palindrome,
 *      or its length is less than or equal to 3.
 * 4. Count every true DP entry.
 *
 * Time Complexity: O(n^2)
 * Auxiliary Space: O(n^2)
 *
 * ---------------------------------------------------------
 * APPROACH 3: EXPAND AROUND CENTER (OPTIMAL)
 * ---------------------------------------------------------
 *
 * KEY IDEA:
 *
 * Every palindrome has a center.
 *
 * There are two types of palindrome centers:
 *
 * 1. Odd-length palindrome:
 *    It has one middle character.
 *    Example: "aba"
 *
 *    Initial pointers: l = i, h = i
 *
 * 2. Even-length palindrome:
 *    It has two middle characters.
 *    Example: "abba"
 *
 *    Initial pointers: l = i, h = i + 1
 *
 * From each center:
 * 1. Compare the characters at l and h.
 * 2. If they are equal, a palindrome is found.
 * 3. Increase count.
 * 4. Expand outward by decreasing l and increasing h.
 * 5. Stop when the pointers go outside the string
 *    or the characters do not match.
 *
 * YOUR IMPLEMENTATION:
 *
 * - The outer loop visits every possible center.
 * - expand(s, i, i) checks odd-length palindromes.
 * - expand(s, i, i + 1) checks even-length palindromes.
 * - The helper method returns how many palindromes
 *   are found around that particular center.
 * - The returned values are added to the total count.
 *
 * Time Complexity: O(n^2)
 * Auxiliary Space: O(1)
 *
 * ---------------------------------------------------------
 * JAVA METHODS USED
 * ---------------------------------------------------------
 *
 * s.length()
 * Returns the length of the string.
 *
 * s.charAt(index)
 * Returns the character at the specified index.
 *
 * ---------------------------------------------------------
 * FINAL CODE - YOUR IMPLEMENTATION
 * ---------------------------------------------------------
 */

class Solution {

    public int countSubstrings(String s) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {

            // Check odd-length palindromes
            count += expand(s, i, i);

            // Check even-length palindromes
            count += expand(s, i, i + 1);
        }

        return count;
    }

    public int expand(String s, int l, int h) {

        int count = 0;

        while (l >= 0 && h < s.length()
                && (s.charAt(l) == s.charAt(h))) {

            count++;

            l--;
            h++;
        }

        return count;
    }
}

/*
 * ---------------------------------------------------------
 * COMPLEXITY ANALYSIS
 * ---------------------------------------------------------
 *
 * Time Complexity: O(n^2)
 *
 * There are n possible starting positions for centers.
 * For each position, we check:
 * - One odd-length center.
 * - One even-length center.
 *
 * In the worst case, each expansion can take O(n) time.
 *
 * Therefore:
 * O(n * n) = O(n^2)
 *
 * Auxiliary Space: O(1)
 *
 * Only a few variables are used:
 * count, i, l, h.
 *
 * No additional array, HashMap, or DP table is created.
 *
 * ---------------------------------------------------------
 * EDGE CASES
 * ---------------------------------------------------------
 *
 * Input: "a"
 * Output: 1
 *
 * Input: "abc"
 * Output: 3
 *
 * Input: "aaa"
 * Output: 6
 *
 * Input: "abba"
 * Output: 6
 *
 * Input: "racecar"
 * Output: 10
 *
 * ---------------------------------------------------------
 * INTERVIEW EXPLANATION
 * ---------------------------------------------------------
 *
 * I used the Expand Around Center technique to count
 * palindromic substrings.
 *
 * Every palindrome has either one center character
 * (odd length) or two center characters (even length).
 *
 * I iterate through the string and expand around both
 * types of centers.
 *
 * Whenever the left and right characters match, I
 * increment the count and continue expanding outward.
 *
 * The helper method returns the number of palindromes
 * found around a particular center.
 *
 * The overall time complexity is O(n^2), and the
 * auxiliary space complexity is O(1).
 */
