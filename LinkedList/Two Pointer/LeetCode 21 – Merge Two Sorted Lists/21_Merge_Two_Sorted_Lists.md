
# LeetCode 21 – Merge Two Sorted Lists

## 1. Problem Understanding

**Problem:** Merge two sorted linked lists into one sorted linked list.

Both input lists are already sorted in non-decreasing order.

Our task is to combine them while maintaining sorted order.

### Example

Input:

List 1: `1 → 2 → 4`

List 2: `1 → 3 → 4`

Output:

`1 → 1 → 2 → 3 → 4 → 4`

---

## 2. Important Concepts

### A. Two Pointers

We use two pointers to traverse the input lists.

- `l1` → current node in the first list.
- `l2` → current node in the second list.

At every step, compare:

`l1.val` and `l2.val`

The smaller node is selected.

Only the pointer of the selected list moves forward.

### B. Dummy Node

A dummy node is a temporary starting node for the result list.

Example:

```text
dummy → null
```

When we attach nodes:

```text
dummy → 1 → 2 → 3
```

The dummy node is not part of the final answer.

We return:

`dummy.next`

### C. Result Pointer

The result pointer tracks the last node in the merged list.

Initially:

```text
dummy
  ↑
current
```

After attaching a node:

```text
dummy → 1
         ↑
       current
```

The dummy pointer stays at the beginning while current moves forward.

### D. Remaining Nodes

The main loop continues only while BOTH lists contain nodes.

When one list becomes empty, the remaining nodes of the other list are already sorted.

Therefore, we can attach the entire remaining list directly.

---

## 3. Core Logic

```text
Create dummy node
Set current = dummy

Set l1 = list1
Set l2 = list2

While l1 != null AND l2 != null:

    Compare l1.val and l2.val

    If l1.val <= l2.val:
        Attach l1 to current.next
        Move l1 forward

    Else:
        Attach l2 to current.next
        Move l2 forward

    Move current forward

Attach the remaining non-empty list

Return dummy.next
```

### Most Important Rule

**Attach first → Move selected input pointer → Move result pointer.**

Do not move both input pointers together.

---

# 4. Visual Dry Runs

## Dry Run 1 – Both Lists Have Alternating Smaller Values

This example demonstrates how the algorithm switches between both lists.

### Input

```text
List 1: 1 → 3 → 5
List 2: 2 → 4 → 6
```

Expected output:

```text
1 → 2 → 3 → 4 → 5 → 6
```

### Initial Pointer Positions

```text
List 1:
l1
 ↓
[1] → [3] → [5] → null


List 2:
l2
 ↓
[2] → [4] → [6] → null


Result:
dummy
  ↓
 null

current = dummy
```

### Iteration 1

Compare:

`l1.val = 1`

`l2.val = 2`

Since `1 < 2`, select node 1 from List 1.

Attach node 1 and move l1.

```text
List 1:
       l1
        ↓
[1] → [3] → [5] → null


List 2:
l2
 ↓
[2] → [4] → [6] → null


Result:
dummy → [1]
          ↑
        current
```

### Iteration 2

Compare:

`l1.val = 3`

`l2.val = 2`

Since `2 < 3`, select node 2 from List 2.

Attach node 2 and move l2.

```text
List 1:
l1
 ↓
[3] → [5] → null


List 2:
       l2
        ↓
[2] → [4] → [6] → null


Result:
dummy → [1] → [2]
                ↑
              current
```

### Iteration 3

Compare:

`l1.val = 3`

`l2.val = 4`

Since `3 < 4`, select node 3 from List 1.

```text
List 1:
       l1
        ↓
[3] → [5] → null


List 2:
l2
 ↓
[4] → [6] → null


Result:
dummy → [1] → [2] → [3]
                      ↑
                    current
```

### Iteration 4

Compare:

`l1.val = 5`

`l2.val = 4`

Since `4 < 5`, select node 4 from List 2.

```text
List 1:
l1
 ↓
[5] → null


List 2:
       l2
        ↓
[4] → [6] → null


Result:
dummy → [1] → [2] → [3] → [4]
                            ↑
                          current
```

### Iteration 5

Compare:

`l1.val = 5`

`l2.val = 6`

Since `5 < 6`, select node 5 from List 1.

```text
List 1:
       l1
        ↓
[5] → null


List 2:
l2
 ↓
[6] → null


Result:
dummy → [1] → [2] → [3] → [4] → [5]
                                  ↑
                                current
```

### Loop Termination

