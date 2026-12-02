
/*
 * LeetCode Problem: 438
 * Problem Name: Find All Anagrams in a String
 * Difficulty: Medium
 * Topic: Strings, Sliding Window, Frequency Array
 *
 * --------------------------------------------------
 * PROBLEM DESCRIPTION:
 *
 * Given two strings s and p, return an array of all
 * the start indices of p's anagrams in s.
 *
 * An anagram is a rearrangement of the characters
 * of another string.
 *
 * --------------------------------------------------
 * INPUT:
 *
 * s = "cbaebabacd"
 * p = "abc"
 *
 * OUTPUT:
 *
 * [0, 6]
 *
 * EXPLANATION:
 *
 * Substring "cba" at index 0 is an anagram of "abc".
 * Substring "bac" at index 6 is an anagram of "abc".
 *
 * --------------------------------------------------
 * ALGORITHM:
 *
 * 1. Create two frequency arrays of size 26.
 * 2. Store the character frequencies of p in freq.
 * 3. Use two pointers l and r to maintain a
 *    fixed-size sliding window in s.
 * 4. Add the incoming character to the window frequency.
 * 5. Once the window size equals p.length():
 *      - Compare both frequency arrays.
 *      - If equal, add l to the result list.
 *      - Remove the outgoing character.
 *      - Move l forward.
 * 6. Move r forward and repeat.
 * 7. Return the result list.
 *
 * --------------------------------------------------
 * DIFFERENT APPROACHES:
 *
 * 1. BRUTE FORCE:
 *    Generate every substring of length p.length().
 *    Sort each substring and p.
 *    Compare the sorted strings.
 *
 *    Time Complexity: O((n-m+1) * m log m)
 *
 * 2. FREQUENCY ARRAY + SLIDING WINDOW:
 *    Maintain character frequencies using arrays.
 *    Compare the frequency arrays for every window.
 *
 *    Time Complexity: O(26 * n) = O(n)
 *    Auxiliary Space: O(26) = O(1)
 *
 * 3. OPTIMIZED SLIDING WINDOW:
 *    Maintain character frequency differences or
 *    a matching-count variable to avoid comparing
 *    all 26 frequency positions for every window.
 *
 *    Time Complexity: O(n)
 *    Auxiliary Space: O(26) = O(1)
 *
 * --------------------------------------------------
 * COMPLEXITY OF THIS SOLUTION:
 *
 * n = s.length()
 * m = p.length()
 *
 * Time Complexity:
 * O(n)
 *
 * Frequency array creation: O(m)
 * Sliding window traversal: O(n)
 * Array comparison: O(26) per window
 *
 * Since the alphabet size is fixed at 26,
 * total time complexity is O(n).
 *
 * Auxiliary Space Complexity:
 * O(1)
 *
 * Two frequency arrays of fixed size 26 are used.
 *
 * Output Space:
 * O(n) in the worst case.
 *
 * --------------------------------------------------
 */

import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list=new ArrayList<>();
        int[] freq=new int[26];
        int[] fr=new int[26];
        if(p.length()>s.length()) return list;
        for(int i=0;i<p.length();i++){
            freq[p.charAt(i)-'a']++;
        }
        int l=0;
        int r=0;
        int len=p.length();
        while(r<s.length() ){
            fr[s.charAt(r)-'a']++;
            if(r-l+1 == len)
            {
                if(Arrays.equals(freq,fr)){
                list.add(l);
                
            }
            fr[s.charAt(l)-'a']--;
                l++;
            }
            r++;
        }
        return list;
    }
}
