
# 876 - Middle of the Linked List

## 1. Problem Understanding

Given a singly linked list, return the middle node.

Important condition:

- Odd number of nodes → Return the exact middle.
- Even number of nodes → Return the SECOND middle.
- Return the node reference, not just its value.

### Example

Input:
1 → 2 → 3 → 4 → 5

Output:
3 → 4 → 5

For an even-length list:

Input:
1 → 2 → 3 → 4 → 5 → 6

Output:
4 → 5 → 6

---

## 2. Important Logic

### Pattern: Slow and Fast Pointers

Two pointers travel through the linked list at different speeds.

| Pointer | Movement |
|---|---|
| Slow | 1 node per iteration |
| Fast | 2 nodes per iteration |

Both pointers start at the head.

The loop continues while:

`fast != null && fast.next != null`

When the fast pointer reaches the end, the slow pointer is at the middle.

### Why does this work?

The fast pointer travels twice as fast as the slow pointer.

Therefore, when fast has travelled through the entire list, slow has travelled approximately half the list.

This naturally finds the middle without counting nodes first.

### Important observation

Starting both pointers at `head` is important for this implementation.

It also ensures that an even-length list returns the SECOND middle node.

---

## 3. Visual Dry Run 1 — Odd Number of Nodes

### Input

`1 → 2 → 3 → 4 → 5 → null`

Number of nodes = 5

Expected middle = 3

### Initial State

```text
HEAD
 |
 v
[1] → [2] → [3] → [4] → [5] → null
  ↑
  |
 slow, fast
```

Both pointers start at node 1.

### Iteration 1

Movement:

- Slow: 1 → 2
- Fast: 1 → 3

```text
[1] → [2] → [3] → [4] → [5] → null
       ↑     ↑
       |     |
      slow  fast
```

### Iteration 2

Movement:

- Slow: 2 → 3
- Fast: 3 → 5

```text
[1] → [2] → [3] → [4] → [5] → null
              ↑           ↑
              |           |
             slow        fast
```

### Next loop condition

`fast != null` → true

`fast.next != null` → false

The loop stops.

### Final State

```text
[1] → [2] → [3] → [4] → [5] → null
              ↑
              |
             slow
```

Return `slow`.

**Answer: 3 → 4 → 5**

---

## 4. Visual Dry Run 2 — Even Number of Nodes

### Input

`10 → 20 → 30 → 40 → 50 → 60 → null`

Number of nodes = 6

Expected middle = 40 (second middle)

### Initial State

```text
[10] → [20] → [30] → [40] → [50] → [60] → null
  ↑
  |
 slow, fast
```

### Iteration 1

Movement:

- Slow: 10 → 20
- Fast: 10 → 30

```text
[10] → [20] → [30] → [40] → [50] → [60] → null
        ↑      ↑
        |      |
       slow   fast
```

### Iteration 2

Movement:

- Slow: 20 → 30
- Fast: 30 → 50

```text
[10] → [20] → [30] → [40] → [50] → [60] → null
                ↑              ↑
                |              |
               slow           fast
```

### Iteration 3

Movement:

- Slow: 30 → 40
- Fast: 50 → null

```text
[10] → [20] → [30] → [40] → [50] → [60] → null
                       ↑                     ↑
                       |                     |
                      slow                  fast
```

### Next loop condition

`fast != null` → false

The loop stops.

### Final State

```text
[10] → [20] → [30] → [40] → [50] → [60] → null
                       ↑
                       |
                      slow
```

Return `slow`.

**Answer: 40 → 50 → 60**

Important:
The two middle nodes are 30 and 40.
Our approach correctly returns 40, the second middle.

---

## 5. Visual Dry Run 3 — Only Two Nodes

### Input

`7 → 9 → null`

Number of nodes = 2

Expected middle = 9

### Initial State

```text
[7] → [9] → null
 ↑
 |
slow, fast
```

### Iteration 1

Movement:

- Slow: 7 → 9
- Fast: 7 → null

```text
[7] → [9] → null
        ↑     ↑
        |     |
       slow  fast
```

### Next loop condition

`fast != null` → false

The loop stops.

### Final State

```text
[7] → [9] → null
        ↑
        |
       slow
```

Return `slow`.

**Answer: 9**

---

## 6. Dry Run Summary Table

| Input | Nodes | Slow's final position | Output |
|---|---:|---:|---|
| 1 → 2 → 3 → 4 → 5 | 5 | 3 | 3 → 4 → 5 |
| 10 → 20 → 30 → 40 → 50 → 60 | 6 | 40 | 40 → 50 → 60 |
| 7 → 9 | 2 | 9 | 9 |

---

## 7. Two-Pass vs Slow-Fast Comparison

| Feature | Two-Pass | Slow-Fast |
|---|---|---|
| Traversals | 2 | 1 |
| Counts nodes first | Yes | No |
| Extra variables | Counter and pointer | Two pointers |
| Time complexity | O(n) | O(n) |
| Space complexity | O(1) | O(1) |
| Preferred approach | Alternative | Optimal practical approach |

Both have O(n) time complexity, but Slow-Fast is preferred because it finds the middle in a single traversal without first counting the nodes.

---

## 8. Edge Cases to Revise

| Case | Input | Expected middle |
|---|---|---|
| Single node | 1 | 1 |
| Two nodes | 1 → 2 | 2 |
| Three nodes | 1 → 2 → 3 | 2 |
| Four nodes | 1 → 2 → 3 → 4 | 3 |
| Five nodes | 1 → 2 → 3 → 4 → 5 | 3 |
| Six nodes | 1 → 2 → 3 → 4 → 5 → 6 | 4 |

---

## 9. Important Interview Points

1. The technique used is Slow and Fast Pointers.
2. Slow moves one step; fast moves two steps.
3. Both pointers start at head.
4. The loop condition must check both `fast` and `fast.next`.
5. Returning slow gives the middle node.
6. For even-length lists, this initialization and loop condition return the second middle.
7. We do not need to calculate the list length.

### Complexity

- Time: O(n)
- Auxiliary Space: O(1)

---

## 10. Revision Checklist

- [ ] Can explain why two pointers move at different speeds.
- [ ] Can explain why slow reaches the middle.
- [ ] Can identify the second middle in an even-length list.
- [ ] Can write the loop condition without looking at notes.
- [ ] Can solve the problem using the two-pass approach.
- [ ] Can solve the problem using slow-fast pointers independently.
- [ ] Can explain time and space complexity in an interview.

