
/*
 * LeetCode: 142 - Linked List Cycle II
 * Difficulty: Medium
 * Topic: Linked List
 * Pattern: Slow and Fast Pointers
 * Algorithm: Floyd's Cycle Detection Algorithm
 *
 * ==================================================
 * 1. PROBLEM STATEMENT
 * ==================================================
 *
 * Given the head of a linked list, return the node
 * where the cycle begins.
 *
 * If there is no cycle, return null.
 *
 * IMPORTANT:
 * Return the actual ListNode reference, not its value.
 *
 * ==================================================
 * 2. INPUT AND OUTPUT
 * ==================================================
 *
 * Example 1:
 *
 * Input:
 * head = [3, 2, 0, -4], pos = 1
 *
 * The tail connects to the node at index 1.
 *
 * Output:
 * Tail connects to node with value 2.
 *
 * Example 2:
 *
 * Input:
 * head = [1, 2], pos = 0
 *
 * The tail connects to the first node.
 *
 * Output:
 * Tail connects to node with value 1.
 *
 * Example 3:
 *
 * Input:
 * head = [1], pos = -1
 *
 * There is no cycle.
 *
 * Output:
 * null
 *
 * NOTE:
 * pos is used to describe the cycle connection.
 * It is not passed as an argument to detectCycle().
 *
 * ==================================================
 * 3. CONSTRAINTS
 * ==================================================
 *
 * - Number of nodes: 0 to 10^4
 * - -10^5 <= Node.val <= 10^5
 * - pos is -1 or a valid index in the linked list.
 *
 * ==================================================
 * 4. APPROACH 1: HASHSET
 * ==================================================
 *
 * IDEA:
 *
 * Maintain a HashSet containing references to nodes
 * that have already been visited.
 *
 * 1. Start traversing from head.
 * 2. Check whether the current node is already present.
 * 3. If present, this node is the cycle starting node.
 * 4. Otherwise, add the current node to the HashSet.
 * 5. Move to the next node.
 * 6. If traversal reaches null, no cycle exists.
 *
 * PSEUDOCODE:
 *
 * visited = empty HashSet
 * current = head
 *
 * while current != null:
 *
 *     if current exists in visited:
 *         return current
 *
 *     add current to visited
 *     current = current.next
 *
 * return null
 *
 * TIME COMPLEXITY: O(n)
 *
 * Each node is visited at most once before a repeated
 * node is detected or null is reached.
 *
 * SPACE COMPLEXITY: O(n)
 *
 * In the worst case, every node is stored in the
 * HashSet.
 *
 * JAVA CODE:
 *
 * import java.util.HashSet;
 * import java.util.Set;
 *
 * ==================================================
 * 5. APPROACH 2: FLOYD'S CYCLE DETECTION
 * ==================================================
 *
 * IDEA:
 *
 * Use two pointers:
 *
 * Slow pointer -> moves one step.
 * Fast pointer -> moves two steps.
 *
 * This approach has TWO PHASES.
 *
 * PHASE 1: DETECT THE CYCLE
 *
 * 1. Initialize slow and fast at head.
 * 2. Move slow by one node.
 * 3. Move fast by two nodes.
 * 4. If they meet, a cycle exists.
 * 5. If fast reaches null, no cycle exists.
 *
 * PHASE 2: FIND THE CYCLE START
 *
 * 1. Reset fast to head.
 * 2. Keep slow at the meeting node.
 * 3. Move both pointers one node at a time.
 * 4. Their next meeting point is the cycle start.
 * 5. Return either pointer.
 *
 * PSEUDOCODE:
 *
 * slow = head
 * fast = head
 *
 * while fast != null AND fast.next != null:
 *
 *     slow = slow.next
 *     fast = fast.next.next
 *
 *     if slow == fast:
 *
 *         fast = head
 *
 *         while slow != fast:
 *             slow = slow.next
 *             fast = fast.next
 *
 *         return slow
 *
 * return null
 *
 * TIME COMPLEXITY: O(n)
 *
 * The detection phase and the cycle-start phase
 * together require linear time.
 *
 * SPACE COMPLEXITY: O(1)
 *
 * Only two pointers are used.
 * No extra collection or data structure is required.
 *
 * ==================================================
 * 6. JAVA IMPLEMENTATIONS
 * ==================================================
 */

import java.util.HashSet;
import java.util.Set;

public class Solution {
    class ListNode {
     int val;
     ListNode next;
     ListNode(int x) {
         val = x;
         next = null;
     }
 }

    // APPROACH 1: HASHSET
    // Time: O(n)
    // Space: O(n)

    public ListNode detectCycleHashSet(ListNode head) {

        Set<ListNode> visited = new HashSet<>();

        ListNode current = head;

        while (current != null) {

            // A previously visited node means a cycle exists
            if (visited.contains(current)) {
                return current;
            }

            // Store the current node reference
            visited.add(current);

            // Move to the next node
            current = current.next;
        }

        // No cycle exists
        return null;
    }


