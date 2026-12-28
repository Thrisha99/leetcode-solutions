
# LeetCode 160 — Intersection of Two Linked Lists

**Topic:** Linked List  
**Pattern:** Two Pointers / HashSet  
**Difficulty:** Easy  
**Recommended Approach:** Two Pointers — Switching Heads

---

# 1. Problem Understanding

Given two singly linked lists, return the node where they
intersect.

If they do not intersect, return null.

### What does intersection mean?

Intersection means both linked lists point to the exact same
node in memory.

It does NOT mean that two nodes have equal values.

Example:

List A:

4 -> 1 -> 8 -> 4 -> 5

List B:

5 -> 6 -> 1 -> 8 -> 4 -> 5

The shared portion is:

8 -> 4 -> 5

Both lists point to the same node containing 8.

Therefore, the answer is the actual node containing 8.

## Very Important: Node Identity vs Node Value

Consider:

List A:

1 -> 2 -> 3

List B:

4 -> 2 -> 3

If the two nodes containing 2 are separate objects, there is
NO intersection.

Even though the values are equal, the references are different.

Java comparison:

nodeA.val == nodeB.val

Checks whether values are equal.

nodeA == nodeB

Checks whether both references point to the same object.

For this problem, use nodeA == nodeB.

---

# 2. Visual Understanding of Intersection

Example:

List A:

4 -> 1 --------\
                 \
                  8 -> 4 -> 5 -> null
                 /
List B:         /
5 -> 6 -> 1 ---/

The shared part begins at node 8.

Important property:

Once two singly linked lists intersect, their remaining
nodes must also be shared.

Why?

Because each node has only one next pointer.

If both lists reach the same node, they follow the same
next pointer from that point onward.

Therefore, two intersecting lists always share a common
suffix.

---

# 3. Different Approaches

## Approach 1: Brute Force

### Core logic

Compare every node in List A with every node in List B.

If two references are equal, return that node.

Otherwise, return null.

### Complexity

Time: O(m * n)

Space: O(1)

### When to use?

Useful for understanding the problem, but inefficient
for large linked lists.

---

## Approach 2: HashSet

### Core logic

1. Store all node references from List A in a HashSet.
2. Traverse List B.
3. Check whether each node exists in the set.
4. Return the first matching node.

### Why does it work?

HashSet can efficiently check whether a particular node
reference has already been stored.

The first matching node encountered while traversing
List B is the intersection node.

### Complexity

Time: O(m + n) average case

Space: O(m)

### Important

Use:

HashSet<ListNode>

Not:

HashSet<Integer>

Because intersection depends on node identity, not values.

---

## Approach 3: Two Pointers — Switching Heads

This is the optimal solution.

### Core idea

Use two pointers:

l1 = headA
l2 = headB

Move each pointer one node at a time.

When a pointer reaches null:

- l1 switches to headB.
- l2 switches to headA.

Continue until both pointers refer to the same node.

Condition:

while (l1 != l2)

### Why switch heads?

The two lists may have different lengths.

Example:

List A has 5 nodes before the intersection.

List B has 2 nodes before the intersection.

If both pointers simply move forward, they will not
reach the intersection at the same time.

Switching heads makes both pointers traverse the same
combined distance.

Pointer 1:

A + B

Pointer 2:

B + A

Both traverse the same total length.

If an intersection exists, they meet there.

If no intersection exists, they both become null.

### Complexity

Time: O(m + n)

Auxiliary space: O(1)

---

# 4. Important Logic to Remember

## Why use while (l1 != l2)?

The loop continues until both references are equal.

There are two possible situations:

### Case 1: Intersection exists

Both pointers meet at the same shared node.

The loop stops and that node is returned.

### Case 2: No intersection exists

Both pointers eventually reach null.

Since:

null == null

The loop stops and null is returned.

Therefore, we do not need a separate condition for
checking whether an intersection exists.

