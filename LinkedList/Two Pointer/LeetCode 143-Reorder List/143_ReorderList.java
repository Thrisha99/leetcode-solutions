
import java.util.ArrayList;
import java.util.List;

/*
 * ==========================================================
 * LEETCODE 143 - REORDER LIST
 * ==========================================================
 *
 * TOPIC:
 * Linked List
 *
 * PATTERN:
 * Fast & Slow Pointers + Reverse Linked List + Merge
 *
 * ----------------------------------------------------------
 * PROBLEM:
 *
 * Given the head of a singly linked list, reorder the list
 * in the following pattern:
 *
 * L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 ...
 *
 * You must reorder the list in-place.
 *
 * You cannot change the values inside the nodes.
 * Only the node connections should be changed.
 *
 * ----------------------------------------------------------
 * INPUT:
 *
 * head = [1, 2, 3, 4]
 *
 * OUTPUT:
 *
 * [1, 4, 2, 3]
 *
 * EXPLANATION:
 *
 * Original:  1 -> 2 -> 3 -> 4
 * Reordered: 1 -> 4 -> 2 -> 3
 *
 * ----------------------------------------------------------
 * EXAMPLE 2:
 *
 * Input:
 * head = [1, 2, 3, 4, 5]
 *
 * Output:
 * [1, 5, 2, 4, 3]
 *
 * ----------------------------------------------------------
 * EXAMPLE 3:
 *
 * Input:
 * head = [1, 2, 3, 4, 5, 6]
 *
 * Output:
 * [1, 6, 2, 5, 3, 4]
 *
 * ----------------------------------------------------------
 * CONSTRAINTS:
 *
 * 1 <= number of nodes <= 5 * 10^4
 * 1 <= Node.val <= 1000
 *
 * ----------------------------------------------------------
 * EDGE CASES:
 *
 * 1. Single node:
 *    [1] -> [1]
 *
 * 2. Two nodes:
 *    [1, 2] -> [1, 2]
 *
 * 3. Three nodes:
 *    [1, 2, 3] -> [1, 3, 2]
 *
 * 4. Odd number of nodes:
 *    [1, 2, 3, 4, 5]
 *    -> [1, 5, 2, 4, 3]
 *
 * 5. Even number of nodes:
 *    [1, 2, 3, 4, 5, 6]
 *    -> [1, 6, 2, 5, 3, 4]
 *
 * 6. Null head:
 *    null -> null
 *
 * IMPORTANT:
 * The original node values must not be modified.
 * Only the next pointers are rearranged.
 */


// ==========================================================
// APPROACH 1: BRUTE FORCE / AUXILIARY ARRAY
// ==========================================================

class BruteForceSolution {

    public void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        // Store all node references in an ArrayList
        List<ListNode> nodes = new ArrayList<>();

        ListNode curr = head;

        while (curr != null) {
            nodes.add(curr);
            curr = curr.next;
        }

        int left = 0;
        int right = nodes.size() - 1;

        // Reconnect nodes from both ends
        while (left < right) {

            nodes.get(left).next = nodes.get(right);
            left++;

            if (left == right) {
                break;
            }

            nodes.get(right).next = nodes.get(left);
            right--;
        }

        // Terminate the final node
        nodes.get(left).next = null;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Handle null and single-node lists.
 * 2. Store all linked-list node references in an ArrayList.
 * 3. Initialize left = 0 and right = n - 1.
 * 4. Connect the left node to the right node.
 * 5. Move left forward.
 * 6. If both pointers meet, stop.
 * 7. Connect the right node to the new left node.
 * 8. Move right backward.
 * 9. Repeat until the pointers meet.
 * 10. Set the final node's next to null.
 *
 * PSEUDOCODE:
 *
 * nodes = store all nodes
 *
 * left = 0
 * right = n - 1
 *
 * WHILE left < right:
 *
 *     nodes[left].next = nodes[right]
 *     left++
 *
 *     IF left == right:
 *         BREAK
 *
 *     nodes[right].next = nodes[left]
 *     right--
 *
 * nodes[left].next = null
 *
 * RETURN
 *
 * TIME COMPLEXITY:
 * O(n)
 *
 * - Traversing the linked list: O(n)
 * - Storing node references: O(n)
 * - Reconnecting nodes: O(n)
 *
 * AUXILIARY SPACE:
 * O(n)
 *
 * The ArrayList stores references to all n nodes.
 *
 * ADVANTAGE:
 * Easy to understand because nodes can be accessed
 * directly using their indices.
 *
 * DISADVANTAGE:
 * Requires extra memory.
 */


// ==========================================================
// APPROACH 2: OPTIMAL
// FAST & SLOW + REVERSE + MERGE
// ==========================================================

class Solution {