    // APPROACH 2: FLOYD'S CYCLE DETECTION
    // Time: O(n)
    // Space: O(1)
    // Optimal approach

    public ListNode detectCycle(ListNode head) {

        ListNode fast = head;
        ListNode slow = head;

        // PHASE 1: DETECT THE CYCLE

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // Both pointers meet inside the cycle
            if (slow == fast) {

                // PHASE 2: FIND THE CYCLE START

                // Reset only the fast pointer
                fast = head;

                // Move both pointers one step at a time
                while (fast != slow) {

                    slow = slow.next;
                    fast = fast.next;
                }

                // Both point to the cycle starting node
                return slow;
            }
        }

        // Fast reached null: no cycle exists
        return null;
    }
}


/*
 * ==================================================
 * 7. ALGORITHM / FLOWCHART
 * ==================================================
 *
 *                 START
 *                   |
 *                   v
 *            slow = head
 *            fast = head
 *                   |
 *                   v
 *       Is fast != null AND
 *          fast.next != null?
 *             /          \
 *           YES           NO
 *            |             |
 *            v             v
 *      slow = slow.next   return null
 *      fast = fast.next.next
 *            |
 *            v
 *       slow == fast?
 *         /       \
 *       YES        NO
 *        |          |
 *        v          |
 *   fast = head     |
 *        |          |
 *        v          |
 *   slow != fast?   |
 *      /    \       |
 *    YES     NO     |
 *     |       |     |
 *     v       v     |
 *  Move both  return slow
 *  one step          |
 *     |              |
 *     +--------------+
 *
 * ==================================================
 * 8. EDGE CASES
 * ==================================================
 *
 * 1. EMPTY LINKED LIST
 *
 *    Input: head = null
 *    Output: null
 *
 * 2. SINGLE NODE WITHOUT CYCLE
 *
 *    Input: 1 -> null
 *    Output: null
 *
 * 3. SINGLE NODE WITH SELF-CYCLE
 *
 *    Input: 1 -> 1 ...
 *    Output: node 1
 *
 * 4. TWO NODES WITHOUT CYCLE
 *
 *    Input: 1 -> 2 -> null
 *    Output: null
 *
 * 5. CYCLE STARTS AT HEAD
 *
 *    Input: 1 -> 2 -> 3 -> 1 ...
 *    Output: node 1
 *
 * 6. CYCLE STARTS IN THE MIDDLE
 *
 *    Input: 1 -> 2 -> 3 -> 4 -> 5 -> 3 ...
 *    Output: node 3
 *
 * 7. CYCLE STARTS AT THE LAST NODE
 *
 *    A node points to itself.
 *    Output: that same node.
 *
 * ==================================================
 * 9. COMMON MISTAKES
 * ==================================================
 *
 * 1. Using slow == fast before moving the pointers.
 *    Both initially point to head, so this would
 *    incorrectly identify a cycle.
 *
 * 2. Using only fast != null as the loop condition.
 *    fast.next must also be checked before accessing
 *    fast.next.next.
 *
 * 3. Resetting both pointers to head.
 *    Only fast should be reset. Slow must remain
 *    at the meeting point.
 *
 * 4. Moving fast two steps in Phase 2.
 *    Both pointers must move one step in Phase 2.
 *
 * 5. Returning head instead of null when no cycle
 *    exists.
 *
 * 6. Comparing slow.val == fast.val.
 *    Node values may be duplicated. Compare references
 *    using slow == fast.
 *
 * 7. Returning the meeting node from Phase 1.
 *    The meeting node is not necessarily the cycle start.
 *
 * ==================================================
 * 10. INTERVIEW EXPLANATION
 * ==================================================
 *
 * I use Floyd's Cycle Detection Algorithm, which
 * uses two pointers moving at different speeds.
 *
 * In the first phase, the slow pointer moves one step
 * and the fast pointer moves two steps. If they meet,
 * a cycle exists.
 *
 * In the second phase, I reset the fast pointer to
 * the head while keeping slow at the meeting point.
 * Both pointers then move one step at a time.
 *
 * Their next meeting point is the beginning of the
 * cycle.
 *
 * If the fast pointer reaches null, there is no cycle.
 *
 * Time Complexity: O(n)
 * Auxiliary Space Complexity: O(1)
 *
 * ==================================================
 * 11. APPROACH COMPARISON
 * ==================================================
 *
 * Feature             HashSet       Floyd
 * --------------------------------------------------
 * Time                O(n)          O(n)
 * Space               O(n)          O(1)
 * Extra structure     HashSet       None
 * Traversal           One pass      Two phases
 * Optimal space       No            Yes
 *
 * PREFERRED APPROACH:
 * Floyd's Cycle Detection Algorithm.
 */
