
# LeetCode 23 – Merge k Sorted Lists

## 1. Problem Understanding

Given an array containing `k` sorted linked lists, merge all of them into one sorted linked list.

### Input

```text
lists = [
    1 → 4 → 5,
    1 → 3 → 4,
    2 → 6
]
```

### Output

```text
1 → 1 → 2 → 3 → 4 → 4 → 5 → 6
```

### Important Terms

| Term | Meaning |
|---|---|
| k | Number of linked lists |
| N | Total number of nodes across all lists |
| start | Starting index of the current group |
| end | Ending index of the current group |
| mid | Middle index used to divide the group |
| left | Merged result of the left half |
| right | Merged result of the right half |
| dummy | Placeholder node for building a merged list |
| curr | Last node of the merged result |

---

# 2. Main Logic – Divide and Conquer

The main idea is:

**Divide → Merge → Combine**

Instead of merging all lists one by one, divide the array into smaller groups.

Merge smaller groups first and then combine their results.

### Example

Initially:

```text
lists = [L0, L1, L2, L3]
```

Divide:

```text
           [L0, L1, L2, L3]
                   |
            --------------
            |            |
          [L0,L1]      [L2,L3]
            |            |
          -------      -------
          |     |      |     |
         [L0]  [L1]   [L2]  [L3]
```

Now merge from the bottom:

```text
         [L0]          [L1]
            \          /
             \        /
              Merge
                |
              [L0,L1]


         [L2]          [L3]
            \          /
             \        /
              Merge
                |
              [L2,L3]
```

Finally:

```text
          [L0,L1]       [L2,L3]
               \         /
                \       /
                 Merge
                   |
             Final Sorted List
```

The important observation:

We are not merging four lists individually from left to right.

We merge pairs of lists first and then merge the pair results.

---

# 3. Understanding the Recursive Division

For four lists:

```text
Index:  0   1   2   3
       [L0][L1][L2][L3]
```

First recursive call:

```text
start = 0
end   = 3

mid = 0 + (3 - 0) / 2
mid = 1
```

Divide:

```text
Left:  indices 0 to 1
Right: indices 2 to 3
```

Then divide again:

```text
Left side:
indices 0 to 1

mid = 0

[L0] [L1]
```

```text
Right side:
indices 2 to 3

mid = 2

[L2] [L3]
```

### Base Condition

```java
if (start == end) {
    return lists[start];
}
```

When a group contains only one list, there is nothing to merge.

Return that list directly.

### Important Point

The recursive function does not directly merge every individual node.

It divides the ARRAY OF LISTS and uses `mergeTwoLists()` to combine the sorted linked-list results.

---

# 4. Understanding the Merge Operation

The divide-and-conquer approach depends on the previously learned problem:

**LeetCode 21 – Merge Two Sorted Lists**

Suppose:

```text
Left:
1 → 4 → 5

Right:
2 → 3 → 6
```

Compare the current nodes:

```text
1 vs 2 → Select 1
4 vs 2 → Select 2
4 vs 3 → Select 3
4 vs 6 → Select 4
5 vs 6 → Select 5
```

Attach the remaining 6.

Final:

```text
1 → 2 → 3 → 4 → 5 → 6
```

This operation is repeated at every merge level.

---

# 5. Visual Dry Runs

## Dry Run 1 – Four Lists (Complete Divide and Conquer Execution)

This is the standard example and demonstrates the entire recursive process.

### Input

```text
L0 = 1 → 4 → 5

L1 = 1 → 3 → 4

L2 = 2 → 6

L3 = 0 → 7
```

Expected output:

```text
0 → 1 → 1 → 2 → 3 → 4 → 4 → 5 → 6 → 7
```

### STEP 1 – Initial Division

```text
Indices:

  0       1       2       3
┌─────┐ ┌─────┐ ┌─────┐ ┌─────┐
│ L0  │ │ L1  │ │ L2  │ │ L3  │
└─────┘ └─────┘ └─────┘ └─────┘

start = 0
end   = 3
mid   = 1
```

Divide into:

```text
LEFT                  RIGHT

[L0, L1]              [L2, L3]
```

### STEP 2 – Divide Left Half

```text
[L0, L1]

start = 0
end   = 1
mid   = 0
```

Divide:

