
/*
 * ============================================================
 * LEETCODE 21 - MERGE TWO SORTED LISTS
 * ============================================================
 *
 * PROBLEM:
 * Given the heads of two sorted linked lists, merge them into
 * one sorted linked list and return its head.
 *
 * INPUT:
 * list1 = 1 -> 2 -> 4
 * list2 = 1 -> 3 -> 4
 *
 * OUTPUT:
 * 1 -> 1 -> 2 -> 3 -> 4 -> 4
 *
 * EXAMPLE 2:
 * Input:
 * list1 = []
 * list2 = []
 *
 * Output:
 * []
 *
 * EXAMPLE 3:
 * Input:
 * list1 = []
 * list2 = [0]
 *
 * Output:
 * [0]
 *
 * CONSTRAINTS:
 * - The number of nodes in both lists is in the range [0, 50].
 * - -100 <= Node.val <= 100
 * - Both list1 and list2 are sorted in non-decreasing order.
 *
 * ============================================================
 * APPROACH 1: ITERATIVE TWO POINTERS + DUMMY NODE
 * ============================================================
 *
 * IDEA:
 * - Create a dummy node to simplify building the result.
 * - Use two pointers to traverse both input lists.
 * - Compare the current values.
 * - Attach the smaller node to the result.
 * - Move the pointer of the list from which the node was taken.
 * - Once one list ends, attach the remaining nodes of the
 *   other list.
 * - Return dummy.next.
 *
 * ALGORITHM:
 * 1. Create a dummy node.
 * 2. Set current pointer to dummy.
 * 3. Set l1 = list1 and l2 = list2.
 * 4. While both l1 and l2 are not null:
 *      a. If l1.val <= l2.val:
 *             current.next = l1
 *             l1 = l1.next
 *      b. Otherwise:
 *             current.next = l2
 *             l2 = l2.next
 *      c. Move current to current.next.
 * 5. If l1 is not null, attach l1.
 * 6. Otherwise, attach l2.
 * 7. Return dummy.next.
 *
 * PSEUDOCODE:
 *
 * dummy = new Node()
 * current = dummy
 *
 * while list1 != null AND list2 != null:
 *     if list1.value <= list2.value:
 *         current.next = list1
 *         list1 = list1.next
 *     else:
 *         current.next = list2
 *         list2 = list2.next
 *
 *     current = current.next
 *
 * current.next = remaining non-empty list
 *
 * return dummy.next
 *
 * FLOWCHART:
 *
 *       START
 *         |
 *   Create dummy node
 *         |
 *   current = dummy
 *         |
 *  Are both lists non-null?
 *       /       \
 *     YES        NO
 *      |          |
 * Compare values  Attach remaining
 *      |          nodes
 * Choose smaller  |
 * node             |
 *      |           |
 * Attach to result |
 *      |           |
 * Move chosen      |
 * list pointer     |
 *      |           |
 * Move current     |
 *      |           |
 *      +-----------+
 *          |
 *    Return dummy.next
 *          |
 *         END
 *
 * TIME COMPLEXITY:
 * O(n + m)
 * - n = number of nodes in list1.
 * - m = number of nodes in list2.
 * - Every node is visited and attached at most once.
 *
 * AUXILIARY SPACE:
 * O(1)
 * - Only a fixed number of pointers are used.
 * - Existing nodes are reused.
 * - No new nodes are created for the merged values.
 *
 * CODE:
 */

class Solution {
 class ListNode {
     int val;
     ListNode next;
     ListNode(int x) {
         val = x;
         next = null;
     }
 }

