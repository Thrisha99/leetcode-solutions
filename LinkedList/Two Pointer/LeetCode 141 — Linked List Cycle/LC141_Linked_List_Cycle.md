
# LC 141 — Linked List Cycle

**LeetCode:** 141  
**Difficulty:** Easy  
**Topic:** Linked List  
**Pattern:** Fast and Slow Pointers  
**Algorithm:** Floyd's Cycle Detection Algorithm  
**Optimal Time Complexity:** O(n)  
**Optimal Space Complexity:** O(1)

---

# 1. Problem Statement

Given the head of a singly linked list, determine
whether the linked list contains a cycle.

A cycle exists when a node's next pointer connects
to a node that has already appeared in the linked list.

Return:

- `true` if a cycle exists.
- `false` if no cycle exists.

## Example 1

Input:

```text
3 -> 2 -> 0 -> -4
     ^         |
     |_________|
```

Output:

```text
true
```

Explanation:

The last node points back to the node containing 2.
Therefore, a cycle exists.

## Example 2

Input:

```text
1 -> 2 -> null
```

Output:

```text
false
```

Explanation:

The linked list reaches null.
Therefore, no cycle exists.

---

# 2. Important Logic of the Problem

The main objective is to determine whether a linked
list eventually reaches null or loops back to an
already existing node.

We use TWO POINTERS:

| Pointer | Movement |
|---|---|
| slowPointer | Moves 1 node at a time |
| fastPointer | Moves 2 nodes at a time |

Both pointers initially start at the head.

## Two Possible Situations

### Situation 1: Cycle Exists

```text
1 -> 2 -> 3 -> 4 -> 5
          ^         |
          |_________|
```

Both pointers continue moving.

The fast pointer eventually catches up with the
slow pointer because both are moving inside the cycle.

When they point to the exact same node:

```java
slowPointer == fastPointer
```

A cycle is detected.

### Situation 2: No Cycle

```text
1 -> 2 -> 3 -> 4 -> null
```

The fast pointer eventually reaches null.

This indicates that no cycle exists.

---

# 3. Important Conditions

## Loop Condition

```java
while (fastPointer != null && fastPointer.next != null)
```

Both conditions are important.

| Condition | Purpose |
|---|---|
| fastPointer != null | Ensures the fast pointer exists |
| fastPointer.next != null | Ensures the fast pointer can move another step |

Java uses short-circuit evaluation for `&&`.

If the first condition is false, the second condition
is not evaluated.

This prevents NullPointerException.

## Pointer Movement

```java
slowPointer = slowPointer.next;

fastPointer = fastPointer.next.next;
```

Slow moves one step.

Fast moves two steps.

## Cycle Detection

```java
if (slowPointer == fastPointer) {
    return true;
}
```

IMPORTANT:

We compare node references, not node values.

`slowPointer == fastPointer` checks whether both
references point to the exact same node.

`slowPointer.val == fastPointer.val` checks only
whether their values are equal.

Two different nodes can contain the same value.

---

# 4. Pointer Initialization

Consider:

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

Initially:

```java
slowPointer = head;
fastPointer = head;
```

Both pointers start at node 1.

```text
       slowPointer
            |
            v
       fastPointer
            |
            v
HEAD -> [1] -> [2] -> [3] -> [4] -> [5] -> null
```

At this point:

| Pointer | Position |
|---|---|
| slowPointer | Node 1 |
| fastPointer | Node 1 |

IMPORTANT:

Both pointers initially point to the same node.

This does NOT mean a cycle exists.

We compare them only after moving both pointers
inside the loop.

---

# 5. Detailed Dry Run — Example 1

## Cycle Starting in the Middle

Input:

```text
1 -> 2 -> 3 -> 4 -> 5
          ^         |
          |_________|
```

The last node (5) points back to node 3.

To make pointer tracking easier, identify the nodes:

```text
A = 1
B = 2
C = 3
D = 4
E = 5
```

