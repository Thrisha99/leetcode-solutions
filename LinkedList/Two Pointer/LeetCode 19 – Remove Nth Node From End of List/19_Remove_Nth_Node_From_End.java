
/*
 * LeetCode: 19 - Remove Nth Node From End of List
 * Difficulty: Medium
 * Topic: Linked List
 * Pattern: Two Pointers
 *
 * ==================================================
 * 1. PROBLEM STATEMENT
 * ==================================================
 *
 * Given the head of a linked list, remove the nth
 * node from the end of the list and return its head.
 *
 * IMPORTANT:
 * n is counted from the END of the linked list.
 *
 * ==================================================
 * 2. INPUT AND OUTPUT
 * ==================================================
 *
 * Example 1:
 *
 * Input:
 * head = [1, 2, 3, 4, 5]
 * n = 2
 *
 * Output:
 * [1, 2, 3, 5]
 *
 * Explanation:
 * The second node from the end is 4.
 * Remove node 4.
 *
 * Example 2:
 *
 * Input:
 * head = [1]
 * n = 1
 *
 * Output:
 * []
 *
 * Explanation:
 * The only node is removed.
 *
 * Example 3:
 *
 * Input:
 * head = [1, 2]
 * n = 1
 *
 * Output:
 * [1]
 *
 * Explanation:
 * The last node is removed.
 *
 * ==================================================
 * 3. CONSTRAINTS
 * ==================================================
 *
 * - Number of nodes: 1 to 30
 * - 0 <= Node.val <= 100
 * - 1 <= n <= size of linked list
 *
 * ==================================================
 * 4. APPROACH 1: TWO-PASS / COUNTING
 * ==================================================
 *
 * IDEA:
 *
 * First traversal:
 * 1. Count the total number of nodes.
 * 2. Calculate the position of the node to remove
 *    from the beginning.
 *
 * Formula:
 *
 * index = size - n
 *
 * Here index is zero-based.
 *
 * Second traversal:
 * 1. Use a dummy node before head.
 * 2. Start from dummy.
 * 3. Move to the node just before the target.
 * 4. Skip the target node.
 * 5. Return dummy.next.
 *
 * PSEUDOCODE:
 *
 * dummy.next = head
 * current = head
 * size = 0
 *
 * while current != null:
 *     size++
 *     current = current.next
 *
 * index = size - n
 * previous = dummy
 *
 * repeat index times:
 *     previous = previous.next
 *
 * previous.next = previous.next.next
 *
 * return dummy.next
 *
 * TIME COMPLEXITY: O(n)
 *
 * First traversal counts n nodes.
 * Second traversal moves to the target's predecessor.
 * Total work is linear: O(n) + O(n) = O(n).
 *
 * SPACE COMPLEXITY: O(1)
 *
 * Only a fixed number of pointers and integers
 * are used.
 *
 * ==================================================
 * 5. APPROACH 2: ONE-PASS / TWO POINTERS
 * ==================================================
 *
 * IDEA:
 *
 * Use:
 * - Dummy node
 * - Fast pointer
 * - Slow pointer
 *
 * 1. Create a dummy node before head.
 * 2. Initialize fast and slow at dummy.
 * 3. Move fast n steps forward.
 * 4. Move fast and slow one step at a time until
 *    fast.next becomes null.
 * 5. Slow is now at the node before the target.
 * 6. Skip the target node.
 * 7. Return dummy.next.
 *
 * PSEUDOCODE:
 *
 * dummy.next = head
 * fast = dummy
 * slow = dummy
 *
 * repeat n times:
 *     fast = fast.next
 *
 * while fast.next != null:
 *     slow = slow.next
 *     fast = fast.next
 *
 * slow.next = slow.next.next
 *
 * return dummy.next
 *
 * TIME COMPLEXITY: O(n)
 *
 * Fast traverses the list once.
 * Slow also moves through part of the list.
 * Both movements together are linear.
 *
 * SPACE COMPLEXITY: O(1)
 *
 * Only two pointers and one dummy node are used.
 *
 * ==================================================
 * 6. JAVA IMPLEMENTATIONS
 * ==================================================
 */

class Solution {

    // APPROACH 1: TWO-PASS / COUNTING
    // Time: O(n)
    // Space: O(1)
 class ListNode {
     int val;
     ListNode next;
     ListNode(int x) {
         val = x;
         next = null;
     }
 }