```text
[L0]       [L1]
```

Both contain one list.

Base condition is reached.

Return:

```text
L0 = 1 → 4 → 5

L1 = 1 → 3 → 4
```

### STEP 3 – Merge L0 and L1

Compare the two lists.

```text
L0: 1 → 4 → 5
L1: 1 → 3 → 4
```

| Comparison | Selected node | Result so far |
|---|---:|---|
| 1 vs 1 | L1's 1 | 1 |
| 1 vs 3 | L0's 1 | 1 → 1 |
| 4 vs 3 | L1's 3 | 1 → 1 → 3 |
| 4 vs 4 | L1's 4 | 1 → 1 → 3 → 4 |
| 4 vs null | Remaining L0 | 1 → 1 → 3 → 4 → 4 → 5 |

Result:

```text
LEFT MERGED:

1 → 1 → 3 → 4 → 4 → 5
```

### STEP 4 – Divide Right Half

```text
[L2, L3]

start = 2
end   = 3
mid   = 2
```

Divide:

```text
[L2]       [L3]
```

Base condition is reached.

Return:

```text
L2 = 2 → 6

L3 = 0 → 7
```

### STEP 5 – Merge L2 and L3

Compare:

```text
L2: 2 → 6

L3: 0 → 7
```

| Comparison | Selected node | Result so far |
|---|---:|---|
| 2 vs 0 | 0 | 0 |
| 2 vs 7 | 2 | 0 → 2 |
| 6 vs 7 | 6 | 0 → 2 → 6 |
| null vs 7 | Remaining 7 | 0 → 2 → 6 → 7 |

Result:

```text
RIGHT MERGED:

0 → 2 → 6 → 7
```

### STEP 6 – Final Merge

Now we have only two merged lists.

```text
LEFT:
1 → 1 → 3 → 4 → 4 → 5

RIGHT:
0 → 2 → 6 → 7
```

Compare their current values:

| Step | Left value | Right value | Selected | Result |
|---|---:|---:|---:|---|
| 1 | 1 | 0 | 0 | 0 |
| 2 | 1 | 2 | 1 | 0 → 1 |
| 3 | 1 | 2 | 1 | 0 → 1 → 1 |
| 4 | 3 | 2 | 2 | 0 → 1 → 1 → 2 |
| 5 | 3 | 6 | 3 | 0 → 1 → 1 → 2 → 3 |
| 6 | 4 | 6 | 4 | 0 → 1 → 1 → 2 → 3 → 4 |
| 7 | 4 | 6 | 4 | 0 → 1 → 1 → 2 → 3 → 4 → 4 |
| 8 | 5 | 6 | 5 | 0 → 1 → 1 → 2 → 3 → 4 → 4 → 5 |

Left list becomes empty.

Attach the remaining right list:

```text
6 → 7
```

### FINAL RESULT

```text
0 → 1 → 1 → 2 → 3 → 4 → 4 → 5 → 6 → 7
```

### Complete Recursion Tree

```text
                    [L0,L1,L2,L3]
                           |
                 -------------------
                 |                 |
              [L0,L1]           [L2,L3]
                 |                 |
              -------           -------
              |     |           |     |
             [L0]  [L1]        [L2]  [L3]
              |     |           |     |
              -------           -------
                 |                 |
               MERGE             MERGE
                 |                 |
          [1,1,3,4,4,5]       [0,2,6,7]
                 \                 /
                  \               /
                   ----- MERGE ---
                           |
                  [0,1,1,2,3,4,4,5,6,7]
```

**What this dry run teaches:**

- Recursive division happens before merging.
- Single-list groups are returned directly.
- Pairs are merged first.
- The final merge combines the two larger sorted lists.

---

## Dry Run 2 – Three Lists (Unequal Number of Lists)

This example is important because the number of lists is odd.

### Input

```text
L0 = 1 → 5

L1 = 2 → 4

L2 = 3 → 6
```

Expected output:

```text
1 → 2 → 3 → 4 → 5 → 6
```

### STEP 1 – Initial Division

```text
Index:

  0       1       2
┌─────┐ ┌─────┐ ┌─────┐
│ L0  │ │ L1  │ │ L2  │
└─────┘ └─────┘ └─────┘

start = 0
end   = 2

mid = 0 + (2 - 0) / 2
mid = 1
```