Connections:

```text
A -> B -> C -> D -> E
          ^         |
          |_________|
```

Expected output:

```text
true
```

## Initial State

```text
slowPointer = A (1)
fastPointer = A (1)
```

```text
          slow, fast
               |
               v
HEAD -> [1] -> [2] -> [3] -> [4] -> [5]
                            ^         |
                            |_________|
```

---

## ITERATION 1

### Step 1: Move slowPointer by one step

```java
slowPointer = slowPointer.next;
```

Movement:

```text
1 -> 2 -> 3 -> 4 -> 5
     ^
     |
  slowPointer
```

slowPointer moves from node 1 to node 2.

### Step 2: Move fastPointer by two steps

```java
fastPointer = fastPointer.next.next;
```

Movement:

```text
1 -> 2 -> 3 -> 4 -> 5
          ^
          |
       fastPointer
```

fastPointer moves from node 1 to node 3.

### Step 3: Compare references

```java
slowPointer == fastPointer
```

```text
slowPointer = Node B (2)
fastPointer = Node C (3)
```

They are different nodes.

Result: false.

### End of Iteration 1

```text
1 -> 2 -> 3 -> 4 -> 5
     ^    ^
     |    |
    SLOW FAST
                ^         |
                |_________|
```

Pointer positions:

| Pointer | Before | After |
|---|---|---|
| slowPointer | 1 | 2 |
| fastPointer | 1 | 3 |

---

## ITERATION 2

### Step 1: Move slowPointer by one step

slowPointer moves from node 2 to node 3.

### Step 2: Move fastPointer by two steps

fastPointer moves from node 3 to node 5.

Remember:

Node 5 points back to node 3.

### Step 3: Compare references

```text
slowPointer = Node C (3)
fastPointer = Node E (5)
```

Different nodes.

Result: false.

### End of Iteration 2

```text
1 -> 2 -> 3 -> 4 -> 5
          ^         ^
          |         |
         SLOW      FAST
          ^         |
          |_________|
```

Pointer positions:

| Pointer | Before | After |
|---|---|---|
| slowPointer | 2 | 3 |
| fastPointer | 3 | 5 |

---

## ITERATION 3

### Step 1: Move slowPointer by one step

slowPointer moves from node 3 to node 4.

### Step 2: Move fastPointer by two steps

fastPointer moves:

```text
5 -> 3 -> 4
```

Remember:

Node 5 connects back to node 3.

Therefore, fastPointer reaches node 4.

### Step 3: Compare references

```text
slowPointer = Node D (4)
fastPointer = Node D (4)
```

Both point to the EXACT SAME NODE.

```text
                slowPointer
                     |
                     v
1 -> 2 -> 3 -> [4] -> 5
                ^
                |
           fastPointer
```

```java
if (slowPointer == fastPointer) {
    return true;
}
```

Condition is true.

The function returns true.

### Final Result

```text
true
```

<END OF DRY RUN 1>

---

# 6. Detailed Dry Run — Example 2

## Normal Linked List (No Cycle)

Input:

```text
1 -> 2 -> 3 -> 4 -> null
```

Expected output:

```text
false
```

## Initial State

```text
slowPointer = 1
fastPointer = 1
```

```text
SLOW, FAST
    |
    v
   [1] -> [2] -> [3] -> [4] -> null
```

---

## ITERATION 1

### Step 1: Move slowPointer

slowPointer moves from node 1 to node 2.

### Step 2: Move fastPointer

fastPointer moves two steps:

```text
1 -> 2 -> 3
          ^
          |
       fastPointer
```

fastPointer reaches node 3.

### Step 3: Compare

```text
slowPointer = 2
fastPointer = 3
```

Different nodes.

Result: false.

### End of Iteration 1

```text
1 -> 2 -> 3 -> 4 -> null
     ^    ^
     |    |
    SLOW FAST
```

---

## ITERATION 2

### Step 1: Move slowPointer