List 1 becomes empty after selecting node 5.

```text
l1 = null

l2
 ↓
[6] → null
```

The loop stops because both lists are no longer non-null.

Attach the remaining List 2 directly:

```text
dummy → [1] → [2] → [3] → [4] → [5] → [6]
```

Return:

`dummy.next`

### Final Output

```text
1 → 2 → 3 → 4 → 5 → 6
```

**What this dry run teaches:**

- The algorithm can switch between the two lists at every iteration.
- Only the selected list pointer moves.
- The result pointer always moves to the newly attached node.

---

## Dry Run 2 – One List Is Completely Smaller Than the Other

This example demonstrates why we need to attach the remaining nodes after the loop.

### Input

```text
List 1: 1 → 2 → 3
List 2: 7 → 8 → 9
```

Expected output:

```text
1 → 2 → 3 → 7 → 8 → 9
```

### Initial State

```text
List 1:
l1
 ↓
[1] → [2] → [3] → null


List 2:
l2
 ↓
[7] → [8] → [9] → null


Result:
dummy → null
  ↑
current
```

### Iteration 1

Compare 1 and 7.

Select 1.

```text
List 1:
       l1
        ↓
[1] → [2] → [3] → null

List 2:
l2
 ↓
[7] → [8] → [9] → null

Result:
dummy → [1]
          ↑
        current
```

### Iteration 2

Compare 2 and 7.

Select 2.

```text
List 1:
              l1
               ↓
[1] → [2] → [3] → null

List 2:
l2
 ↓
[7] → [8] → [9] → null

Result:
dummy → [1] → [2]
                ↑
              current
```

### Iteration 3

Compare 3 and 7.

Select 3.

```text
List 1:
                     l1
                      ↓
[1] → [2] → [3] → null

List 2:
l2
 ↓
[7] → [8] → [9] → null

Result:
dummy → [1] → [2] → [3]
                      ↑
                    current
```

### Loop Termination

Now:

```text
l1 = null

l2
 ↓
[7] → [8] → [9] → null
```

The loop stops because `l1 == null`.

We do not need to compare 7, 8, and 9 individually.

Why?

Because List 2 is already sorted.

We can attach all its remaining nodes directly:

```text
current.next = l2
```

### Final Result

```text
dummy → [1] → [2] → [3] → [7] → [8] → [9]
```

Return:

`dummy.next`

### What This Dry Run Teaches

The remaining list is already sorted, so attaching it directly is sufficient.

This avoids unnecessary comparisons and pointer movements.

---

## Dry Run 3 – Duplicate Values and Unequal List Lengths

This example demonstrates duplicate handling and the `<=` condition.

### Input

```text
List 1: 1 → 2 → 4 → 7
List 2: 1 → 3
```

Expected output:

```text
1 → 1 → 2 → 3 → 4 → 7
```

### Initial State

```text
List 1:
l1
 ↓
[1] → [2] → [4] → [7] → null


List 2:
l2
 ↓
[1] → [3] → null


Result:
dummy → null
```

### Iteration 1 – Equal Values

Compare:

`1 <= 1`

Condition is true.

Select node 1 from List 1.

```text
List 1:
       l1
        ↓
[1] → [2] → [4] → [7] → null

List 2:
l2
 ↓
[1] → [3] → null

Result:
dummy → [1]
```

### Iteration 2

Compare:

`2 <= 1`

Condition is false.

Select node 1 from List 2.

```text
List 1:
l1
 ↓
[2] → [4] → [7] → null

List 2:
       l2
        ↓
[1] → [3] → null

Result:
dummy → [1] → [1]
```

### Iteration 3

Compare:

`2 <= 3`

Condition is true.

Select node 2 from List 1.

```text
List 1:
       l1
        ↓
[2] → [4] → [7] → null

List 2:
l2
 ↓
[3] → null

Result:
dummy → [1] → [1] → [2]
```

### Iteration 4

Compare:

`4 <= 3`

Condition is false.

Select node 3 from List 2.

```text
List 1:
l1
 ↓
[4] → [7] → null

List 2:
       l2
        ↓
[3] → null

Result:
dummy → [1] → [1] → [2] → [3]
```

### Loop Termination

Now List 2 becomes null.

```text
l1
 ↓
[4] → [7] → null

l2 = null
```

Attach the remaining List 1:

```text
dummy → [1] → [1] → [2] → [3] → [4] → [7]
```

### Final Output

```text
1 → 1 → 2 → 3 → 4 → 7
```

### What This Dry Run Teaches

