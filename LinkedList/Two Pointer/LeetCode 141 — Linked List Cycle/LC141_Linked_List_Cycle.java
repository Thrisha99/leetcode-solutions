
/*
============================================================
LEETCODE 141 - LINKED LIST CYCLE
============================================================

PROBLEM:
Given the head of a linked list, determine if the linked
list contains a cycle.

A cycle exists if a node's next pointer points back to
a previously visited node.

Return true if a cycle exists.
Return false otherwise.

------------------------------------------------------------
INPUT AND OUTPUT
------------------------------------------------------------

EXAMPLE 1:

Input:
head = [3, 2, 0, -4]
pos = 1

Linked List:

3 -> 2 -> 0 -> -4
     ^         |
     |_________|

Output: true

Explanation:
The last node points back to the node at index 1.
Therefore, a cycle exists.


EXAMPLE 2:

Input:
head = [1, 2]
pos = -1

Linked List:

1 -> 2 -> null

Output: false

Explanation:
The last node points to null.
Therefore, no cycle exists.


EXAMPLE 3:

Input:
head = [1]
pos = -1

Linked List:

1 -> null

Output: false


------------------------------------------------------------
IMPORTANT NOTE ABOUT INPUT
------------------------------------------------------------

The LeetCode parameter "pos" indicates the index where
the tail connects to an existing node.

It is used to describe the linked list.

The actual function receives only the head pointer.

------------------------------------------------------------
APPROACHES
------------------------------------------------------------

1. Floyd's Cycle Detection (Slow and Fast Pointer)
   Time Complexity  : O(n)
   Space Complexity : O(1)

2. HashSet Approach
   Time Complexity  : O(n)
   Space Complexity : O(n)

3. Visited Marker Approach
   Not recommended for this problem because it requires
   modifying node data or structure.

------------------------------------------------------------
APPROACH 1: FLOYD'S CYCLE DETECTION ALGORITHM
------------------------------------------------------------

ALGORITHM:

1. Initialize slowPointer = head.
2. Initialize fastPointer = head.

3. Traverse while:
   fastPointer != null
   AND
   fastPointer.next != null

4. Move slowPointer one step:
   slowPointer = slowPointer.next

5. Move fastPointer two steps:
   fastPointer = fastPointer.next.next

6. Compare both node references.

7. If both point to the same node:
   Return true.

8. If fastPointer reaches null:
   Return false.

PSEUDOCODE:

slowPointer = head
fastPointer = head

WHILE fastPointer != null AND fastPointer.next != null:

    slowPointer = slowPointer.next

    fastPointer = fastPointer.next.next

    IF slowPointer == fastPointer:

        RETURN true

RETURN false


FLOWCHART:

             START
               |
               v
       slowPointer = head
       fastPointer = head
               |
               v
     Is fastPointer != null
       AND fastPointer.next != null?
               |
          +----+----+
          |         |
         YES        NO
          |         |
          v         v
    Move slow     Return false
    by 1 step
          |
          v
    Move fast
    by 2 steps
          |
          v
    Are both references
       pointing to
       the same node?
          |
      +---+---+
      |       |
     YES      NO
      |       |
      v       |
  Return true |
              |
              +----> Repeat loop


------------------------------------------------------------
JAVA IMPLEMENTATION - APPROACH 1 (OPTIMAL)
------------------------------------------------------------
*/

class Solution {
    class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

    public boolean hasCycle(ListNode head) {

        // Initialize both pointers at the head
        ListNode slowPointer = head;
        ListNode fastPointer = head;

        // Ensure fast pointer can safely move two steps
        while (fastPointer != null && fastPointer.next != null) {

            // Slow pointer moves one step forward
            slowPointer = slowPointer.next;

            // Fast pointer moves two steps forward
            fastPointer = fastPointer.next.next;

            // Compare node references, not node values
            if (slowPointer == fastPointer) {
                return true;
            }
        }

        // Fast pointer reached the end: no cycle
        return false;
    }