Divide:

```text
LEFT             RIGHT

[L0, L1]          [L2]
```

Notice that the right half contains only one list.

### STEP 2 – Divide Left Half

```text
[L0, L1]

start = 0
end   = 1
mid   = 0
```

Divide:

```text
[L0]      [L1]
```

Both reach the base condition.

Return:

```text
L0 = 1 → 5

L1 = 2 → 4
```

### STEP 3 – Merge L0 and L1

| Comparison | Selected | Result |
|---|---:|---|
| 1 vs 2 | 1 | 1 |
| 5 vs 2 | 2 | 1 → 2 |
| 5 vs 4 | 4 | 1 → 2 → 4 |
| 5 vs null | Remaining 5 | 1 → 2 → 4 → 5 |

Left merged result:

```text
1 → 2 → 4 → 5
```

### STEP 4 – Right Half

The right half has only one list:

```text
L2 = 3 → 6
```

It is returned directly.

No merging is required.

### STEP 5 – Final Merge

Now merge:

```text
LEFT:
1 → 2 → 4 → 5

RIGHT:
3 → 6
```

| Comparison | Selected | Result |
|---|---:|---|
| 1 vs 3 | 1 | 1 |
| 2 vs 3 | 2 | 1 → 2 |
| 4 vs 3 | 3 | 1 → 2 → 3 |
| 4 vs 6 | 4 | 1 → 2 → 3 → 4 |
| 5 vs 6 | 5 | 1 → 2 → 3 → 4 → 5 |
| null vs 6 | Remaining 6 | 1 → 2 → 3 → 4 → 5 → 6 |

### FINAL RESULT

```text
1 → 2 → 3 → 4 → 5 → 6
```

### What this dry run teaches

- The two halves do not need to have the same number of lists.
- For three lists, the left half can contain two lists and the right half one list.
- The base condition handles a single-list group.
- The final merge still works exactly the same way.

---

## Dry Run 3 – Min Heap Approach (Different Execution Strategy)

This dry run helps distinguish the heap approach from divide and conquer.

### Input

```text
L0 = 1 → 4

L1 = 2 → 5

L2 = 3 → 6
```

Expected output:

```text
1 → 2 → 3 → 4 → 5 → 6
```

### STEP 1 – Insert First Node of Each List

Insert the first node from every list.

```text
L0 → 1
L1 → 2
L2 → 3
```

Min heap:

```text
       1
      / \
     2   3
```

The smallest value is always available at the top.

### STEP 2 – Remove Minimum

Remove 1.

Attach it to the result.

Since node 1 has a next node (4), insert 4 into the heap.

Heap now contains:

```text
       2
      / \
     3   4
```

Result:

```text
1
```

### STEP 3 – Remove Minimum

Remove 2.

Insert its next node 5.

Heap:

```text
       3
      / \
     4   5
```

Result:

```text
1 → 2
```

### STEP 4 – Remove Minimum

Remove 3.

Insert its next node 6.

Heap:

```text
       4
      / \
     5   6
```

Result:

```text
1 → 2 → 3
```

### STEP 5 – Remove Minimum

Remove 4.

It has no next node.

Heap:

```text
       5
       |
       6
```

Result:

```text
1 → 2 → 3 → 4
```

### STEP 6 – Remove Minimum

Remove 5.

It has no next node.

Heap:

```text
6
```

Result:

```text
1 → 2 → 3 → 4 → 5
```

### STEP 7 – Remove Minimum

Remove 6.

Heap becomes empty.

Result:

```text
1 → 2 → 3 → 4 → 5 → 6
```

### Final Output

```text
1 → 2 → 3 → 4 → 5 → 6
```

### What this dry run teaches

- The heap contains at most one available node from each list.
- We always remove the smallest available node.
- After removing a node, we insert its next node from the same list.
- Unlike divide and conquer, the heap approach does not recursively merge pairs.

---

# 6. Important Difference Between the Approaches

## Sequential Merging

```text
L0 + L1 = R1

R1 + L2 = R2

R2 + L3 = Final
```

One large merged list keeps growing.

## Divide and Conquer

```text
L0 + L1 = R1

L2 + L3 = R2

R1 + R2 = Final
```

