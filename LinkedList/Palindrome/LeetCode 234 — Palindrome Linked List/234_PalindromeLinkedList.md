
# LeetCode 234 — Palindrome Linked List

## 1. Problem Understanding

Given the head of a singly linked list, determine whether
the linked list is a palindrome.

A palindrome reads the same forward and backward.

### Examples

Example 1:

Input:
1 -> 2 -> 2 -> 1

Output:
true

Example 2:

Input:
1 -> 2

Output:
false

Example 3:

Input:
1 -> 2 -> 3 -> 2 -> 1

Output:
true

---

## 2. Important Concepts

### A. Palindrome

A sequence is a palindrome when:

- First element = Last element
- Second element = Second-last element
- Third element = Third-last element
- Continue until the middle is reached.

### B. Slow and Fast Pointers

Both pointers initially point to head.

- slow moves one node at a time.
- fast moves two nodes at a time.

When fast reaches the end, slow reaches the middle.

| List length | Where slow stops |
|---|---|
| Odd | Middle node |
| Even | First node of second half |

Example:

1 -> 2 -> 3 -> 2 -> 1

slow stops at 3.

Example:

1 -> 2 -> 2 -> 1

slow stops at the second 2.

### C. Reversing a Linked List

Reversing changes the direction of the next pointers.

Original:

1 -> 2 -> 3 -> null

Reversed:

3 -> 2 -> 1 -> null

Three important pointers:

- prev: previous node
- curr: current node
- next: saves the next node before changing the link

### D. Odd and Even Length

For an odd-length list:

There is one middle node.

Example:

1 -> 2 -> 3 -> 2 -> 1

First half: 1 -> 2

Middle: 3

Second half: 2 -> 1

For an even-length list:

There is no single middle node.

Example:

1 -> 2 -> 2 -> 1

First half: 1 -> 2

Second half: 2 -> 1

---

## 3. Approaches

### Approach 1: ArrayList

Store every node value in an ArrayList.

Compare the first and last elements, then move inward.

Time: O(n)

Space: O(n)

Advantages:
- Easy to understand.
- Original linked list is not modified.

Disadvantage:
- Requires extra memory.

### Approach 2: Stack

Push every node value into a stack.

A stack follows LIFO: Last In, First Out.

After pushing all values, popping gives the values in reverse order.

Compare popped values with the original linked list.

Time: O(n)

Space: O(n)

Advantages:
- Uses the natural reverse order of a stack.
- Easy to implement.

Disadvantage:
- Requires O(n) extra memory.

### Approach 3: Reverse from Slow

1. Find the middle using slow and fast pointers.
2. Reverse the linked list starting from slow.
3. Compare the original head with the reversed portion.

Time: O(n)

Space: O(1)

Important:

For an odd-length list, slow points to the middle node.
This approach includes the middle node in the reversed portion.

It is still correct because the middle node is compared
with itself.

### Approach 4: Reverse Only the Second Half

This is the recommended approach.

1. Find the middle using slow and fast pointers.
2. Check whether the list length is odd or even.
3. If odd, skip the middle node.
4. Reverse only the second half.
5. Compare the first half with the reversed second half.

Time: O(n)

Space: O(1)

---

## 4. Main Logic of the Optimal Approach

### Step 1: Find the middle

Initialize:

slow = head
fast = head

Move:

slow = slow.next
fast = fast.next.next

Continue while:

fast != null && fast.next != null

At the end:

- fast == null means even number of nodes.
- fast != null means odd number of nodes.

### Step 2: Skip the middle if odd

Condition:

if (fast != null)

Then:

slow = slow.next

Why?

The middle element does not need to be compared with
another element. It is always in the middle.

### Step 3: Reverse the second half

Reverse the list starting from slow.

After reversal, the second half points in the opposite direction.

### Step 4: Compare both halves

Set:

first = head
second = reversed second half

Compare:

first.val == second.val

Move both pointers forward.

If any pair differs:

return false

If the entire second half is checked:

return true

---

# 5. Visual Dry Runs

## Dry Run 1: Odd-Length Palindrome

Input:

1 -> 2 -> 3 -> 2 -> 1

Expected output: true

### Step 1: Find the middle

Initial:

slow = 1
fast = 1

| Iteration | slow | fast |
|---|---:|---:|
| Initial | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | 1 |

At this point fast.next is null.

The loop stops.

Visual:

1 -> 2 -> 3 -> 2 -> 1
          S

fast points to the last node.

Therefore:

fast != null

The list has odd length.

### Step 2: Skip the middle

Before skipping:

slow -> 3 -> 2 -> 1

After:

slow -> 2 -> 1

The middle node 3 is excluded.

The two halves are:

First half:

1 -> 2

Second half:

2 -> 1

### Step 3: Reverse the second half

Before:

2 -> 1 -> null

After:

1 -> 2 -> null

Visual:

First half:             Second half reversed:

1 -> 2                 1 -> 2

### Step 4: Compare

| Comparison | First pointer | Second pointer | Result |
|---|---:|---:|---|
| 1 | 1 | 1 | Match |
| 2 | 2 | 2 | Match |

Both values match.

Second pointer becomes null.

Output: true

---

## Dry Run 2: Even-Length Non-Palindrome

Input:

1 -> 2 -> 3 -> 1

Expected output: false

