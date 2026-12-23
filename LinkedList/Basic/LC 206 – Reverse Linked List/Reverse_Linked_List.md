
# LC 206 — Reverse Linked List

**LeetCode:** 206  
**Difficulty:** Easy  
**Topic:** Linked List  
**Pattern:** Three Pointer Technique  
**Approach:** Iterative  
**Time Complexity:** O(n)  
**Space Complexity:** O(1)

---

# 1. Problem Statement

Given the head of a singly linked list, reverse the
linked list and return the new head.

### Example

Input:

1 -> 2 -> 3 -> 4 -> 5 -> null

Output:

5 -> 4 -> 3 -> 2 -> 1 -> null

The task is to reverse the direction of every link
without creating a new linked list.

---

# 2. Important Logic of the Problem

The main objective is to reverse the direction of
the `next` pointer of every node.

Original:

null <- 1    2 -> 3 -> 4 -> 5 -> null

After reversal:

null <- 1 <- 2 <- 3 <- 4 <- 5

Final linked list:

5 -> 4 -> 3 -> 2 -> 1 -> null

We use THREE POINTERS:

| Pointer | Purpose |
|---|---|
| previousNode | Stores the previously reversed node |
| currentNode | Points to the node currently being reversed |
| nextNode | Temporarily stores the next node |

### Most Important Concept

Before changing the current node's next pointer,
save the next node.

Otherwise, the remaining linked list will be lost.

### Four Operations in Every Iteration

1. SAVE the next node.
2. REVERSE the current node's link.
3. MOVE the previous pointer.
4. MOVE the current pointer.

Remember:

SAVE -> REVERSE -> MOVE PREVIOUS -> MOVE CURRENT

---

# 3. Pointer Initialization

Original linked list:

1 -> 2 -> 3 -> 4 -> null

Initially:

previousNode = null

currentNode = head (1)

nextNode = not assigned yet

### Visual Representation

```text
previousNode
     |
     v
    null

currentNode
     |
     v
    [1] -> [2] -> [3] -> [4] -> null
```

At this point:

- No links have been reversed.
- currentNode is at the first node.
- previousNode is null.

---

# 4. Detailed Dry Run — Example 1

## Input

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

Expected Output:

```text
5 -> 4 -> 3 -> 2 -> 1 -> null
```

### Initial State

```text
previousNode = null
currentNode  = 1
nextNode     = null (not assigned yet)
```

```text
PREVIOUS

  null


CURRENT
   |
   v
  [1] -> [2] -> [3] -> [4] -> [5] -> null
```

## ITERATION 1

### Step 1: Save the next node

```java
nextNode = currentNode.next;
```

nextNode now points to node 2.

```text
previousNode = null

currentNode
     |
     v
    [1] -> [2] -> [3] -> [4] -> [5] -> null
             ^
             |
          nextNode
```

### Step 2: Reverse the current link

```java
currentNode.next = previousNode;
```

Node 1 now points to null.

```text
[1] -> null

[2] -> [3] -> [4] -> [5] -> null
 ^
 |
nextNode
```

### Step 3: Move previousNode

```java
previousNode = currentNode;
```

previousNode now points to node 1.

### Step 4: Move currentNode

```java
currentNode = nextNode;
```

currentNode now points to node 2.

### End of Iteration 1

```text
REVERSED PART:

previousNode
     |
     v
    [1] -> null


REMAINING PART:

currentNode
     |
     v
    [2] -> [3] -> [4] -> [5] -> null
```

Pointer positions:

```text
previousNode = 1
currentNode  = 2
nextNode     = 2
```

---

## ITERATION 2

### Step 1: Save the next node

```java
nextNode = currentNode.next;
```

nextNode moves to node 3.

### Step 2: Reverse the current link

```java
currentNode.next = previousNode;
```

Node 2 now points to node 1.

```text
[2] -> [1] -> null

[3] -> [4] -> [5] -> null
 ^
 |
nextNode
```

### Step 3: Move previousNode

```java
previousNode = currentNode;
```

previousNode moves to node 2.

### Step 4: Move currentNode

```java
currentNode = nextNode;
```

currentNode moves to node 3.

### End of Iteration 2

```text
REVERSED PART:

previousNode
     |
     v
    [2] -> [1] -> null


REMAINING PART:

currentNode
     |
     v
    [3] -> [4] -> [5] -> null
```

Pointer positions:

```text
previousNode = 2
currentNode  = 3
nextNode     = 3
```

---

## ITERATION 3

### Step 1: Save the next node

nextNode = 4

### Step 2: Reverse the current link

Node 3 now points to node 2.