## Why not use while (l1 != null && l2 != null)?

Because this stops as soon as either pointer reaches null.

But the algorithm needs to switch that pointer to the
other list and continue traversing.

Correct condition:

while (l1 != l2)

---

# 5. Visual Dry Runs

## DRY RUN 1: Intersection Exists — Different List Lengths

Input:

List A:

1 -> 2 -> 3 -> 6 -> 7

List B:

4 -> 5 -> 6 -> 7

Here, both lists share the same nodes:

6 -> 7

Expected output:

Node containing 6.

### Step 1: Initialize pointers

l1 = headA = 1

l2 = headB = 4

Visual:

List A:

1 -> 2 -> 3 -> 6 -> 7 -> null
^

l1

List B:

4 -> 5 -> 6 -> 7 -> null
^

l2

### Step 2: First traversal

| Step | l1 | l2 |
|---|---:|---:|
| Initial | 1 | 4 |
| 1 | 2 | 5 |
| 2 | 3 | 6 |
| 3 | 6 | 7 |
| 4 | 7 | null |

At this point:

l2 == null

So l2 switches to headA.

l2 = 1

Visual:

l1 -> 7

l2 -> 1

### Step 3: Continue traversal

| Step | l1 | l2 |
|---|---:|---:|
| 5 | null | 2 |
| 6 | 4 | 3 |

Now l1 reaches null.

So l1 switches to headB.

l1 = 4

Visual:

l1 -> 4

l2 -> 3

### Step 4: Continue

| Step | l1 | l2 |
|---|---:|---:|
| 7 | 5 | 6 |
| 8 | 6 | 7 |
| 9 | 7 | null |
| 10 | null | 4 |
| 11 | 1 | 5 |
| 12 | 2 | 6 |
| 13 | 3 | 7 |
| 14 | 6 | null |

Now l2 is null, so it switches to headA.

l2 = 1

Continue:

| Step | l1 | l2 |
|---|---:|---:|
| 15 | 7 | 2 |
| 16 | null | 3 |

Now l1 switches to headB.

l1 = 4

Continue:

| Step | l1 | l2 |
|---|---:|---:|
| 17 | 4 | 6 |
| 18 | 5 | 7 |
| 19 | 6 | null |

Now l2 switches to headA.

l2 = 1

Continue:

| Step | l1 | l2 |
|---|---:|---:|
| 20 | 7 | 2 |
| 21 | null | 3 |

At this point, note that the example above is easier to
understand by counting the complete paths rather than
tracking repeated table rows.

A cleaner complete traversal is:

Pointer 1: A followed by B

1 -> 2 -> 3 -> 6 -> 7 -> 4 -> 5 -> 6

Pointer 2: B followed by A

4 -> 5 -> 6 -> 7 -> 1 -> 2 -> 3 -> 6

Both pointers reach the shared node 6 after traversing
the same total distance.

They meet at node 6.

Output: Node containing 6.

---

## DRY RUN 2: No Intersection

Input:

List A:

2 -> 6 -> 4 -> null

List B:

1 -> 5 -> null

Expected output:

null

### Step 1: Initialize

l1 = 2

l2 = 1

### Step 2: First traversal

| Step | l1 | l2 |
|---|---:|---:|
| Initial | 2 | 1 |
| 1 | 6 | 5 |
| 2 | 4 | null |

l2 reaches null.

Switch l2 to headA.

l2 = 2

### Step 3: Continue

| Step | l1 | l2 |
|---|---:|---:|
| 3 | null | 6 |
| 4 | 1 | 4 |

l1 reaches null.

Switch l1 to headB.

l1 = 1

### Step 4: Continue

| Step | l1 | l2 |
|---|---:|---:|
| 5 | 5 | null |
| 6 | null | 1 |

l2 reaches null.

Switch l2 to headA.

l2 = 2

### Step 5: Continue