    /*
    ========================================================
    APPROACH 2: HASHSET
    ========================================================

    ALGORITHM:

    1. Create an empty HashSet.
    2. Start traversal from head.
    3. Check whether the current node is already present.
    4. If present, a cycle exists. Return true.
    5. Otherwise, add the current node to the HashSet.
    6. Move to the next node.
    7. If traversal reaches null, return false.

    TIME COMPLEXITY  : O(n)
    SPACE COMPLEXITY : O(n)

    WHY IT WORKS:

    Every node is stored when visited.
    If a node is encountered again, a cycle exists.
    */

    public boolean hasCycleHashSet(ListNode head) {

        java.util.Set<ListNode> visitedNodes =
            new java.util.HashSet<>();

        ListNode currentNode = head;

        while (currentNode != null) {

            // Check whether this exact node was visited
            if (visitedNodes.contains(currentNode)) {
                return true;
            }

            // Store the current node reference
            visitedNodes.add(currentNode);

            // Move to the next node
            currentNode = currentNode.next;
        }

        return false;
    }
}


/*
============================================================
COMPLEXITY COMPARISON
============================================================

APPROACH                  TIME       AUXILIARY SPACE

Floyd's Algorithm         O(n)       O(1)

HashSet                   O(n)       O(n)


------------------------------------------------------------
EDGE CASES
------------------------------------------------------------

1. Empty linked list:

   Input  : null
   Output : false

2. Single node without cycle:

   Input  : 1 -> null
   Output : false

3. Two nodes without cycle:

   Input  : 1 -> 2 -> null
   Output : false

4. Single node pointing to itself:

   Input  : 1 -> 1 (same node)
   Output : true

5. Two-node cycle:

   Input  : 1 -> 2 -> 1
   Output : true

6. Cycle starting at head:

   Input  : 1 -> 2 -> 3 -> 1
   Output : true

7. Cycle starting in the middle:

   Input  : 1 -> 2 -> 3 -> 4 -> 2
   Output : true

8. Duplicate values without cycle:

   Input  : 5 -> 5 -> 8 -> null
   Output : false

IMPORTANT:
Duplicate values do not automatically indicate a cycle.
Always compare node references.


------------------------------------------------------------
COMMON MISTAKES
------------------------------------------------------------

1. Comparing node values instead of references.

   Wrong:
   slowPointer.val == fastPointer.val

   Correct:
   slowPointer == fastPointer

2. Forgetting the second null check.

   Wrong:
   while (fastPointer != null)

   Correct:
   while (fastPointer != null &&
          fastPointer.next != null)

3. Moving fast pointer only one step.

   This removes the speed difference needed by Floyd's
   algorithm.

4. Moving slow pointer two steps and fast pointer one step.

   This reverses the intended movement.

5. Returning true when the pointers initially start
   at the same node.

   Both pointers initially point to head.
   The comparison must happen after moving them.

6. Forgetting the final return false.

   When the fast pointer reaches null, no cycle exists.


------------------------------------------------------------
WHY FLOYD'S ALGORITHM IS OPTIMAL
------------------------------------------------------------

1. Every pointer traverses at most a linear number of nodes.
2. Only two pointer variables are required.
3. No additional data structure is needed.
4. The original linked list is not modified.
5. It uses constant auxiliary space.

------------------------------------------------------------
FINAL INTERVIEW EXPLANATION
------------------------------------------------------------

I use Floyd's Cycle Detection Algorithm, also known as
the slow and fast pointer technique.

Both pointers start at the head of the linked list.

The slow pointer moves one node at a time, whereas
the fast pointer moves two nodes at a time.

If a cycle exists, the fast pointer eventually catches
up with the slow pointer, and both references point
to the same node.

If no cycle exists, the fast pointer eventually reaches
null, indicating that the linked list has no cycle.

Time Complexity  : O(n)
Space Complexity : O(1)
============================================================
*/
