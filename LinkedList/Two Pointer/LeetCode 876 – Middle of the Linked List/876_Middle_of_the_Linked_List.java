
/*
 * LeetCode: 876 - Middle of the Linked List
 * Difficulty: Easy
 * Topic: Linked List
 * Pattern: Slow and Fast Pointers
 *
 * --------------------------------------------------
 * PROBLEM STATEMENT
 * --------------------------------------------------
 * Given the head of a singly linked list, return the
 * middle node of the linked list.
 *
 * If there are two middle nodes, return the SECOND
 * middle node.
 *
 * --------------------------------------------------
 * INPUT
 * --------------------------------------------------
 * head = [1, 2, 3, 4, 5]
 *
 * OUTPUT
 * --------------------------------------------------
 * [3, 4, 5]
 *
 * Explanation:
 * The middle node is 3. Return the node starting
 * from 3, not just its value.
 *
 * --------------------------------------------------
 * EXAMPLE 2
 * --------------------------------------------------
 * Input:  head = [1, 2, 3, 4, 5, 6]
 * Output: [4, 5, 6]
 *
 * Explanation:
 * There are two middle nodes: 3 and 4.
 * Return the SECOND middle node, which is 4.
 *
 * --------------------------------------------------
 * CONSTRAINTS
 * --------------------------------------------------
 * - Number of nodes: 1 to 100
 * - 1 <= Node.val <= 100
 *
 * --------------------------------------------------
 * APPROACH 1: TWO-PASS / COUNTING APPROACH
 * --------------------------------------------------
 *
 * IDEA:
 * 1. Traverse the linked list once and count the nodes.
 * 2. Calculate middle index using count / 2.
 * 3. Start another traversal from head.
 * 4. Move count / 2 steps to reach the middle node.
 *
 * PSEUDOCODE:
 *
 * count = 0
 * current = head
 *
 * while current != null:
 *     count++
 *     current = current.next
 *
 * middleIndex = count / 2
 * middle = head
 *
 * repeat middleIndex times:
 *     middle = middle.next
 *
 * return middle
 *
 * TIME COMPLEXITY:
 * O(n) + O(n) = O(n)
 *
 * First traversal counts all nodes.
 * Second traversal reaches the middle node.
 *
 * SPACE COMPLEXITY:
 * O(1)
 *
 * Only a fixed number of pointer and integer variables
 * are used. No extra data structure is created.
 *
 * --------------------------------------------------
 * APPROACH 2: SLOW AND FAST POINTERS
 * --------------------------------------------------
 *
 * IDEA:
 * 1. Initialize both pointers at head.
 * 2. Move slow pointer by one node.
 * 3. Move fast pointer by two nodes.
 * 4. Continue while fast and fast.next are not null.
 * 5. When fast reaches the end, slow is at the middle.
 * 6. Return slow.
 *
 * PSEUDOCODE:
 *
 * slow = head
 * fast = head
 *
 * while fast != null AND fast.next != null:
 *     slow = slow.next
 *     fast = fast.next.next
 *
 * return slow
 *
 * TIME COMPLEXITY:
 * O(n)
 *
 * The fast pointer travels approximately n/2 steps.
 * Each loop iteration advances the fast pointer by
 * two nodes, so the entire list is traversed in O(n).
 *
 * SPACE COMPLEXITY:
 * O(1)
 *
 * Only two pointers are used.
 *
 * --------------------------------------------------
 * JAVA IMPLEMENTATIONS
 * --------------------------------------------------
 */

class Solution {

    // APPROACH 1: TWO-PASS / COUNTING
    public ListNode middleNodeTwoPass(ListNode head) {

        // Step 1: Count the total number of nodes
        int count = 0;
        ListNode current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        // Step 2: Calculate the middle index
        int middleIndex = count / 2;

        // Step 3: Start again from the head
        ListNode middle = head;

        // Step 4: Move to the middle index
        for (int i = 0; i < middleIndex; i++) {
            middle = middle.next;
        }

        // Step 5: Return the middle node
        return middle;
    }


    // APPROACH 2: SLOW AND FAST POINTERS
    // Optimal one-pass approach
    public ListNode middleNode(ListNode head) {

        // Both pointers start at the head
        ListNode slow = head;
        ListNode fast = head;

        // Fast moves two steps; slow moves one step
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // Slow points to the middle node
        return slow;
    }
}


/*
 * --------------------------------------------------
 * EDGE CASES
 * --------------------------------------------------
 *
 * 1. SINGLE NODE
 *    Input:  [1]
 *    Output: [1]
 *    Reason: The only node is the middle node.
 *
 * 2. TWO NODES
 *    Input:  [1, 2]
 *    Output: [2]
 *    Reason: Return the second middle node.
 *
 * 3. ODD NUMBER OF NODES
 *    Input:  [1, 2, 3, 4, 5]
 *    Output: [3, 4, 5]
 *
 * 4. EVEN NUMBER OF NODES
 *    Input:  [1, 2, 3, 4, 5, 6]
 *    Output: [4, 5, 6]
 *
 * 5. LAST NODE IS THE MIDDLE
 *    Input:  [1, 2, 3]
 *    Output: [2, 3]
 *
 * Note:
 * LeetCode guarantees at least one node, so head is
 * not null under the given constraints.
 *
 * --------------------------------------------------
 * COMMON MISTAKES
 * --------------------------------------------------
 *
 * 1. Using fast != null alone in the while condition.
 *    Problem: fast.next.next may cause a NullPointerException.
 *
 * 2. Moving both pointers by one step.
 *    Problem: Both pointers reach the end together.
 *
 * 3. Returning slow.val instead of slow.
 *    Problem: The method must return a ListNode.
 *
 * 4. Returning the first middle for an even list.
 *    Problem: LeetCode expects the second middle.
 *
 * 5. Initializing fast at head.next without adjusting
 *    the loop logic.
 *    Problem: It can change which middle is returned.
 *
 * --------------------------------------------------
 * INTERVIEW EXPLANATION
 * --------------------------------------------------
 *
 * I use the Slow and Fast Pointer technique.
 * Both pointers start at the head. The slow pointer
 * moves one step, while the fast pointer moves two
 * steps in each iteration.
 *
 * When the fast pointer reaches the end of the list,
 * the slow pointer will be at the middle node.
 *
 * This approach traverses the linked list only once
 * and uses constant extra space.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
