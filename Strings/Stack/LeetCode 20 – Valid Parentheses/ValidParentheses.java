
/*
 * LeetCode Problem: 20
 * Problem Name: Valid Parentheses
 * Difficulty: Easy
 * Topics: String, Stack
 * Pattern: Stack - LIFO
 *
 * --------------------------------------------------
 * PROBLEM DESCRIPTION:
 *
 * Given a string s containing only the characters
 * '(', ')', '{', '}', '[' and ']',
 * determine if the input string is valid.
 *
 * A string is valid if:
 *
 * 1. Every opening bracket has a corresponding
 *    closing bracket of the same type.
 *
 * 2. Brackets must close in the correct order.
 *
 * 3. Every closing bracket must match the most
 *    recent unmatched opening bracket.
 *
 * --------------------------------------------------
 * INPUT:
 *
 * s = "([])"
 *
 * OUTPUT:
 *
 * true
 *
 * EXPLANATION:
 *
 * '(' matches ')'
 * '[' matches ']'
 *
 * All brackets are correctly matched.
 *
 * --------------------------------------------------
 * ALGORITHM:
 *
 * 1. Create a Stack of Character type.
 * 2. Traverse the string character by character.
 * 3. If the current character is an opening bracket:
 *      - Push it onto the stack.
 *
 * 4. Otherwise, the current character is a closing
 *    bracket:
 *      - If the stack is empty, return false.
 *      - Read the top opening bracket using peek().
 *      - Check whether it matches the closing bracket.
 *      - If it matches, pop the opening bracket.
 *      - Otherwise, return false.
 *
 * 5. After traversing the entire string:
 *      - Return true if the stack is empty.
 *      - Otherwise, return false.
 *
 * --------------------------------------------------
 * DIFFERENT APPROACHES:
 *
 * 1. BRUTE FORCE - REPEATED PAIR REMOVAL:
 *    Repeatedly remove matching adjacent bracket pairs
 *    until no more pairs can be removed.
 *
 *    Time Complexity: O(n^2)
 *    Space Complexity: O(n)
 *
 * 2. STACK APPROACH:
 *    Push opening brackets and match each closing
 *    bracket with the most recent opening bracket.
 *
 *    Time Complexity: O(n)
 *    Auxiliary Space: O(n)
 *
 * 3. STACK WITH HASHMAP:
 *    Store closing-to-opening bracket mappings in
 *    a HashMap and use a stack for matching.
 *
 *    Time Complexity: O(n)
 *    Auxiliary Space: O(n)
 *
 * --------------------------------------------------
 * COMPLEXITY OF THIS SOLUTION:
 *
 * n = s.length()
 *
 * Time Complexity:
 * O(n)
 *
 * Each character is processed exactly once.
 *
 * Auxiliary Space Complexity:
 * O(n)
 *
 * In the worst case, all characters may be opening
 * brackets and stored in the stack.
 *
 * --------------------------------------------------
 */

import java.util.*;

class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }
            else {
                if(stack.isEmpty()) return false;

                char l=stack.peek();

                if((ch==')' && l=='(') ||
                   (ch=='}' && l=='{') ||
                   (ch==']' && l=='[')){
                    stack.pop();
                }
                else {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