### Step 1: Find the middle

Initial:

slow = 1
fast = 1

| Iteration | slow | fast |
|---|---:|---:|
| Initial | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | null |

The loop stops because fast is null.

Therefore:

fast == null

The list has even length.

Visual:

1 -> 2 -> 3 -> 1
          S

slow points to the first node of the second half.

### Step 2: Skip middle?

Condition:

if (fast != null)

Here fast is null.

Therefore, do not skip anything.

First half:

1 -> 2

Second half:

3 -> 1

### Step 3: Reverse the second half

Before:

3 -> 1 -> null

After:

1 -> 3 -> null

Visual:

First half:             Second half reversed:

1 -> 2                 1 -> 3

### Step 4: Compare

| Comparison | First pointer | Second pointer | Result |
|---|---:|---:|---|
| 1 | 1 | 1 | Match |
| 2 | 2 | 3 | Mismatch |

The second comparison fails.

Output: false

---

## Dry Run 3: Even-Length Palindrome

Input:

1 -> 2 -> 2 -> 1

Expected output: true

### Step 1: Find the middle

Initial:

slow = 1
fast = 1

| Iteration | slow | fast |
|---|---:|---:|
| Initial | 1 | 1 |
| 1 | 2 | 2 |
| 2 | 2 | null |

The loop stops.

fast == null

Therefore, the list has even length.

slow points to the first node of the second half.

### Step 2: Skip middle?

No.

Because fast == null.

First half:

1 -> 2

Second half:

2 -> 1

### Step 3: Reverse second half

Before:

2 -> 1 -> null

After:

1 -> 2 -> null

### Step 4: Compare

| Comparison | First pointer | Second pointer | Result |
|---|---:|---:|---|
| 1 | 1 | 1 | Match |
| 2 | 2 | 2 | Match |

All comparisons match.

Output: true

---

# 6. Understanding Odd vs Even

The important condition:

if (fast != null)

| Condition | Meaning | Action |
|---|---|---|
| fast == null | Even length | Reverse from slow |
| fast != null | Odd length | Skip middle, then reverse |

Remember:

- Odd: slow stops at the middle.
- Even: slow stops at the beginning of the second half.

---

# 7. Complexity Analysis

Let n = number of nodes.

| Operation | Time |
|---|---:|
| Find middle | O(n) |
| Skip middle | O(1) |
| Reverse second half | O(n) |
| Compare both halves | O(n) |

Total:

O(n) + O(1) + O(n) + O(n)

Therefore:

Time Complexity = O(n)

Auxiliary Space Complexity = O(1)

Why O(1) space?

Only a fixed number of pointers are created:

- slow
- fast
- prev
- curr
- next
- first / second

No extra array, stack, or recursive call stack is used.

---

# 8. Common Mistakes

1. Moving slow and fast incorrectly.
   - slow must move one step.
   - fast must move two steps.

2. Forgetting the odd-length middle node.
   - Skip it before reversing the second half in Approach 4.

3. Reversing without saving the next node.
   - Save next before changing curr.next.

4. Comparing beyond the second half.
   - Stop when the second pointer becomes null.

5. Returning true without checking every pair.
   - All corresponding values must match.

6. Confusing fast == null and fast != null.
   - fast == null means even.
   - fast != null means odd.

7. Forgetting that reversing changes the original list.
   - The optimal code modifies the input list.
   - If the original structure must be preserved, reverse the second half again after comparison and reconnect it.

---

# 9. Important Difference Between My Two Implementations

### First implementation

Reverses from slow directly.

For odd length:

1 -> 2 -> 3 -> 2 -> 1

slow points to 3.

Reversed portion:

1 -> 2 -> 3

The middle node is included.

### Second implementation

Checks:

if (fast != null) {
    slow = slow.next;
}

For odd length, slow moves past the middle.

Reversed portion:

1 -> 2

The middle node is excluded.

### Are both correct?

Yes.

Both use:

- O(n) time
- O(1) auxiliary space

The second implementation makes the handling of odd and even lengths clearer.

---

# 10. Interview Explanation

"I use the slow and fast pointer technique to find the middle of the linked list.

The slow pointer moves one step, while the fast pointer moves two steps.

If the list has an odd number of nodes, I skip the middle node because it does not need to be compared.

Then I reverse the second half of the linked list.

Finally, I compare the first half with the reversed second half, node by node.

If any two corresponding values differ, the list is not a palindrome. Otherwise, it is a palindrome.

The overall time complexity is O(n), and the auxiliary space complexity is O(1)."

---

# 11. Revision Checklist

- [ ] Understand palindrome property.
- [ ] Understand slow and fast pointers.
- [ ] Identify odd and even linked lists.
- [ ] Understand why fast != null identifies odd length.
- [ ] Understand why the middle is skipped.
- [ ] Reverse a linked list independently.
- [ ] Compare two linked-list portions.
- [ ] Explain O(n) time complexity.
- [ ] Explain O(1) auxiliary space.
- [ ] Write the optimal solution without referring to notes.

---

# 12. Related LeetCode Problems

1. [LC 206 — Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)
2. [LC 876 — Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)
3. [LC 141 — Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/)
4. [LC 143 — Reorder List](https://leetcode.com/problems/reorder-list/)
5. [LC 2130 — Maximum Twin Sum of a Linked List](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/)
`
