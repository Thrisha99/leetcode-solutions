
/*
 * LeetCode Problem: 14
 * Problem Name: Longest Common Prefix
 * Difficulty: Easy
 * Topic: Strings
 * Pattern: Vertical Scanning / Character Comparison
 *
 * --------------------------------------------------
 * PROBLEM DESCRIPTION:
 *
 * Given an array of strings strs, find the longest
 * common prefix string among all strings.
 *
 * If there is no common prefix, return an empty string.
 *
 * --------------------------------------------------
 * INPUT:
 *
 * strs = ["flower", "flow", "flight"]
 *
 * OUTPUT:
 *
 * "fl"
 *
 * EXPLANATION:
 *
 * "flower" starts with "fl".
 * "flow" starts with "fl".
 * "flight" starts with "fl".
 *
 * Therefore, the longest common prefix is "fl".
 *
 * --------------------------------------------------
 * ALGORITHM:
 *
 * 1. Check whether the input array is null or empty.
 * 2. Traverse each character of the first string.
 * 3. Store the current character in ch.
 * 4. Compare this character with the same index
 *    in every other string.
 * 5. Check whether the current string has ended.
 * 6. If a character differs or a string ends,
 *    return the prefix found so far.
 * 7. If all characters of the first string match,
 *    return the first string.
 *
 * --------------------------------------------------
 * DIFFERENT APPROACHES:
 *
 * 1. BRUTE FORCE:
 *    Generate possible prefixes and check whether
 *    every string starts with each prefix.
 *
 *    Time: O(n * m^2) in a straightforward implementation.
 *    Space: O(m) for prefix construction.
 *
 * 2. HORIZONTAL SCANNING:
 *    Start with the first string as the prefix.
 *    Compare it with each remaining string and
 *    shorten the prefix until it matches.
 *
 *    Time: O(n * m)
 *    Auxiliary Space: O(1)
 *
 * 3. VERTICAL SCANNING (CURRENT SOLUTION):
 *    Compare characters at the same index across
 *    all strings. Stop at the first mismatch.
 *
 *    Time: O(n * m)
 *    Auxiliary Space: O(1)
 *
 * 4. SORTING:
 *    Sort the strings and compare the first and
 *    last strings to find their common prefix.
 *
 *    Time: O(n log n * m) upper bound.
 *    Auxiliary Space: Depends on sorting implementation.
 *
 * --------------------------------------------------
 * COMPLEXITY OF CURRENT SOLUTION:
 *
 * n = Number of strings
 * m = Length of the shortest string
 *
 * Time Complexity: O(n * m)
 * Auxiliary Space: O(1)
 *
 * --------------------------------------------------
 */

class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs==null   || strs.length==0){
            return "";
        }
        for(int i=0;i<strs[0].length();i++){// from 0 to 1st string length
            char ch=strs[0].charAt(i);//f

            for(int j=1;j<strs.length;j++){// from 1 to length of arr input

                if(i >= strs[j].length() || (strs[j].charAt(i) != ch) ){//compares ith charater with next ith index of next string inputs
                    return strs[0].substring(0,i);
                }
            }
        }

        return strs[0];
    }
}