    public void reorderList(ListNode head) {

        // Handle edge cases
        if (head == null || head.next == null) {
            return;
        }

        // ------------------------------------------
        // STEP 1: FIND THE MIDDLE
        // ------------------------------------------

        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {

            fast = fast.next.next;
            slow = slow.next;
        }

        // ------------------------------------------
        // STEP 2: SEPARATE THE TWO HALVES
        // ------------------------------------------

        ListNode first = head;

        ListNode curr = slow.next;

        slow.next = null;

        // ------------------------------------------
        // STEP 3: REVERSE THE SECOND HALF
        // ------------------------------------------

        ListNode prev = null;

        while (curr != null) {

            ListNode temp = curr.next;

            curr.next = prev;

            prev = curr;

            curr = temp;
        }

        // ------------------------------------------
        // STEP 4: MERGE BOTH HALVES ALTERNATELY
        // ------------------------------------------

        ListNode second = prev;

        while (second != null) {

            ListNode t1 = first.next;
            ListNode t2 = second.next;

            first.next = second;

            second.next = t1;

            first = t1;

            second = t2;
        }
    }
}

/*
 * ==========================================================
 * ALGORITHM:
 * ==========================================================
 *
 * STEP 1: FIND THE MIDDLE
 *
 * - Initialize slow and fast at head.
 * - Move slow by one node.
 * - Move fast by two nodes.
 * - When fast reaches the end, slow reaches the middle
 *   or the first node of the second half.
 *
 * STEP 2: SEPARATE THE HALVES
 *
 * - first = head
 * - curr = slow.next
 * - slow.next = null
 *
 * STEP 3: REVERSE THE SECOND HALF
 *
 * - Initialize prev = null.
 * - Reverse the links using curr and temp.
 * - At the end, prev becomes the head of the reversed half.
 *
 * STEP 4: MERGE
 *
 * - Initialize second = prev.
 * - Save first.next in t1.
 * - Save second.next in t2.
 * - Connect first to second.
 * - Connect second to t1.
 * - Advance first and second.
 * - Repeat until second becomes null.
 *
 * ==========================================================
 * PSEUDOCODE:
 * ==========================================================
 *
 * IF head == null OR head.next == null:
 *     RETURN
 *
 * slow = head
 * fast = head
 *
 * WHILE fast != null AND fast.next != null:
 *     fast = fast.next.next
 *     slow = slow.next
 *
 * first = head
 * curr = slow.next
 * slow.next = null
 *
 * prev = null
 *
 * WHILE curr != null:
 *     temp = curr.next
 *     curr.next = prev
 *     prev = curr
 *     curr = temp
 *
 * second = prev
 *
 * WHILE second != null:
 *
 *     t1 = first.next
 *     t2 = second.next
 *
 *     first.next = second
 *     second.next = t1
 *
 *     first = t1
 *     second = t2
 *
 * RETURN
 *
 * ==========================================================
 * TIME COMPLEXITY:
 * ==========================================================
 *
 * O(n)
 *
 * 1. Finding the middle: O(n)
 * 2. Separating the halves: O(1)
 * 3. Reversing the second half: O(n)
 * 4. Merging both halves: O(n)
 *
 * Total: O(n) + O(n) + O(n) = O(n)
 *
 * ==========================================================
 * AUXILIARY SPACE:
 * ==========================================================
 *
 * O(1)
 *
 * Only a fixed number of pointer variables are used.
 * No ArrayList, array or additional data structure
 * is required.
 *
 * ==========================================================
 * RECOMMENDED APPROACH:
 *
 * Approach 2 - Fast & Slow + Reverse + Merge
 *
 * Reason:
 * - Linear time.
 * - Constant auxiliary space.
 * - Reorders the original nodes in-place.
 */


// ==========================================================
// LINKED LIST NODE
// ==========================================================

// For standalone Java compilation.
// LeetCode already provides this definition,
// so remove this class when submitting to LeetCode.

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