### Step 3: Move previousNode

previousNode = 3

### Step 4: Move currentNode

currentNode = 4

### End of Iteration 3

```text
REVERSED PART:

previousNode
     |
     v
    [3] -> [2] -> [1] -> null


REMAINING PART:

currentNode
     |
     v
    [4] -> [5] -> null
```

Pointer positions:

```text
previousNode = 3
currentNode  = 4
nextNode     = 5
```

---

## ITERATION 4

### Step 1: Save the next node

nextNode = 5

### Step 2: Reverse the current link

Node 4 now points to node 3.

### Step 3: Move previousNode

previousNode = 4

### Step 4: Move currentNode

currentNode = 5

### End of Iteration 4

```text
REVERSED PART:

previousNode
     |
     v
    [4] -> [3] -> [2] -> [1] -> null


REMAINING PART:

currentNode
     |
     v
    [5] -> null
```

Pointer positions:

```text
previousNode = 4
currentNode  = 5
nextNode     = null
```

---

## ITERATION 5

### Step 1: Save the next node

nextNode = null

### Step 2: Reverse the current link

Node 5 now points to node 4.

```text
[5] -> [4] -> [3] -> [2] -> [1] -> null
```

### Step 3: Move previousNode

previousNode = 5

### Step 4: Move currentNode

currentNode = null

### End of Iteration 5

```text
previousNode
     |
     v
    [5] -> [4] -> [3] -> [2] -> [1] -> null


currentNode = null
```

The loop condition is now false.

```java
while (currentNode != null)
```

Because currentNode is null, the loop terminates.

### Final Return

```java
return previousNode;
```

Final linked list:

```text
HEAD
 |
 v
[5] -> [4] -> [3] -> [2] -> [1] -> null
```

---

# 5. Complete Pointer Movement Table

For Example 1:

Input:

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

| Iteration | previousNode | currentNode | nextNode |
|---|---:|---:|---:|
| Initial | null | 1 | - |
| 1 | 1 | 2 | 2 |
| 2 | 2 | 3 | 3 |
| 3 | 3 | 4 | 4 |
| 4 | 4 | 5 | 5 |
| 5 | 5 | null | null |

### Linked List After Each Iteration

| Stage | Reversed portion | Remaining portion |
|---|---|---|
| Initial | null | 1 -> 2 -> 3 -> 4 -> 5 |
| 1 | 1 | 2 -> 3 -> 4 -> 5 |
| 2 | 2 -> 1 | 3 -> 4 -> 5 |
| 3 | 3 -> 2 -> 1 | 4 -> 5 |
| 4 | 4 -> 3 -> 2 -> 1 | 5 |
| 5 | 5 -> 4 -> 3 -> 2 -> 1 | null |

---

# 6. Detailed Dry Run — Example 2

## Input: Two Nodes

```text
10 -> 20 -> null
```

Expected Output:

```text
20 -> 10 -> null
```

This example helps understand how the algorithm
works with the smallest non-trivial linked list.

### Initial State

```text
previousNode = null
currentNode = 10
```

```text
null

currentNode
     |
     v
   [10] -> [20] -> null
```

## ITERATION 1

### Step 1: Save next node

nextNode = 20

### Step 2: Reverse the link

10.next = null

```text
[10] -> null

[20] -> null
 ^
 |
nextNode
```

### Step 3: Move previousNode

previousNode = 10

### Step 4: Move currentNode

currentNode = 20

End state:

```text
previousNode
     |
     v
   [10] -> null


currentNode
     |
     v
   [20] -> null
```

## ITERATION 2

### Step 1: Save next node

nextNode = null

### Step 2: Reverse the link

20.next = 10

```text
[20] -> [10] -> null
```

### Step 3: Move previousNode

previousNode = 20

### Step 4: Move currentNode

currentNode = null

End state:

```text
previousNode
     |
     v
   [20] -> [10] -> null

currentNode = null
```

### Final Output

```text
20 -> 10 -> null
```

### Pointer Movement Summary

| Iteration | previousNode | currentNode | nextNode |
|---|---:|---:|---:|
| Initial | null | 10 | - |
| 1 | 10 | 20 | 20 |
| 2 | 20 | null | null |

Important observation:

The algorithm also works when there are only
two nodes. No separate condition is required.

---

# 7. Detailed Dry Run — Example 3

## Input: Duplicate Values

```text
5 -> 5 -> 8 -> 12 -> null
```

Expected Output:

```text
12 -> 8 -> 5 -> 5 -> null
```

This example demonstrates that the algorithm
reverses NODE CONNECTIONS, not the actual values.