| Step | l1 | l2 |
|---|---:|---:|
| 7 | 2 | 6 |
| 8 | 5 | 4 |
| 9 | null | null |

Now:

l1 == l2

Both point to null.

The loop stops.

Output: null.

Important:

The algorithm correctly detects no intersection without
requiring a separate length calculation.

---

## DRY RUN 3: Both Lists Have the Same Head

Input:

List A:

1 -> 2 -> 3 -> null

List B:

1 -> 2 -> 3 -> null

Both variables point to the exact same starting node.

Expected output:

Node containing 1.

### Step 1: Initialize

l1 = headA

l2 = headB

Because headA and headB refer to the same node:

l1 == l2

### Step 2: Check the loop condition

while (l1 != l2)

Condition is false immediately.

The loop never executes.

### Step 3: Return

return l1;

Output:

Node containing 1.

Important:

This algorithm also handles intersection at the very
beginning of both lists.

---

# 6. Pointer Switching — Visual Summary

The two pointers follow different paths initially.

Pointer 1:

A -> B

Pointer 2:

B -> A

If the lists intersect:

Both eventually reach the same shared node.

If they do not intersect:

Both eventually reach null.

The key principle:

Length(A) + Length(B)

is the total distance traversed by either pointer
when it completes both lists.

---

# 7. Complexity Comparison

Let:

m = number of nodes in List A

n = number of nodes in List B

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | O(m * n) | O(1) |
| HashSet | O(m + n) average | O(m) |
| Two Pointers | O(m + n) | O(1) |

### Best approach

Two Pointers.

Why?

- Linear time.
- Constant auxiliary space.
- No extra data structure.
- Handles unequal list lengths.
- Handles both intersection and no-intersection cases.

---

# 8. Common Mistakes

1. Comparing node values instead of references.

Wrong:

l1.val == l2.val

Correct:

l1 == l2

2. Using the wrong while condition.

Wrong:

while (l1 != null && l2 != null)

Correct:

while (l1 != l2)

3. Forgetting to switch heads.

When a pointer reaches null, it must start at the other
list's head.

4. Returning a node value instead of the node.

The problem asks for the actual intersection node.

Correct:

return l1;

5. Assuming both lists have the same length.

The two-pointer method works even when lengths differ.

6. Forgetting the no-intersection case.

Both pointers eventually become null.

---

# 9. Interview Explanation

"I use two pointers, one starting at the head of each
linked list.

Both pointers move one node at a time.

When a pointer reaches the end of its list, I redirect
it to the head of the other list.

This makes both pointers traverse the same combined
distance, regardless of the original list lengths.

If an intersection exists, both pointers meet at the
same node. If no intersection exists, both eventually
become null.

The time complexity is O(m + n), and the auxiliary
space complexity is O(1)."

---

# 10. Revision Checklist

- [ ] Understand node identity versus node value.
- [ ] Explain why intersecting lists share a suffix.
- [ ] Solve using brute force.
- [ ] Understand HashSet<ListNode>.
- [ ] Explain why HashSet stores node references.
- [ ] Understand pointer switching.
- [ ] Explain while (l1 != l2).
- [ ] Handle unequal list lengths.
- [ ] Handle no intersection.
- [ ] Handle same-head intersection.
- [ ] Explain O(m + n) time.
- [ ] Explain O(1) auxiliary space.
- [ ] Write the two-pointer solution independently.

---

# 11. Related LeetCode Problems

1. [LC 21 — Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)
2. [LC 141 — Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/)
3. [LC 142 — Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)
4. [LC 160 — Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/)
5. [LC 234 — Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)
6. [LC 876 — Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)

---

# 12. Git Commands

```bash
git status

git add LinkedList/160_IntersectionOfTwoLinkedLists.java
git add LinkedList/160_IntersectionOfTwoLinkedLists.md

git commit -m "Add LeetCode 160 Intersection of Two Linked Lists"

git push origin main
```
