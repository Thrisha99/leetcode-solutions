
# LeetCode 143 - Reorder List

## 1. Problem Overview

**Topic:** Linked List

**Pattern:** Fast & Slow Pointers + Reverse Linked List + Merge

Given the head of a singly linked list, reorder the list in this pattern:

L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 ...

The original node values must not be changed.

Only the `next` pointers should be rearranged.

### Examples

| Input | Output |
|---|---|
| [1, 2, 3, 4] | [1, 4, 2, 3] |
| [1, 2, 3, 4, 5] | [1, 5, 2, 4, 3] |
| [1, 2, 3, 4, 5, 6] | [1, 6, 2, 5, 3, 4] |
| [1, 2] | [1, 2] |
| [1] | [1] |

---

# 2. Important Logic

The problem can be divided into three main operations.

### Step 1: Find the middle

Use slow and fast pointers.

- slow moves one node at a time.
- fast moves two nodes at a time.
- When fast reaches the end, slow identifies the split point.

With the implementation in this solution:

```java
while (fast != null && fast.next != null) {
    fast = fast.next.next;
    slow = slow.next;
}
```

For an odd-length list, slow reaches the middle node.

For an even-length list, slow reaches the first node of the second half.

### Step 2: Reverse the second half

Separate the list:

```java
ListNode first = head;
ListNode curr = slow.next;
slow.next = null;
```

Reverse the second half.

The reversed head is stored in `prev`.

### Step 3: Merge alternately

Two lists are now available:

- First list: original order.
- Second list: reversed order.

Take one node from the first list and one node from the second list alternately.

Example:

First:  1 -> 2 -> 3

Second: 5 -> 4

Result:

1 -> 5 -> 2 -> 4 -> 3

---

# 3. Why Do We Need to Save Two Temporary Pointers?

Before changing connections, save:

```java
ListNode t1 = first.next;
ListNode t2 = second.next;
```

These temporary pointers preserve access to the remaining nodes.

Then:

```java
first.next = second;
second.next = t1;
```

Finally:

```java
first = t1;
second = t2;
```

**Important:** Always save the next nodes before modifying their links. Otherwise, the remaining list may become inaccessible.

---

# 4. Visual Dry Run 1 - Odd-Length List

## Input

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

Expected output:

```text
1 -> 5 -> 2 -> 4 -> 3 -> null
```

## STEP 1: Find the middle

Initial:

```text
slow = 1
fast = 1

1 -> 2 -> 3 -> 4 -> 5 -> null
^
Both
```

### Iteration 1

slow moves one step.

fast moves two steps.

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
     ^    ^
    slow fast
```

Values:

```text
slow = 2
fast = 3
```

### Iteration 2

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
          ^         ^
         slow      fast
```

Values:

```text
slow = 3
fast = 5
```

### Next condition

`fast.next == null`

Loop stops.

Final:

```text
slow = 3
fast = 5
```

## STEP 2: Separate the two halves

```java
ListNode first = head;
ListNode curr = slow.next;
slow.next = null;
```

Before separation:

```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

After separation:

```text
FIRST HALF:

1 -> 2 -> 3 -> null


SECOND HALF:

4 -> 5 -> null
```

Pointer values:

```text
first = 1
curr  = 4
```

## STEP 3: Reverse the second half

Initial:

```text
prev = null
curr = 4

4 -> 5 -> null
```

### Iteration 1

```java
temp = curr.next;
curr.next = prev;
prev = curr;
curr = temp;
```

Before:

```text
prev = null
curr = 4
temp = 5
```

After:

```text
prev = 4 -> null
curr = 5
```

Visual:

```text
4 -> null

5 -> null
```

### Iteration 2

Before:

```text
prev = 4 -> null
curr = 5
temp = null
```

After:

```text
5 -> 4 -> null
```

Pointers:

```text
prev = 5
curr = null
```

Reversed second half:

```text
5 -> 4 -> null
```

Now:

```text
FIRST:

1 -> 2 -> 3 -> null

SECOND:

5 -> 4 -> null
```

## STEP 4: Merge both halves

Initial:

```text
first  = 1
second = 5
```

### Iteration 1

Before:

```text
FIRST:

1 -> 2 -> 3 -> null

SECOND:

5 -> 4 -> null
```

Save:

```java
t1 = first.next;
t2 = second.next;
```

Values:

```text
t1 = 2
t2 = 4
```

Connect:

```java
first.next = second;
second.next = t1;
```

Result:

```text
1 -> 5 -> 2 -> 3 -> null
     ^
   second
```

Move:

```java
first = t1;
second = t2;
```

Now:

```text
first  = 2
second = 4
```

### Iteration 2

Before:

```text
1 -> 5 -> 2 -> 3 -> null

4 -> null
```

Save:

```text
t1 = 3
t2 = null
```

Connect:

```text
2 -> 4 -> 3 -> null
```

Move:

```text
first = 3
second = null
```

Loop stops.

### FINAL RESULT

```text
1 -> 5 -> 2 -> 4 -> 3 -> null
```

Output:

```text
[1, 5, 2, 4, 3]
```

---

# 5. Visual Dry Run 2 - Even-Length List

## Input

```text
1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
```

Expected output:

```text
1 -> 6 -> 2 -> 5 -> 3 -> 4 -> null
```

## STEP 1: Find the middle

Initial:

```text
slow = 1
fast = 1
```

### Iteration 1

```text
1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
     ^    ^
    slow fast
```

slow = 2

fast = 3

### Iteration 2

```text
1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
          ^         ^
         slow      fast
```

slow = 3

fast = 5

### Iteration 3

```text
1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
               ^              ^
              slow           fast
```

slow = 4

fast = null

Loop stops.

Important:

For this implementation, with an even number of nodes, slow reaches the FIRST node of the second half.

Therefore:

```text
slow = 4
```

## STEP 2: Separate the halves

```java
first = head;
curr = slow.next;
slow.next = null;
```

Result:

```text
FIRST HALF:

1 -> 2 -> 3 -> 4 -> null


SECOND HALF:

5 -> 6 -> null
```

## STEP 3: Reverse the second half

Original:

```text
5 -> 6 -> null
```

After reversing:

```text
6 -> 5 -> null
```

Pointers:

```text
prev = 6
curr = null
```

Now:

```text
FIRST:

1 -> 2 -> 3 -> 4 -> null

SECOND:

6 -> 5 -> null
```

## STEP 4: Merge

### Iteration 1

Before:

```text
first = 1
second = 6
```

Save:

```text
t1 = 2
t2 = 5
```

Connect:

```text
1 -> 6 -> 2
```

Move:

```text
first = 2
second = 5
```

### Iteration 2

Before:

```text
first = 2
second = 5
```

Save:

```text
t1 = 3
t2 = null
```

Connect:

```text
2 -> 5 -> 3
```

Move:

```text
first = 3
second = null
```

Wait: because the second half has two nodes, the reversal actually gives:

```text
6 -> 5 -> null
```

So the correct second pointer progression is:

- Iteration 1: first = 2, second = 5
- Iteration 2: first = 3, second = null

At iteration 2:

```text
t1 = 4
t2 = null

2 -> 5 -> 3 -> 4
```

Final list:

```text
1 -> 6 -> 2 -> 5 -> 3 -> 4 -> null
```

Output:

```text
[1, 6, 2, 5, 3, 4]
```

---

# 6. Visual Dry Run 3 - Small List

This example helps understand why the merge loop stops when the second list becomes null.

## Input

```text
1 -> 2 -> 3 -> null
```

### Step 1: Find middle

```text
slow = 2
fast = 3
```

### Step 2: Separate

```text
FIRST:

1 -> 2 -> null

SECOND:

3 -> null
```

### Step 3: Reverse

Only one node exists in the second half.

```text
prev = 3
```

Reversing a one-node list does not change its order.

### Step 4: Merge

Initial:

```text
first = 1
second = 3
```

Save:

```text
t1 = 2
t2 = null
```

Connect:

```text
1 -> 3 -> 2 -> null
```

Move:

```text
first = 2
second = null
```

Loop stops.

Final:

```text
1 -> 3 -> 2 -> null
```

Output:

```text
[1, 3, 2]
```

---

# 7. Why Does the Merge Loop Use second != null?

```java
while (second != null)
```

The first half may contain one extra node when the list length is odd or when using this particular middle-finding condition for even lengths.

The second half never has more nodes than the first half.

Once the second half is exhausted, the remaining first-half node, if any, is already connected.

Therefore, there is no need to continue merging.

---

# 8. Brute Force vs Optimal Approach

| Feature | ArrayList approach | Optimal approach |
|---|---|---|
| Time | O(n) | O(n) |
| Auxiliary space | O(n) | O(1) |
| Extra structure | ArrayList | None |
| Reversing | Not needed | Required |
| In-place | No, uses extra storage | Yes |
| Difficulty | Easier | Moderate |

### Why is the optimal approach better?

Both approaches take O(n) time.

However, the optimal approach uses constant auxiliary space instead of storing all node references.

---

# 9. Common Mistakes

1. Forgetting the null/single-node base case.
2. Reversing the entire linked list instead of only the second half.
3. Forgetting `slow.next = null` before reversing.
4. Using `slow.next` after reversing instead of saving the correct reversed head.
5. Not saving `first.next` before modifying connections.
6. Not saving `second.next` before modifying connections.
7. Connecting `first.next = t2` instead of `first.next = second`.
8. Forgetting to move both pointers after merging.
9. Using the wrong merge loop condition.
10. Accidentally creating a cycle by reconnecting nodes incorrectly.

---

# 10. Complexity Analysis

## Optimal Approach

### Time Complexity: O(n)

| Operation | Complexity |
|---|---|
| Find middle | O(n) |
| Separate halves | O(1) |
| Reverse second half | O(n) |
| Merge halves | O(n) |

Total:

O(n) + O(n) + O(n) = O(n)

### Auxiliary Space: O(1)

Only a fixed number of pointer variables are used.

No extra array, HashMap, or ArrayList is required.

---

# 11. Interview Explanation

"I solve Reorder List using three operations.

First, I use slow and fast pointers to find the middle of the linked list.

Second, I disconnect the two halves and reverse the second half using the standard three-pointer reversal technique.

Finally, I merge the two halves alternately by saving the next nodes before modifying their connections.

This rearranges the original linked list in-place.

The overall time complexity is O(n), and the auxiliary space complexity is O(1)."

---

# 12. Revision Checklist

- [ ] Understand slow and fast pointer movement.
- [ ] Identify the middle for odd-length lists.
- [ ] Identify the middle for even-length lists.
- [ ] Understand why the two halves are disconnected.
- [ ] Reverse a linked list using three pointers.
- [ ] Understand why t1 and t2 are saved.
- [ ] Understand why the merge loop uses second != null.
- [ ] Dry-run both odd and even lists without looking at notes.
- [ ] Explain the solution in an interview.

---

# 13. Related LeetCode Problems

| Problem | Number | Pattern |
|---|---:|---|
| Middle of the Linked List | 876 | Slow & Fast |
| Reverse Linked List | 206 | Pointer Reversal |
| Palindrome Linked List | 234 | Middle + Reverse |
| Linked List Cycle | 141 | Slow & Fast |
| Linked List Cycle II | 142 | Slow & Fast |
| Reorder List | 143 | Middle + Reverse + Merge |

---

# 14. Git Commands

```bash
git status

git add LinkedList/143_ReorderList.java
git add LinkedList/143_ReorderList.md

git commit -m "Add LeetCode 143 Reorder List"

git push origin main
```