### Initial State

```text
previousNode = null
currentNode = first node (5)
```

```text
currentNode
     |
     v
   [5] -> [5] -> [8] -> [12] -> null
```

Notice that both first and second nodes contain
the same value, but they are different nodes.

## ITERATION 1

nextNode = second node (5)

Reverse:

First 5 -> null

Move pointers:

previousNode = first 5

currentNode = second 5

```text
REVERSED:

[5] -> null


REMAINING:

[5] -> [8] -> [12] -> null
 ^
 |
currentNode
```

## ITERATION 2

nextNode = 8

Reverse:

Second 5 -> first 5

Move pointers:

previousNode = second 5

currentNode = 8

```text
REVERSED:

[5] -> [5] -> null


REMAINING:

[8] -> [12] -> null
 ^
 |
currentNode
```

## ITERATION 3

nextNode = 12

Reverse:

8 -> second 5

Move pointers:

previousNode = 8

currentNode = 12

```text
REVERSED:

[8] -> [5] -> [5] -> null


REMAINING:

[12] -> null
 ^
 |
currentNode
```

## ITERATION 4

nextNode = null

Reverse:

12 -> 8

Move pointers:

previousNode = 12

currentNode = null

```text
previousNode
     |
     v
   [12] -> [8] -> [5] -> [5] -> null


currentNode = null
```

### Final Output

```text
12 -> 8 -> 5 -> 5 -> null
```

### Pointer Movement Summary

| Iteration | previousNode | currentNode | nextNode |
|---|---|---|---|
| Initial | null | First 5 | - |
| 1 | First 5 | Second 5 | Second 5 |
| 2 | Second 5 | 8 | 8 |
| 3 | 8 | 12 | 12 |
| 4 | 12 | null | null |

Important observation:

Even though the values are duplicated, every node
is individually processed and its pointer is reversed.

---

# 8. Overall Algorithm Visualization

```text
ORIGINAL LINKED LIST

1 -> 2 -> 3 -> 4 -> 5 -> null

             |
             v

ITERATION 1

1 -> null

2 -> 3 -> 4 -> 5 -> null

             |
             v

ITERATION 2

2 -> 1 -> null

3 -> 4 -> 5 -> null

             |
             v

ITERATION 3

3 -> 2 -> 1 -> null

4 -> 5 -> null

             |
             v

ITERATION 4

4 -> 3 -> 2 -> 1 -> null

5 -> null

             |
             v

ITERATION 5

5 -> 4 -> 3 -> 2 -> 1 -> null

             |
             v

FINAL ANSWER
```

---

# 9. Edge Cases

| Input | Expected Output |
|---|---|
| null | null |
| 1 -> null | 1 -> null |
| 1 -> 2 | 2 -> 1 |
| 1 -> 2 -> 3 | 3 -> 2 -> 1 |
| 1 -> 1 -> 2 | 2 -> 1 -> 1 |
| -1 -> -2 -> -3 | -3 -> -2 -> -1 |

### Important Edge Case Observations

1. Empty list:
   The loop never executes. Return null.

2. Single node:
   The node's next pointer is already null.
   Return the same node.

3. Two nodes:
   Only two iterations are needed.

4. Duplicate values:
   Reverse connections, not values.

5. Negative values:
   Values do not affect pointer reversal.

---

# 10. Complexity Analysis

### Time Complexity: O(n)

- Every node is visited exactly once.
- Each iteration performs a constant number of operations.
- For n nodes, the loop executes n times.

Therefore:

Time = O(n)

### Auxiliary Space Complexity: O(1)

- Only three pointer variables are used.
- No additional linked list is created.
- No array, stack or recursion is required.

Therefore:

Space = O(1)

---

# 11. Important Interview Points

1. The original head does not remain the head.
2. The last node becomes the new head.
3. Always save nextNode before changing currentNode.next.
4. previousNode initially points to null.
5. currentNode initially points to head.
6. The loop terminates when currentNode becomes null.
7. Return previousNode, not currentNode.
8. The original linked list is reversed in-place.

### One-Line Logic to Remember

Save the next node, reverse the current connection,
move the previous pointer forward, and move the
current pointer forward until the list ends.

---

# 12. Revision Checklist

- [ ] Understand why three pointers are needed.
- [ ] Understand why nextNode must be stored first.
- [ ] Trace the first iteration independently.
- [ ] Trace all iterations without looking at notes.
- [ ] Explain why previousNode becomes the new head.
- [ ] Handle empty and single-node linked lists.
- [ ] Write the iterative solution independently.
- [ ] Explain O(n) time and O(1) space.