Pairs are merged first.

## Min Heap

```text
Insert first nodes

Repeatedly:
    Remove smallest node
    Add its next node
    Attach smallest node to result
```

## Array + Sorting

```text
Collect all values
       |
       v
Store in ArrayList
       |
       v
Sort all values
       |
       v
Build new linked list
```

---

# 7. Complexity Analysis

Let:

- `k` = number of linked lists.
- `N` = total number of nodes.

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Sequential merging | O(N × k) | O(1) |
| Divide and conquer | O(N log k) | O(log k) |
| Min Heap | O(N log k) | O(k) |
| Array + sorting | O(N log N) | O(N) |

### Why Divide and Conquer Takes O(N log k)

For `k = 8`:

```text
Level 0: 8 lists
Level 1: 4 groups
Level 2: 2 groups
Level 3: 1 group
```

Number of division levels:

```text
log2(8) = 3
```

At each merge level, all N nodes are processed.

Therefore:

```text
Total work = N × log k

Time = O(N log k)
```

### Why Auxiliary Space Is O(log k)

The recursive function divides the list-array into two halves.

For eight lists, the maximum recursion depth is approximately:

```text
8 → 4 → 2 → 1
```

Only one recursive path needs to be active at a time to reach the deepest call.

Therefore, recursion stack space is:

```text
O(log k)
```

The merge operation itself uses a constant number of pointers.

---

# 8. Important Things to Remember

### 1. Why use Divide and Conquer?

It avoids repeatedly merging a large result with one small list.

### 2. Why use `start == end`?

One list cannot be divided further. Return it directly.

### 3. Why calculate mid this way?

```java
int mid = start + (end - start) / 2;
```

It avoids potential integer overflow from adding `start + end`.

### 4. Why reuse `mergeTwoLists()`?

Each recursive half produces a sorted linked list.

The existing merge-two-sorted-lists algorithm can combine those results.

### 5. Why use a dummy node?

It simplifies building the merged linked list without separately handling the first node.

### 6. Why is the result sorted?

Both input lists to every merge operation are sorted. Selecting the smaller current node maintains sorted order.

---

# 9. Common Mistakes

- Forgetting to check whether `lists` is null or empty.
- Using the wrong `mid` calculation.
- Forgetting to recursively process both halves.
- Returning `left` or `right` instead of merging them.
- Forgetting the base condition.
- Confusing `k` (number of lists) with `N` (total nodes).
- Forgetting to attach remaining nodes in `mergeTwoLists()`.
- Forgetting to insert the next node after removing a node from the heap.
- Not understanding that recursion stack space is separate from merge pointer space.

---

# 10. Interview Explanation

"I use a divide-and-conquer approach to merge k sorted linked lists.

First, I recursively divide the array of linked lists into two halves until each group contains only one list.

Then I merge the two resulting sorted linked lists using the standard merge-two-sorted-lists algorithm.

This process continues until all lists are combined into one sorted linked list.

At each level, all N nodes are processed, and there are log k levels.

Therefore, the time complexity is O(N log k), and the auxiliary space complexity is O(log k) due to the recursion stack."

---

# 11. Revision Checklist

- [ ] Understand the meaning of k and N.
- [ ] Understand sequential merging.
- [ ] Understand divide and conquer.
- [ ] Understand the recursion tree.
- [ ] Understand the base condition `start == end`.
- [ ] Understand how mid is calculated.
- [ ] Understand how left and right results are merged.
- [ ] Understand the merge-two-lists operation.
- [ ] Understand the min heap approach.
- [ ] Understand why heap size is at most k.
- [ ] Understand O(N log k) time complexity.
- [ ] Understand O(log k) recursion space.
- [ ] Solve the four-list example without notes.
- [ ] Solve an odd-number-of-lists example.
- [ ] Explain divide and conquer in an interview.

---

# 12. Related LeetCode Problems

| Problem | Concept |
|---|---|
| LC 21 – Merge Two Sorted Lists | Two-pointer merging |
| LC 148 – Sort List | Linked-list merge sort |
| LC 88 – Merge Sorted Array | Two-pointer merging |
| LC 215 – Kth Largest Element | Heap / Priority Queue |
| LC 23 – Merge k Sorted Lists | Divide and conquer + heap |

---