    public ListNode removeNthFromEndTwoPass(ListNode head, int n) {

        // Dummy node handles deletion of the head
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        // First traversal: count nodes
        int size = 0;
        ListNode current = head;

        while (current != null) {
            size++;
            current = current.next;
        }

        // Convert position from end to zero-based index
        int index = size - n;

        // Start from dummy to reach target's predecessor
        ListNode previous = dummy;

        for (int i = 0; i < index; i++) {
            previous = previous.next;
        }

        // Skip the target node
        previous.next = previous.next.next;

        return dummy.next;
    }


    // APPROACH 2: ONE-PASS / TWO POINTERS
    // Time: O(n)
    // Space: O(1)
    // Preferred approach

    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Create dummy node before head
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        // Both pointers start at dummy
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Move fast n steps ahead
        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches last node
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Remove the node after slow
        slow.next = slow.next.next;

        return dummy.next;
    }
}


/*
 * ==================================================
 * 7. ALGORITHM / FLOWCHART
 * ==================================================
 *
 *                  START
 *                    |
 *                    v
 *             Create dummy node
 *             dummy.next = head
 *                    |
 *                    v
 *             fast = dummy
 *             slow = dummy
 *                    |
 *                    v
 *              Move fast n steps
 *                    |
 *                    v
 *           Is fast.next != null?
 *               /          \
 *             YES           NO
 *              |             |
 *              v             |
 *       Move slow one step   |
 *       Move fast one step   |
 *              |             |
 *              +-------------+
 *                    |
 *                    v
 *         slow.next = slow.next.next
 *                    |
 *                    v
 *            return dummy.next
 *                    |
 *                    v
 *                   END
 *
 * ==================================================
 * 8. EDGE CASES
 * ==================================================
 *
 * 1. SINGLE NODE
 *
 *    Input: [1], n = 1
 *    Output: []
 *
 * 2. REMOVE THE HEAD
 *
 *    Input: [1, 2, 3, 4, 5], n = 5
 *    Output: [2, 3, 4, 5]
 *
 * 3. REMOVE THE LAST NODE
 *
 *    Input: [1, 2, 3, 4, 5], n = 1
 *    Output: [1, 2, 3, 4]
 *
 * 4. TWO NODES, REMOVE THE FIRST
 *
 *    Input: [1, 2], n = 2
 *    Output: [2]
 *
 * 5. TWO NODES, REMOVE THE LAST
 *
 *    Input: [1, 2], n = 1
 *    Output: [1]
 *
 * 6. REMOVE A MIDDLE NODE
 *
 *    Input: [1, 2, 3, 4, 5], n = 3
 *    Output: [1, 2, 4, 5]
 *
 * ==================================================
 * 9. WHY DO WE NEED A DUMMY NODE?
 * ==================================================
 *
 * Without a dummy node, deleting the head requires
 * a separate condition.
 *
 * With a dummy node:
 *
 * dummy -> 1 -> 2 -> 3 -> null
 *
 * Every target node has a predecessor, including
 * the original head.
 *
 * After deletion, return dummy.next because the
 * original head may have changed.
 *
 * ==================================================
 * 10. COMMON MISTAKES
 * ==================================================
 *
 * 1. Moving fast n - 1 steps instead of n steps
 *    when both pointers start at dummy.
 *
 * 2. Using fast != null instead of fast.next != null
 *    in the second loop.
 *
 * 3. Returning head instead of dummy.next.
 *    The original head might have been deleted.
 *
 * 4. Deleting slow instead of slow.next.
 *    Slow must stop at the predecessor of the target.
 *
 * 5. Forgetting to create a dummy node.
 *    Removing the head then needs separate handling.
 *
 * 6. Counting from the beginning without converting
 *    the position from the end.
 *
 * ==================================================
 * 11. INTERVIEW EXPLANATION
 * ==================================================
 *
 * I use a dummy node and two pointers.
 *
 * Both pointers start at the dummy node. I move the
 * fast pointer n steps ahead to maintain a gap of n
 * nodes between the pointers.
 *
 * Then I move both pointers one step at a time until
 * fast reaches the last node.
 *
 * At this point, slow is positioned immediately
 * before the node that needs to be removed.
 *
 * I skip that node by updating slow.next and return
 * dummy.next.
 *
 * Time Complexity: O(n)
 * Auxiliary Space Complexity: O(1)
 *
 * ==================================================
 * 12. APPROACH COMPARISON
 * ==================================================
 *
 * Feature             Two-Pass       One-Pass
 * --------------------------------------------------
 * Traversals          2              1
 * Counts nodes        Yes            No
 * Extra space         O(1)           O(1)
 * Time                O(n)           O(n)
 * Dummy node          Yes            Yes
 *
 * PREFERRED APPROACH:
 * One-pass / Two Pointers.
 */