slowPointer moves from node 2 to node 3.

### Step 2: Move fastPointer

fastPointer is currently at node 3.

It moves two steps:

```text
3 -> 4 -> null
```

After the movement:

```java
fastPointer = fastPointer.next.next;
```

fastPointer becomes null.

### Step 3: Compare

The comparison inside the loop is:

```text
slowPointer = 3
fastPointer = null
```

They are not equal.

### End of Iteration 2

```text
1 -> 2 -> 3 -> 4 -> null
          ^
          |
       slowPointer

fastPointer = null
```

---

## LOOP TERMINATION

Check the loop condition again:

```java
while (fastPointer != null && fastPointer.next != null)
```

First condition:

```text
fastPointer != null

null != null

false
```

The loop terminates.

The function reaches:

```java
return false;
```

### Final Result

```text
false
```

IMPORTANT:

When no cycle exists, the fast pointer eventually
reaches null or its next pointer becomes null.

<END OF DRY RUN 2>

---

# 7. Detailed Dry Run — Example 3

## Single Node Pointing to Itself

This is an important edge case.

Input:

```text
1
^
|
|
```

The node points to itself.

Connections:

```text
      ┌───────┐
      |       |
      v       |
     [1] -----┘
```

Expected output:

```text
true
```

## Initial State

Both pointers start at the same node.

```text
slowPointer = 1
fastPointer = 1
```

The loop condition:

```java
fastPointer != null && fastPointer.next != null
```

Both conditions are true because the node points
to itself.

---

## ITERATION 1

### Step 1: Move slowPointer

```java
slowPointer = slowPointer.next;
```

Since node 1 points to itself:

slowPointer remains at node 1.

### Step 2: Move fastPointer

```java
fastPointer = fastPointer.next.next;
```

The fast pointer follows:

```text
1 -> 1 -> 1
```

It also remains at node 1.

### Step 3: Compare references

```text
slowPointer = Node 1
fastPointer = Node 1
```

Both point to the exact same node.

```text
       slowPointer
            |
            v
       fastPointer
            |
            v
          [1]
           ^|
           ||
           └┘
```

Condition:

```java
slowPointer == fastPointer
```

Result: true.

### Final Output

```text
true
```

IMPORTANT OBSERVATION:

Even a single-node linked list can contain a cycle
if its next pointer points back to itself.

<END OF DRY RUN 3>

---

# 8. Complete Pointer Movement Comparison

## Example 1: Cycle Starting in the Middle

Input:

```text
1 -> 2 -> 3 -> 4 -> 5
          ^         |
          |_________|
```

| Iteration | slowPointer | fastPointer | Result |
|---|---:|---:|---|
| Initial | 1 | 1 | Not checked |
| 1 | 2 | 3 | Different |
| 2 | 3 | 5 | Different |
| 3 | 4 | 4 | Cycle detected |

Output: true

## Example 2: No Cycle

Input:

```text
1 -> 2 -> 3 -> 4 -> null
```

| Iteration | slowPointer | fastPointer | Result |
|---|---:|---:|---|
| Initial | 1 | 1 | Not checked |
| 1 | 2 | 3 | Different |
| 2 | 3 | null | Loop terminates |

Output: false

## Example 3: Single-Node Cycle

Input:

```text
1 -> 1
```

| Iteration | slowPointer | fastPointer | Result |
|---|---|---|---|
| Initial | Node 1 | Node 1 | Not checked |
| 1 | Node 1 | Node 1 | Cycle detected |

Output: true

---

# 9. Why Does the Fast Pointer Eventually Meet the Slow Pointer?

This is an important interview concept.

Consider a cycle:

```text
1 -> 2 -> 3 -> 4 -> 5
          ^         |
          |_________|
```

Once both pointers enter the cycle:

- Slow moves one position.
- Fast moves two positions.

Therefore, the distance between them changes
by one position per iteration, in the direction
that brings them closer around the cycle.

Eventually, the fast pointer catches the slow pointer.

