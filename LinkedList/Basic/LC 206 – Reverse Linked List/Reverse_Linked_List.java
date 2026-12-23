
/*
============================================================
LEETCODE 206 - REVERSE LINKED LIST
============================================================

PROBLEM:
Given the head of a singly linked list, reverse the list
and return the new head.

------------------------------------------------------------
INPUT:
------------------------------------------------------------
head = [1, 2, 3, 4, 5]

Linked List:
1 -> 2 -> 3 -> 4 -> 5 -> null

------------------------------------------------------------
OUTPUT:
------------------------------------------------------------
[5, 4, 3, 2, 1]

Reversed Linked List:
5 -> 4 -> 3 -> 2 -> 1 -> null

------------------------------------------------------------
APPROACHES:
------------------------------------------------------------

1. Iterative Approach (Three Pointers)
   Time Complexity  : O(n)
   Space Complexity : O(1)

2. Recursive Approach
   Time Complexity  : O(n)
   Space Complexity : O(n)

3. Stack Approach
   Time Complexity  : O(n)
   Space Complexity : O(n)

------------------------------------------------------------
APPROACH 1: ITERATIVE (OPTIMAL)
------------------------------------------------------------

ALGORITHM:

1. Initialize previousNode = null.
2. Initialize currentNode = head.
3. Repeat while currentNode is not null:

   a. Store currentNode.next in nextNode.
   b. Reverse the currentNode.next pointer
      by assigning previousNode to it.
   c. Move previousNode to currentNode.
   d. Move currentNode to nextNode.

4. Return previousNode as the new head.

PSEUDOCODE:

previousNode = null
currentNode = head

WHILE currentNode != null:

    nextNode = currentNode.next

    currentNode.next = previousNode

    previousNode = currentNode

    currentNode = nextNode

RETURN previousNode

FLOWCHART:

START
  |
  v
previousNode = null
currentNode = head
  |
  v
Is currentNode != null?
  |
  +---- NO ----> Return previousNode
  |
 YES
  |
  v
nextNode = currentNode.next
  |
  v
currentNode.next = previousNode
  |
  v
previousNode = currentNode
  |
  v
currentNode = nextNode
  |
  +----------> Repeat condition

------------------------------------------------------------
JAVA IMPLEMENTATION - ITERATIVE
------------------------------------------------------------
*/

class Solution {
    // Definition for singly-linked list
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

    public ListNode reverseList(ListNode head) {

        // Previous node initially points to null
        ListNode previousNode = null;

        // Current node starts from the head
        ListNode currentNode = head;

        // Traverse the entire linked list
        while (currentNode != null) {

            // Store the next node before reversing the link
            ListNode nextNode = currentNode.next;

            // Reverse the current node's pointer
            currentNode.next = previousNode;

            // Move previousNode one step forward
            previousNode = currentNode;

            // Move currentNode one step forward
            currentNode = nextNode;
        }

        // Previous node becomes the new head
        return previousNode;
    }


    /*
    ========================================================
    APPROACH 2: RECURSIVE
    ========================================================

    ALGORITHM:

    1. If head is null or only one node exists,
       return head.

    2. Recursively reverse the remaining linked list.

    3. Connect the current node's next node back to
       the current node.

    4. Disconnect the old forward link.

    5. Return the new head.

    TIME COMPLEXITY  : O(n)
    SPACE COMPLEXITY : O(n) - Recursive call stack
    */

    public ListNode reverseListRecursive(ListNode head) {

        // Base condition
        if (head == null || head.next == null) {
            return head;
        }

        // Reverse the remaining linked list
        ListNode newHead = reverseListRecursive(head.next);

        // Reverse the connection
        head.next.next = head;

        // Remove the old forward connection
        head.next = null;

        return newHead;
    }


    /*
    ========================================================
    APPROACH 3: STACK
    ========================================================

    ALGORITHM:

    1. Push all nodes into a stack.
    2. Pop the first node and make it the new head.
    3. Connect each subsequent popped node to the previous one.
    4. Set the final node's next pointer to null.
    5. Return the new head.

    TIME COMPLEXITY  : O(n)
    SPACE COMPLEXITY : O(n)
    */

    public ListNode reverseListStack(ListNode head) {

        if (head == null) {
            return null;
        }

        java.util.Deque<ListNode> stack =
            new java.util.ArrayDeque<>();

        ListNode currentNode = head;

        // Push every node into the stack
        while (currentNode != null) {
            stack.push(currentNode);
            currentNode = currentNode.next;
        }

        // First popped node becomes the new head
        ListNode newHead = stack.pop();

        ListNode previousNode = newHead;

        // Connect the remaining nodes in reverse order
        while (!stack.isEmpty()) {

            ListNode current = stack.pop();

            previousNode.next = current;

            previousNode = current;
        }

        // Terminate the reversed linked list
        previousNode.next = null;

        return newHead;
    }
}


/*
============================================================
COMPLEXITY COMPARISON
============================================================

APPROACH             TIME       AUXILIARY SPACE

Iterative            O(n)       O(1)
Recursive            O(n)       O(n)
Stack                O(n)       O(n)

n = Number of nodes in the linked list.

WHY ITERATIVE IS OPTIMAL:

1. Every node is visited exactly once.
2. Only three pointer variables are required.
3. No additional data structure is required.
4. No recursive function calls are created.
5. Reverses the original linked list in-place.

------------------------------------------------------------
EDGE CASES
------------------------------------------------------------

1. Empty linked list:
   Input  : null
   Output : null

2. Single node:
   Input  : 1 -> null
   Output : 1 -> null

3. Two nodes:
   Input  : 1 -> 2 -> null
   Output : 2 -> 1 -> null

4. Multiple nodes:
   Input  : 1 -> 2 -> 3 -> 4 -> 5 -> null
   Output : 5 -> 4 -> 3 -> 2 -> 1 -> null

5. Duplicate values:
   Input  : 1 -> 1 -> 2 -> 2 -> null
   Output : 2 -> 2 -> 1 -> 1 -> null

6. Negative values:
   Input  : -1 -> -2 -> -3 -> null
   Output : -3 -> -2 -> -1 -> null

------------------------------------------------------------
COMMON MISTAKES
------------------------------------------------------------

1. Updating currentNode.next before storing its next node.
   Result: Remaining nodes become inaccessible.

2. Forgetting to move previousNode.
   Result: Incorrect pointer connections.

3. Forgetting to move currentNode.
   Result: Infinite loop.

4. Returning currentNode instead of previousNode.
   Result: Returns null after the loop.

5. Not initializing previousNode to null.
   Result: Incorrect connection at the original head.

------------------------------------------------------------
FINAL INTERVIEW EXPLANATION
------------------------------------------------------------

I use three pointers: previousNode, currentNode and
nextNode.

First, I store the next node so that I do not lose
the remaining linked list.

Then I reverse the current node's link to point to
the previous node.

After that, I move both previousNode and currentNode
one step forward.

I repeat this process until currentNode becomes null.

Finally, previousNode points to the new head of
the reversed linked list.

Time Complexity  : O(n)
Space Complexity : O(1)
============================================================
*/
