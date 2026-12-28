
import java.util.HashSet;
import java.util.Set;

/*
 * LEETCODE 160: INTERSECTION OF TWO LINKED LISTS
 *
 * PROBLEM:
 * Given the heads of two singly linked lists, return the node
 * at which the two lists intersect.
 *
 * If the two linked lists do not intersect, return null.
 *
 * IMPORTANT:
 * Intersection means the exact same node object in memory.
 * Equal node values do NOT mean the lists intersect.
 *
 * ------------------------------------------------------------
 * INPUT FORMAT:
 *
 * headA = [4, 1, 8, 4, 5]
 * headB = [5, 6, 1, 8, 4, 5]
 * skipA = 2
 * skipB = 3
 *
 * Here, skipA and skipB indicate the number of nodes before
 * the shared intersection node.
 *
 * OUTPUT:
 * Intersected at node with value 8.
 *
 * ------------------------------------------------------------
 * EXAMPLE 1:
 *
 * List A: 4 -> 1 --\
 *                   8 -> 4 -> 5
 * List B:     5 -> 6 -> 1 --/
 *
 * Output: Intersected at node with value 8.
 *
 * EXAMPLE 2:
 *
 * List A: 2 -> 6 -> 4
 * List B: 1 -> 5
 *
 * Output: null
 *
 * EXAMPLE 3:
 *
 * List A: 1 -> 2 -> 3
 * List B: 1 -> 2 -> 3
 *
 * Output: Node with value 1 (same starting node).
 *
 * ------------------------------------------------------------
 * CONSTRAINTS:
 *
 * 1. The number of nodes in both lists is in [0, 3000].
 * 2. -10^5 <= Node.val <= 10^5
 * 3. There are no cycles in either linked list.
 * 4. The two lists may or may not intersect.
 * 5. The intersection is based on node identity, not value.
 *
 * ------------------------------------------------------------
 * EDGE CASES:
 *
 * 1. Either list is null.
 * 2. Both lists are null.
 * 3. No intersection exists.
 * 4. Both lists have the same head.
 * 5. Intersection occurs at the first node of one list.
 * 6. Intersection occurs at the last node of one list.
 * 7. Lists have different lengths.
 * 8. Lists have equal lengths.
 * 9. Lists contain duplicate values but no shared nodes.
 *
 * NOTE:
 * This file contains a custom ListNode class for standalone
 * Java compilation. Remove it when submitting to LeetCode.
 */


// ============================================================
// APPROACH 1: BRUTE FORCE
// ============================================================

class BruteForceSolution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode l1 = headA;

        while (l1 != null) {

            ListNode l2 = headB;

            while (l2 != null) {

                // Compare node references, not node values
                if (l1 == l2) {
                    return l1;
                }

                l2 = l2.next;
            }

            l1 = l1.next;
        }

        return null;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Start traversing List A.
 * 2. For each node in List A:
 *      a. Start traversing List B from its head.
 *      b. Compare the current node of A with every node of B.
 *      c. If both references are equal, return that node.
 * 3. If no matching node is found, return null.
 *
 * PSEUDOCODE:
 *
 * for each nodeA in List A:
 *     for each nodeB in List B:
 *         if nodeA == nodeB:
 *             return nodeA
 *
 * return null
 *
 * TIME COMPLEXITY:
 * O(m * n)
 *
 * Each of the m nodes in List A may be compared with all n
 * nodes in List B.
 *
 * AUXILIARY SPACE:
 * O(1)
 *
 * Only two pointers are used.
 */


// ============================================================
// APPROACH 2: HASHSET
// ============================================================

class HashSetSolution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        Set<ListNode> set = new HashSet<>();

        ListNode l1 = headA;

        // Store all node references from List A
        while (l1 != null) {

            set.add(l1);

            l1 = l1.next;
        }

        ListNode l2 = headB;

        // Search for the first shared node in List B
        while (l2 != null) {

            if (set.contains(l2)) {
                return l2;
            }

            l2 = l2.next;
        }

        return null;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Create a HashSet of ListNode references.
 * 2. Traverse List A and insert every node into the set.
 * 3. Traverse List B.
 * 4. Check whether the current node exists in the set.
 * 5. If found, return that node.
 * 6. If the traversal finishes without a match, return null.
 *
 * PSEUDOCODE:
 *
 * create an empty HashSet
 *
 * for each node in List A:
 *     add node to HashSet
 *
 * for each node in List B:
 *     if HashSet contains node:
 *         return node
 *
 * return null
 *
 * TIME COMPLEXITY:
 * O(m + n) average case
 *
 * Inserting m nodes and searching n nodes take O(m + n)
 * expected time because HashSet operations are O(1) on average.
 *
 * AUXILIARY SPACE:
 * O(m)
 *
 * The HashSet stores all m nodes of List A.
 */


// ============================================================
// APPROACH 3: TWO POINTERS - SWITCHING HEADS (OPTIMAL)
// ============================================================

public class Solution {

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        ListNode l1 = headA;
        ListNode l2 = headB;

        while (l1 != l2) {

            l1 = (l1 == null) ? headB : l1.next;

            l2 = (l2 == null) ? headA : l2.next;
        }

        return l1;
    }
}

/*
 * ALGORITHM:
 *
 * 1. Initialize l1 at headA and l2 at headB.
 * 2. Move both pointers one node at a time.
 * 3. When l1 reaches null, redirect it to headB.
 * 4. When l2 reaches null, redirect it to headA.
 * 5. Continue until l1 and l2 point to the same node.
 * 6. Return the meeting node.
 *
 * If an intersection exists:
 *     Both pointers eventually meet at the intersection node.
 *
 * If no intersection exists:
 *     Both pointers eventually become null.
 *
 * PSEUDOCODE:
 *
 * l1 = headA
 * l2 = headB
 *
 * while l1 != l2:
 *     if l1 == null:
 *         l1 = headB
 *     else:
 *         l1 = l1.next
 *
 *     if l2 == null:
 *         l2 = headA
 *     else:
 *         l2 = l2.next
 *
 * return l1
 *
 * TIME COMPLEXITY:
 * O(m + n)
 *
 * Each pointer traverses at most the combined lengths of
 * both lists. More precisely, each makes at most two passes.
 *
 * AUXILIARY SPACE:
 * O(1)
 *
 * Only two pointers are used. No extra data structure is needed.
 */


// ============================================================
// CUSTOM LISTNODE CLASS FOR STANDALONE JAVA COMPILATION
// ============================================================

class ListNode {

    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
}