### Mathematical Understanding

Suppose the cycle contains k nodes.

The relative distance between the pointers changes
by one position modulo k on every iteration.

Since there are only k possible relative positions,
they must eventually occupy the same position.

This is why the algorithm detects a cycle.

---

# 10. Edge Cases

| Input | Cycle? | Output |
|---|---|---|
| null | No | false |
| 1 -> null | No | false |
| 1 -> 2 -> null | No | false |
| 1 -> 1 | Yes | true |
| 1 -> 2 -> 1 | Yes | true |
| 1 -> 2 -> 3 -> 1 | Yes | true |
| 1 -> 2 -> 3 -> 4 -> 2 | Yes | true |
| 5 -> 5 -> 8 -> null | No | false |

### Important Observations

1. An empty linked list has no cycle.
2. A single node can have a cycle.
3. A cycle can begin at the head.
4. A cycle can begin in the middle.
5. Duplicate values do not necessarily mean a cycle.
6. The algorithm does not modify the linked list.

---

# 11. Complexity Analysis

## Floyd's Cycle Detection

### Time Complexity: O(n)

- Slow moves one step per iteration.
- Fast moves two steps per iteration.
- In a list without a cycle, fast reaches null in O(n).
- In a list with a cycle, both pointers meet after
  at most a linear number of iterations.

Therefore:

Time = O(n)

### Auxiliary Space Complexity: O(1)

Only two pointer variables are used.

No additional data structure is created.

Therefore:

Space = O(1)

## HashSet Approach

### Time Complexity: O(n)

Every node is visited at most once before either
a repeated reference is found or null is reached.

### Auxiliary Space Complexity: O(n)

A HashSet stores the visited node references.

In the worst case, it stores all n nodes.

---

# 12. Important Interview Points

1. Floyd's algorithm is also called Tortoise and Hare.
2. Both pointers initially start at head.
3. Slow moves one step.
4. Fast moves two steps.
5. Compare references, not values.
6. Use both null checks in the while condition.
7. Check whether the pointers meet after moving them.
8. Return false when the fast pointer reaches the end.
9. The linked list must not be modified.
10. Optimal complexity is O(n) time and O(1) space.

---

# 13. Final Interview Explanation

I use Floyd's Cycle Detection Algorithm, also known
as the slow and fast pointer technique.

Both pointers start from the head of the linked list.

The slow pointer moves one step at a time, while
the fast pointer moves two steps at a time.

If a cycle exists, the fast pointer eventually catches
up with the slow pointer because both are traversing
the same cycle.

When both pointers refer to the same node,
I return true.

If the fast pointer reaches null, I return false
because no cycle exists.

Time Complexity: O(n)

Space Complexity: O(1)

---

# 14. Revision Checklist

- [ ] Understand what a cycle means.
- [ ] Understand the difference between cyclic and normal lists.
- [ ] Remember Floyd's Cycle Detection Algorithm.
- [ ] Understand why slow moves one step.
- [ ] Understand why fast moves two steps.
- [ ] Understand both null checks.
- [ ] Understand reference comparison.
- [ ] Dry run a cycle starting at the head.
- [ ] Dry run a cycle starting in the middle.
- [ ] Dry run a single-node cycle.
- [ ] Dry run a normal linked list.
- [ ] Write the solution independently.
- [ ] Explain O(n) time and O(1) space.

---

# 15. Git Information

**Problem:** LC 141 - Linked List Cycle

**Folder:** LinkedList

**Files:**
- LC141_Linked_List_Cycle.java
- LC141_Linked_List_Cycle.md

**Pattern:** Fast and Slow Pointers

**Algorithm:** Floyd's Cycle Detection

**Optimal Approach:** Two Pointers

**Time Complexity:** O(n)

**Space Complexity:** O(1)

**Revision Focus:**
- Pointer initialization
- Slow and fast movement
- Loop termination conditions
- Reference comparison
- Cycle detection