- Duplicate values are handled correctly.
- `<=` selects the first list when values are equal.
- The order remains sorted.
- Different list lengths are handled by attaching the remaining nodes.

---

# 5. Important Pointer Logic

| Pointer | Responsibility |
|---|---|
| `l1` | Tracks the current node in List 1 |
| `l2` | Tracks the current node in List 2 |
| `dummy` | Permanent reference to the result's starting placeholder |
| `current` | Tracks the last node in the merged list |

### Pointer Movement Rule

| Operation | Pointer that moves |
|---|---|
| Select node from List 1 | `l1` |
| Select node from List 2 | `l2` |
| Attach selected node | `current.next` is updated |
| After attaching | `current` moves forward |
| Finish merging | Attach remaining list |

---

# 6. Why Do We Return `dummy.next`?

Initially:

```text
dummy → null
```

After merging:

```text
dummy → 1 → 2 → 3 → 4
```

The dummy node is not an actual input node.

It is only used to make the result list easier to construct.

Therefore:

```java
return dummy.next;
```

returns the first actual node.

**Important:** Do not return `current.next`, because current points to the last node after the loop.

---

# 7. Why Is the Remaining List Already Sorted?

The input lists are sorted individually.

The main loop always selects the smaller current value.

When one list becomes empty, every remaining value in the other list is greater than or equal to the last selected value.

Therefore, the remaining list can be attached without additional comparisons.

---

# 8. Approach Comparison

| Approach | Time | Auxiliary Space | Key Idea |
|---|---|---|---|
| Iterative + Dummy | O(n + m) | O(1) | Reuse nodes with two pointers |
| Recursive | O(n + m) | O(n + m) | Recursively merge remaining lists |
| New List / Copy | O(n + m) | O(n + m) | Create new nodes for all values |

### Best Approach

**Iterative Two Pointers + Dummy Node**

Reasons:

1. Optimal time complexity.
2. Constant auxiliary space.
3. No unnecessary node creation.
4. Easy to explain in interviews.
5. Simple to handle unequal list lengths.

---

# 9. Edge Cases to Remember

| Input List 1 | Input List 2 | Output |
|---|---|---|
| `[]` | `[]` | `[]` |
| `[]` | `[1,2]` | `[1,2]` |
| `[1,2]` | `[]` | `[1,2]` |
| `[1]` | `[2]` | `[1,2]` |
| `[1,2]` | `[1,3]` | `[1,1,2,3]` |
| `[1,2,3]` | `[7,8,9]` | `[1,2,3,7,8,9]` |
| `[5,6]` | `[1,2,3]` | `[1,2,3,5,6]` |
| `[-5,-1]` | `[-3,0]` | `[-5,-3,-1,0]` |

---

# 10. Common Mistakes

1. Returning `current.next` instead of `dummy.next`.
2. Forgetting to attach the remaining list.
3. Moving both input pointers after selecting only one node.
4. Moving the result pointer before attaching the selected node.
5. Comparing node references instead of node values.
6. Creating new nodes unnecessarily in the optimal approach.
7. Forgetting that the input lists are already sorted.

---

# 11. Interview Explanation

"I use an iterative two-pointer approach with a dummy node.

I maintain one pointer for each input list and compare their current values.

At each step, I attach the smaller node to the merged list and advance only the pointer of the selected list.

I repeat this until one list becomes empty.

Since the remaining nodes of the other list are already sorted, I attach them directly.

Finally, I return dummy.next to skip the placeholder node.

The time complexity is O(n + m), and the auxiliary space complexity is O(1), because I reuse the existing nodes."

---

# 12. Revision Checklist

- [ ] Understand why two pointers are required.
- [ ] Understand the purpose of the dummy node.
- [ ] Understand why `dummy.next` is returned.
- [ ] Remember to move only the selected input pointer.
- [ ] Remember to move the result pointer after attaching.
- [ ] Understand why the remaining list can be attached directly.
- [ ] Practise duplicate values.
- [ ] Practise when one list is completely smaller.
- [ ] Practise when one input list is empty.
- [ ] Explain O(n + m) time complexity.
- [ ] Explain O(1) auxiliary space.
- [ ] Solve the problem again without referring to notes.

---

# 13. Git Commands

```bash
git status

git add LinkedList/21_Merge_Two_Sorted_Lists.java
git add LinkedList/21_Merge_Two_Sorted_Lists.md

git commit -m "Add LeetCode 21 Merge Two Sorted Lists"

git push origin main
```
