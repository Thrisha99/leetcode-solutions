
/*
 * ============================================================
 * PROBLEM: Longest Palindromic Substring
 * LEETCODE NUMBER: 5
 * DIFFICULTY: Medium
 * TOPIC: Strings
 * PATTERN: Expand Around Center
 * ============================================================
 *
 * PROBLEM STATEMENT:
 * Given a string s, return the longest palindromic substring
 * in s.
 *
 * INPUT:
 * String s
 *
 * OUTPUT:
 * The longest substring that reads the same forward
 * and backward.
 *
 * EXAMPLE 1:
 * Input:  s = "babad"
 * Output: "bab"
 * Explanation: "aba" is also a valid answer.
 *
 * EXAMPLE 2:
 * Input:  s = "cbbd"
 * Output: "bb"
 *
 * EXAMPLE 3:
 * Input:  s = "a"
 * Output: "a"
 *
 * EXAMPLE 4:
 * Input:  s = "ac"
 * Output: "a" or "c"
 *
 * ============================================================
 * DATA STRUCTURES AND CONCEPTS:
 *
 * 1. String:
 *    Stores the input.
 *
 * 2. Two Pointers:
 *    l = left pointer
 *    h = right pointer
 *
 * 3. Expand Around Center:
 *    Odd center:  l = i,     h = i
 *    Even center: l = i - 1, h = i
 *
 * 4. substring():
 *    Extracts the longest palindrome.
 *
 * No HashMap, HashSet, Stack, or extra array is required.
 *
 * ============================================================
 * APPROACHES:
 *
 * 1. Brute Force:
 *    Generate every possible substring and check whether
 *    it is a palindrome.
 *    Time: O(n^3)
 *    Auxiliary Space: O(1), excluding substring allocations.
 *
 * 2. Dynamic Programming:
 *    Use a 2D boolean array to remember whether a substring
 *    is a palindrome.
 *    Time: O(n^2)
 *    Auxiliary Space: O(n^2)
 *
 * 3. Expand Around Center:
 *    Expand outward from every possible odd and even center.
 *    Time: O(n^2)
 *    Auxiliary Space: O(1)
 *
 * SELECTED APPROACH:
 * Expand Around Center
 *
 * ============================================================
 * ALGORITHM:
 *
 * 1. If the string length is 0 or 1, return the string.
 * 2. Initialize lps = "".
 * 3. Traverse every possible center using i.
 * 4. Odd-length palindrome:
 *       l = i
 *       h = i
 * 5. Expand while the pointers are within bounds and
 *    the characters match.
 * 6. Extract the palindrome using substring(l + 1, h).
 * 7. Update lps if the extracted palindrome is longer.
 * 8. Even-length palindrome:
 *       l = i - 1
 *       h = i
 * 9. Repeat the expansion and update process.
 * 10. Return lps.
 *
 * ============================================================
 * IMPORTANT JAVA METHODS:
 *
 * s.length()             -> Returns string length.
 * s.charAt(index)         -> Returns character at an index.
 * s.substring(start, end) -> Extracts characters from start
 *                             to end - 1.
 *
 * ============================================================
 * COMPLEXITY:
 *
 * Time Complexity: O(n^2)
 * Auxiliary Space: O(1)
 *
 * The algorithm checks O(n) possible centers.
 * Each center can expand up to O(n) positions.
 *
 * ============================================================
 * EDGE CASES:
 *
 * 1. Empty string: ""
 * 2. Single character: "a"
 * 3. No repeated adjacent characters: "abcd"
 * 4. Odd palindrome: "babad"
 * 5. Even palindrome: "cbbd"
 * 6. Entire string is palindrome: "racecar"
 * 7. All characters are same: "aaaa"
 *
 * ============================================================
 * COMMON MISTAKES:
 *
 * 1. Checking only odd centers and missing even palindromes.
 * 2. Checking only even centers and missing odd palindromes.
 * 3. Accessing charAt() before checking pointer boundaries.
 * 4. Using substring(l, h) instead of substring(l + 1, h)
 *    after the pointers have moved outside the palindrome.
 * 5. Forgetting that substring() excludes its end index.
 * 6. Updating lps when the new palindrome is shorter.
 *
 * ============================================================
 * INTERVIEW EXPLANATION:
 *
 * I use the Expand Around Center technique.
 * Every palindrome has a center. The center can be a single
 * character for an odd-length palindrome or the gap between
 * two characters for an even-length palindrome.
 *
 * I iterate through the string and check both center types.
 * From each center, I expand the left and right pointers
 * while the characters match.
 *
 * After expansion, I extract the palindrome and update the
 * longest palindrome found so far.
 *
 * This solution takes O(n^2) time and O(1) auxiliary space.
 *
 * ============================================================
 */

class Solution {
    public String longestPalindrome(String s) {

        // Edge case: empty string or single character
        if (s.length() <= 1)
            return s;

        // Stores the longest palindrome found so far
        String lps = "";

        // Check every possible center
        for (int i = 1; i < s.length(); i++) {

            // ==========================================
            // APPROACH 1: ODD-LENGTH PALINDROME
            // Both pointers start at the same character
            // Example: "bab"
            // ==========================================

            int l = i;
            int h = i;

            // Expand outward while characters match
            while (l >= 0 && h < s.length()
                    && s.charAt(l) == s.charAt(h)) {

                l--;
                h++;
            }

            // Pointers have moved one position outside
            // the palindrome.
            String pal = s.substring(l + 1, h);

            // Update longest palindrome
            if (pal.length() > lps.length()) {
                lps = pal;
            }

            // ==========================================
            // APPROACH 2: EVEN-LENGTH PALINDROME
            // Pointers start at adjacent characters
            // Example: "bb"
            // ==========================================

            l = i - 1;
            h = i;

            // Expand outward while characters match
            while (l >= 0 && h < s.length()
                    && s.charAt(l) == s.charAt(h)) {

                l--;
                h++;
            }

            // Extract the even-length palindrome
            pal = s.substring(l + 1, h);

            // Update longest palindrome
            if (pal.length() > lps.length()) {
                lps = pal;
            }
        }

        // Return the longest palindrome
        return lps;
    }
}