    // APPROACH 1: Iterative Two Pointers + Dummy Node
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode l1 = list1;
        ListNode l2 = list2;

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }

            current = current.next;
        }

        // Attach the remaining nodes
        if (l1 != null) {
            current.next = l1;
        } else {
            current.next = l2;
        }

        return dummy.next;
    }


    /*
     * ========================================================
     * APPROACH 2: RECURSIVE APPROACH
     * ========================================================
     *
     * IDEA:
     * - Compare the first nodes of both lists.
     * - The smaller node becomes the first node of the result.
     * - Recursively merge the remaining part of the lists.
     * - Base cases:
     *      If list1 is null, return list2.
     *      If list2 is null, return list1.
     *
     * ALGORITHM:
     * 1. If list1 is null, return list2.
     * 2. If list2 is null, return list1.
     * 3. Compare list1.val and list2.val.
     * 4. If list1.val <= list2.val:
     *      list1.next = mergeTwoLists(list1.next, list2)
     *      return list1.
     * 5. Otherwise:
     *      list2.next = mergeTwoLists(list1, list2.next)
     *      return list2.
     *
     * PSEUDOCODE:
     *
     * merge(list1, list2):
     *     if list1 == null:
     *         return list2
     *
     *     if list2 == null:
     *         return list1
     *
     *     if list1.value <= list2.value:
     *         list1.next = merge(list1.next, list2)
     *         return list1
     *
     *     else:
     *         list2.next = merge(list1, list2.next)
     *         return list2
     *
     * TIME COMPLEXITY:
     * O(n + m)
     * - Each node is processed once.
     *
     * AUXILIARY SPACE:
     * O(n + m)
     * - Recursive calls use the call stack.
     * - In the worst case, the recursion depth is n + m.
     *
     * CODE:
     */

    public ListNode mergeTwoListsRecursive(
            ListNode list1, ListNode list2) {

        if (list1 == null) {
            return list2;
        }

        if (list2 == null) {
            return list1;
        }

        if (list1.val <= list2.val) {
            list1.next = mergeTwoListsRecursive(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoListsRecursive(list1, list2.next);
            return list2;
        }
    }


    /*
     * ========================================================
     * APPROACH 3: COPY INTO A NEW LINKED LIST
     * ========================================================
     *
     * IDEA:
     * - Create a completely new merged list.
     * - Compare the current values of both input lists.
     * - Create a new node containing the smaller value.
     * - Continue until both lists are exhausted.
     *
     * ALGORITHM:
     * 1. Create a dummy node and current pointer.
     * 2. While both lists are non-null:
     *      a. Compare their values.
     *      b. Create a new node containing the smaller value.
     *      c. Move the corresponding input pointer.
     *      d. Move current.
     * 3. Copy all remaining nodes from list1 or list2.
     * 4. Return dummy.next.
     *
     * TIME COMPLEXITY:
     * O(n + m)
     * - Every input node is processed once.
     *
     * AUXILIARY SPACE:
     * O(n + m)
     * - A new node is allocated for every input value.
     *
     * CODE:
     */

    public ListNode mergeTwoListsCopy(
            ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                current.next = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                current.next = new ListNode(list2.val);
                list2 = list2.next;
            }

            current = current.next;
        }

        while (list1 != null) {
            current.next = new ListNode(list1.val);
            current = current.next;
            list1 = list1.next;
        }

        while (list2 != null) {
            current.next = new ListNode(list2.val);
            current = current.next;
            list2 = list2.next;
        }

        return dummy.next;
    }
}


/*
 * ============================================================
 * APPROACH COMPARISON
 * ============================================================
 *
 * Approach             Time          Auxiliary Space
 * ------------------------------------------------------------
 * Iterative + Dummy    O(n + m)      O(1)
 * Recursive            O(n + m)      O(n + m)
 * Copy into new list   O(n + m)      O(n + m)
 *
 * RECOMMENDED:
 * Iterative Two Pointers + Dummy Node.
 *
 * WHY?
 * - Optimal time complexity.
 * - Constant auxiliary space.
 * - Simple pointer management.
 * - Reuses existing nodes.
 *
 * ============================================================
 * EDGE CASES
 * ============================================================
 *
 * 1. Both lists empty:
 *    [] + [] = []
 *
 * 2. First list empty:
 *    [] + [1, 2] = [1, 2]
 *
 * 3. Second list empty:
 *    [1, 2] + [] = [1, 2]
 *
 * 4. One node in each list:
 *    [1] + [2] = [1, 2]
 *
 * 5. Duplicate values:
 *    [1, 2] + [1, 3] = [1, 1, 2, 3]
 *
 * 6. All values in list1 are smaller:
 *    [1, 2, 3] + [4, 5] = [1, 2, 3, 4, 5]
 *
 * 7. All values in list2 are smaller:
 *    [5, 6] + [1, 2, 3] = [1, 2, 3, 5, 6]
 *
 * 8. Negative values:
 *    [-5, -1] + [-3, 0] = [-5, -3, -1, 0]
 *
 * ============================================================
 * COMMON MISTAKES
 * ============================================================
 *
 * 1. Returning current.next:
 *    current moves forward, so it no longer points to the
 *    beginning of the merged list.
 *
 *    Correct: return dummy.next.
 *
 * 2. Forgetting to attach remaining nodes:
 *    The main loop stops when either list becomes null.
 *    The other list may still contain nodes.
 *
 * 3. Moving both input pointers:
 *    Move only the pointer from which the selected node came.
 *
 * 4. Moving current before attaching:
 *    Attach the selected node first, then move current.
 *
 * 5. Creating unnecessary new nodes:
 *    The optimal iterative solution reuses existing nodes.
 *
 * 6. Comparing values instead of node positions:
 *    Compare l1.val and l2.val, but attach the actual node.
 *
 * ============================================================
 * INTERVIEW EXPLANATION
 * ============================================================
 *
 * "I use an iterative two-pointer approach with a dummy node.
 * Both pointers traverse the two sorted linked lists.
 * At every step, I compare their current values and attach
 * the smaller node to the result list.
 *
 * I move only the pointer of the selected list and advance
 * the result pointer.
 *
 * When one list becomes empty, I attach the remaining nodes
 * of the other list directly.
 *
 * Finally, I return dummy.next because dummy is only a
 * placeholder node.
 *
 * The time complexity is O(n + m), and the auxiliary space
 * complexity is O(1), since I reuse the existing nodes."
 *
 * ============================================================
 */
