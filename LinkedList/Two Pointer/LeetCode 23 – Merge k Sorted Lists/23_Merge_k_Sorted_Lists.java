
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

/*
 * ============================================================
 * LEETCODE 23 - MERGE K SORTED LISTS
 * ============================================================
 *<h>https://chatgpt.com/c/6b3211b4-75d8-83e8-8753-c6b50747b3df</h>
 * PROBLEM:
 * Given an array of k sorted linked lists, merge them into
 * one sorted linked list and return its head.
 *
 * INPUT:
 * lists = [
 *     1 -> 4 -> 5,
 *     1 -> 3 -> 4,
 *     2 -> 6
 * ]
 *
 * OUTPUT:
 * 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6
 *
 * VARIABLES:
 * k = number of linked lists
 * N = total number of nodes
 *
 * ============================================================
 * APPROACH 1: SEQUENTIAL MERGING
 * ============================================================
 *
 * IDEA:
 * Merge the first two lists, then merge the result with the
 * third list, and continue until all lists are merged.
 *
 * ALGORITHM:
 * 1. Check whether the array is null or empty.
 * 2. Store the first list in result.
 * 3. Merge result with every subsequent list.
 * 4. Return result.
 *
 * PSEUDOCODE:
 * result = lists[0]
 *
 * for i = 1 to k-1:
 *     result = mergeTwoLists(result, lists[i])
 *
 * return result
 *
 * TIME: O(N * k) upper bound
 * SPACE: O(1) auxiliary space
 *
 * ============================================================
 * APPROACH 2: DIVIDE AND CONQUER
 * ============================================================
 *
 * IDEA:
 * Divide the array of linked lists into two halves.
 * Recursively merge both halves.
 * Merge the two resulting sorted lists.
 *
 * ALGORITHM:
 * 1. Check whether lists is null or empty.
 * 2. Call mergeHelper(lists, 0, k-1).
 * 3. If start == end, return that list.
 * 4. Find the middle index.
 * 5. Recursively merge the left half.
 * 6. Recursively merge the right half.
 * 7. Merge both results.
 *
 * PSEUDOCODE:
 *
 * mergeHelper(start, end):
 *
 *     if start == end:
 *         return lists[start]
 *
 *     mid = start + (end-start)/2
 *
 *     left = mergeHelper(start, mid)
 *     right = mergeHelper(mid+1, end)
 *
 *     return mergeTwoLists(left, right)
 *
 * TIME: O(N log k)
 * SPACE: O(log k) recursion stack
 *
 * ============================================================
 * APPROACH 3: MIN HEAP / PRIORITY QUEUE
 * ============================================================
 *
 * IDEA:
 * Keep the first available node from every non-empty list
 * in a min heap.
 *
 * ALGORITHM:
 * 1. Insert the first node of each non-empty list.
 * 2. Remove the smallest node.
 * 3. Attach it to the result.
 * 4. Insert its next node, if available.
 * 5. Repeat until the heap is empty.
 *
 * TIME: O(N log k)
 * SPACE: O(k)
 *
 * ============================================================
 * APPROACH 4: ARRAY + SORTING
 * ============================================================
 *
 * IDEA:
 * Store every node value in an ArrayList.
 * Sort the values and create a new linked list.
 *
 * ALGORITHM:
 * 1. Traverse every linked list.
 * 2. Store all values in an ArrayList.
 * 3. Sort the ArrayList.
 * 4. Create a new linked list using sorted values.
 *
 * TIME: O(N log N)
 * SPACE: O(N)
 *
 * ============================================================
 * EDGE CASES
 * ============================================================
 *
 * 1. lists = null       -> null
 * 2. lists = []         -> null
 * 3. lists = [[]]       -> null
 * 4. One non-empty list -> return that list
 * 5. Multiple empty lists -> null
 * 6. Duplicate values
 * 7. Negative values
 * 8. Unequal list lengths
 *
 * ============================================================
 * APPROACH COMPARISON
 * ============================================================
 *
 * Sequential merging : O(N*k)     O(1)
 * Divide and conquer : O(N log k) O(log k)
 * Min heap           : O(N log k) O(k)
 * Array + sorting    : O(N log N) O(N)
 *
 * RECOMMENDED:
 * Divide and Conquer or Min Heap.
 *
 * ============================================================
 */


// ============================================================
// APPROACH 1: SEQUENTIAL MERGING
// ============================================================

class SequentialSolution {

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        ListNode result = lists[0];

        for (int i = 1; i < lists.length; i++) {
            result = mergeTwoLists(result, lists[i]);
        }

        return result;
    }

    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }

            curr = curr.next;
        }

        curr.next = (l1 != null) ? l1 : l2;

        return dummy.next;
    }
}


// ============================================================
// APPROACH 2: DIVIDE AND CONQUER
// YOUR APPROACH - RECOMMENDED
// ============================================================

class Solution {

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        return mergeHelper(lists, 0, lists.length - 1);
    }

    private ListNode mergeHelper(
            ListNode[] lists, int start, int end) {

        // Base condition
        if (start == end) {
            return lists[start];
        }

        // Divide the array into two halves
        int mid = start + (end - start) / 2;

        // Merge left half
        ListNode left = mergeHelper(lists, start, mid);

        // Merge right half
        ListNode right = mergeHelper(lists, mid + 1, end);

        // Combine both sorted lists
        return mergeTwoLists(left, right);
    }

    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }

            curr = curr.next;
        }

        // Attach the remaining nodes
        curr.next = (l1 != null) ? l1 : l2;

        return dummy.next;
    }
}


// ============================================================
// APPROACH 3: MIN HEAP / PRIORITY QUEUE
// ============================================================

class HeapSolution {

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        PriorityQueue<ListNode> minHeap =
                new PriorityQueue<>(
                        (a, b) -> Integer.compare(a.val, b.val)
                );

        // Insert the first node of each non-empty list
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.offer(node);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (!minHeap.isEmpty()) {

            ListNode smallest = minHeap.poll();

            // Insert the next node from the same list
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }

            curr.next = smallest;
            curr = curr.next;
        }

        curr.next = null;

        return dummy.next;
    }
}


// ============================================================
// APPROACH 4: ARRAY + SORTING
// ============================================================

class BruteForceSolution {

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        ArrayList<Integer> values = new ArrayList<>();

        // Collect all values
        for (ListNode node : lists) {

            while (node != null) {
                values.add(node.val);
                node = node.next;
            }
        }

        // Sort all values
        Collections.sort(values);

        // Build a new linked list
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        for (int value : values) {

            curr.next = new ListNode(value);
            curr = curr.next;
        }

        return dummy.next;
    }
}


// ============================================================
// LIST NODE DEFINITION
// ============================================================
//
// This definition is needed to compile the file independently
// in a normal Java IDE.
//
// IMPORTANT:
// When submitting to LeetCode, REMOVE this definition because
// LeetCode already provides ListNode.
//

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

// Comparison of all approaches
// Approach	                        Time complexity	       Auxiliary space
// Sequential merging	                 (O(Nk)\)	               O(1)\)
// Divide and conquer	                (O(N\log k)	           (O(\log k)\)
// Min Heap/PriorityQueue	             (O(N\log k)	           \(O(k)\)
// Array + sorting(brute force)	          (O(N\log N)	                   \(O(N)\)