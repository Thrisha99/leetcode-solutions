
import java.util.ArrayList;
import java.util.Stack;

/*
 * LEETCODE 234: PALINDROME LINKED LIST
 *
 * Problem:
 * Given the head of a singly linked list, return true if the
 * linked list is a palindrome. Otherwise, return false.
 *
 * Example 1:
 * Input:  head = [1, 2, 2, 1]
 * Output: true
 *
 * Example 2:
 * Input:  head = [1, 2]
 * Output: false
 *
 * Example 3:
 * Input:  head = [1, 2, 3, 2, 1]
 * Output: true
 *
 * Constraints:
 * 1 <= number of nodes <= 10^5
 * 0 <= Node.val <= 9
 *
 * Palindrome:
 * A sequence that reads the same forward and backward.
 *
 * Example:
 * 1 -> 2 -> 3 -> 2 -> 1  (Palindrome)
 * 1 -> 2 -> 3            (Not a palindrome)
 *
 * NOTE:
 * This file contains a custom ListNode class for standalone
 * Java compilation. Remove it when submitting to LeetCode.
 */

// ============================================================
// APPROACH 1: ARRAYLIST
// ============================================================

class ArrayListSolution {

    public boolean isPalindrome(ListNode head) {

        ArrayList<Integer> values = new ArrayList<>();

        ListNode curr = head;

        // Store all node values
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }

        // Compare values from both ends
        int left = 0;
        int right = values.size() - 1;

        while (left < right) {

            if (!values.get(left).equals(values.get(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Traverse the linked list.
 * 2. Store every node value in an ArrayList.
 * 3. Initialize left = 0 and right = size - 1.
 * 4. Compare values at both positions.
 * 5. If they differ, return false.
 * 6. Move left forward and right backward.
 * 7. If all pairs match, return true.
 *
 * TIME COMPLEXITY:
 * O(n) - One traversal to store values and another to compare.
 *
 * SPACE COMPLEXITY:
 * O(n) - ArrayList stores all n node values.
 */


// ============================================================
// APPROACH 2: STACK
// ============================================================

class StackSolution {

    public boolean isPalindrome(ListNode head) {

        Stack<Integer> stack = new Stack<>();

        ListNode curr = head;

        // Push all values into stack
        while (curr != null) {
            stack.push(curr.val);
            curr = curr.next;
        }

        curr = head;

        // Compare original list with reversed stack order
        while (curr != null) {

            if (curr.val != stack.pop()) {
                return false;
            }

            curr = curr.next;
        }

        return true;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Traverse the linked list.
 * 2. Push every node value into a stack.
 * 3. Traverse the linked list again.
 * 4. Pop one value from the stack.
 * 5. Compare the popped value with the current node value.
 * 6. If they differ, return false.
 * 7. If all values match, return true.
 *
 * TIME COMPLEXITY:
 * O(n) - One traversal to fill the stack and one to compare.
 *
 * SPACE COMPLEXITY:
 * O(n) - Stack stores all n values.
 */


// ============================================================
// APPROACH 3: SLOW/FAST POINTER + REVERSE FROM SLOW
// ============================================================

class ReverseFromSlowSolution {

    public boolean isPalindrome(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        // Find the middle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse from slow to the end
        ListNode prev = null;
        ListNode curr = slow;

        while (curr != null) {

            ListNode nextNode = curr.next;

            curr.next = prev;

            prev = curr;
            curr = nextNode;
        }

        // Compare the first part and reversed second part
        ListNode first = head;
        ListNode second = prev;

        while (second != null) {

            if (first.val != second.val) {
                return false;
            }

            first = first.next;
            second = second.next;
        }

        return true;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Initialize slow and fast at head.
 * 2. Move slow by one node and fast by two nodes.
 * 3. When fast reaches the end, slow points to:
 *      - The second half's first node for even length.
 *      - The middle node for odd length.
 * 4. Reverse the list starting from slow.
 * 5. Compare head with the reversed list.
 * 6. Stop when the reversed list becomes null.
 * 7. If any pair differs, return false.
 * 8. Otherwise, return true.
 *
 * TIME COMPLEXITY:
 * O(n) - Finding the middle, reversing, and comparing each
 * take linear time.
 *
 * SPACE COMPLEXITY:
 * O(1) auxiliary space - Only a constant number of pointers.
 *
 * NOTE:
 * For odd length, the middle node is included in the reversed
 * portion. This is still correct because the middle value
 * compares with itself.
 */


// ============================================================
// APPROACH 4: OPTIMAL - REVERSE ONLY THE SECOND HALF
// ============================================================

class Solution {

    public boolean isPalindrome(ListNode head) {

        // STEP 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {

            fast = fast.next.next;
            slow = slow.next;
        }

        // STEP 2: Skip the middle node for odd length
        if (fast != null) {
            slow = slow.next;
        }

        // STEP 3: Reverse the second half
        slow = reverseList(slow);

        // STEP 4: Compare both halves
        fast = head;

        while (slow != null) {

            if (fast.val != slow.val) {
                return false;
            }

            fast = fast.next;
            slow = slow.next;
        }

        return true;
    }

    // Helper method to reverse a linked list
    private ListNode reverseList(ListNode head) {

        ListNode prev = null;

        while (head != null) {

            ListNode next = head.next;

            head.next = prev;

            prev = head;
            head = next;
        }

        return prev;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Initialize slow and fast at head.
 * 2. Move slow one step and fast two steps.
 * 3. When the loop ends:
 *      - If fast is null, the list has even length.
 *      - If fast is not null, the list has odd length.
 * 4. For odd length, move slow one extra step to skip middle.
 * 5. Reverse the second half using reverseList().
 * 6. Set fast to head.
 * 7. Compare nodes from the first half and reversed second half.
 * 8. If any values differ, return false.
 * 9. If all comparisons match, return true.
 *
 * TIME COMPLEXITY:
 * O(n) - Middle finding, reversal, and comparison are linear.
 *
 * SPACE COMPLEXITY:
 * O(1) auxiliary space - No extra collection or recursion.
 *
 * THIS IS THE RECOMMENDED APPROACH.
 */


// ============================================================
// CUSTOM LISTNODE CLASS FOR STANDALONE JAVA COMPILATION
// ============================================================

class ListNode {

    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
