
# 19 - Remove Nth Node From End of List

## 1. Problem Understanding

Given a linked list, remove the nth node from the end and return the modified linked list.

### Example

Input:

```text
1 → 2 → 3 → 4 → 5
n = 2
```

Count from the end:

```text
5th   4th   3rd   2nd   1st
 1     2     3     4     5
```

The second node from the end is 4.

After removing node 4:

```text
1 → 2 → 3 → 5 → null
```

Output:

`[1, 2, 3, 5]`

### Important observation

We are counting from the END, not from the beginning.

The node to delete is:

`size - n`

when using a zero-based index from the beginning.

---

## 2. Important Logic — One-Pass Approach

### Pattern: Two Pointers + Dummy Node

We use three important references:

| Reference | Purpose |
|---|---|
| dummy | Node before the original head |
| fast | Maintains a gap of n nodes from slow |
| slow | Eventually reaches the node before the target |

### Main idea

1. Create a dummy node before head.
2. Start fast and slow at dummy.
3. Move fast n steps forward.
4. Move both pointers one step at a time.
5. Stop when fast.next becomes null.
6. Slow is now immediately before the node to delete.
7. Skip that node.
8. Return dummy.next.

### Why do we need the dummy node?

Consider:

```text
1 → 2 → 3 → 4 → 5
```

What happens if we need to remove node 1?

There is no previous node before node 1.

Without a dummy node, we need a separate condition to update head.

With a dummy node:

```text
dummy → 1 → 2 → 3 → 4 → 5
```

Now node 1 also has a predecessor.

We can use the same deletion logic for every node.

### Why do we move fast n steps?

We need slow to stop immediately before the target node.

Moving fast n steps ahead creates the required gap between the pointers.

After that, both pointers move at the same speed.

When fast reaches the last node, slow reaches the predecessor of the target.

### Important condition

```java
while (fast.next != null)
```

We stop when fast reaches the last node, not when it becomes null.

This ensures slow is at the node BEFORE the target.

---

## 3. Visual Dry Run 1 — Remove a Middle Node

### Input

```text
1 → 2 → 3 → 4 → 5 → null
n = 2
```

Expected output:

```text
1 → 2 → 3 → 5 → null
```

Target node = 4.

### Step 1: Create Dummy Node

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
  ↑
  |
slow, fast
```

Both pointers start at dummy.

### Step 2: Move Fast n Steps

Here n = 2.

#### Movement 1

Fast:

`dummy → 1`

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
          ↑
         fast
  ↑
 slow
```

#### Movement 2

Fast:

`1 → 2`

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
  ↑     |    ↑
 slow   |   fast
        |
```

Current positions:

- Slow = dummy
- Fast = node 2

The gap is 2 nodes.

### Step 3: Move Both Pointers

Condition:

`fast.next != null`

#### Iteration 1

- Slow: dummy → 1
- Fast: 2 → 3

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
          ↑       ↑
          |       |
         slow    fast
```

#### Iteration 2

- Slow: 1 → 2
- Fast: 3 → 4

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
               ↑       ↑
               |       |
              slow    fast
```

#### Iteration 3

- Slow: 2 → 3
- Fast: 4 → 5

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
                    ↑       ↑
                    |       |
                   slow    fast
```

Now:

`fast.next == null`

The loop stops.

### Step 4: Identify the Target

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
                    ↑
                   slow
```

Slow points to node 3.

The target is:

`slow.next = node 4`

### Step 5: Delete the Target

Before:

```text
3 → 4 → 5
```

Update:

`slow.next = slow.next.next`

After:

```text
3 ─────────→ 5
```

Complete linked list:

```text
dummy → 1 → 2 → 3 → 5 → null
```

### Final Output

`[1, 2, 3, 5]`

---

## 4. Visual Dry Run 2 — Remove the Head Node

### Input

```text
1 → 2 → 3 → 4 → 5 → null
n = 5
```

Expected output:

```text
2 → 3 → 4 → 5 → null
```

Target node = 1.

### Step 1: Create Dummy Node

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
  ↑
  |
slow, fast
```

### Step 2: Move Fast n Steps

n = 5.

Fast moves:

```text
dummy → 1 → 2 → 3 → 4 → 5 → null
                              ↑
                             fast
  ↑
 slow
```

Current positions:

- Slow = dummy
- Fast = node 5

### Step 3: Check the Loop Condition

`fast.next != null`

Here:

`fast.next == null`

The condition is false.

Therefore, the second loop does not execute.

Slow remains at dummy.

### Step 4: Delete the Head

Before:

```text
dummy → 1 → 2 → 3 → 4 → 5
          ↑
       target
```

Update:

`slow.next = slow.next.next`

After:

```text
dummy ─────→ 2 → 3 → 4 → 5 → null
```

### Final Output

`[2, 3, 4, 5]`

### Important observation

This is why we need the dummy node.

Even though the original head is deleted, we can return:

`dummy.next`

The new head is node 2.

---

## 5. Visual Dry Run 3 — Remove the Last Node

### Input

```text
10 → 20 → 30 → 40 → 50 → null
n = 1
```

Expected output:

```text
10 → 20 → 30 → 40 → null
```

Target node = 50.

### Step 1: Create Dummy Node

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
  ↑
  |
slow, fast
```

### Step 2: Move Fast n Steps

n = 1.

Fast moves:

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
          ↑
         fast
  ↑
 slow
```

Current positions:

- Slow = dummy
- Fast = node 10

### Step 3: Move Both Pointers

#### Iteration 1

- Slow: dummy → 10
- Fast: 10 → 20

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
          ↑       ↑
         slow    fast
```

#### Iteration 2

- Slow: 10 → 20
- Fast: 20 → 30

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
               ↑       ↑
              slow    fast
```

#### Iteration 3

- Slow: 20 → 30
- Fast: 30 → 40

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
                    ↑       ↑
                   slow    fast
```

#### Iteration 4

- Slow: 30 → 40
- Fast: 40 → 50

```text
dummy → 10 → 20 → 30 → 40 → 50 → null
                         ↑       ↑
                        slow    fast
```

Now fast is at node 50.

`fast.next == null`

The loop stops.

### Step 4: Delete the Last Node

Slow points to node 40.

Target:

`slow.next = node 50`

Update:

`slow.next = slow.next.next`

Since node 50's next is null:

```text
dummy → 10 → 20 → 30 → 40 → null
```

### Final Output

`[10, 20, 30, 40]`

---

## 6. Pointer Movement Summary

| Example | n | Initial fast after n steps | Final slow | Deleted node |
|---|---:|---|---|---|
| Middle removal | 2 | Node 2 | Node 3 | Node 4 |
| Head removal | 5 | Node 5 | Dummy | Node 1 |
| Tail removal | 1 | Node 10 | Node 40 | Node 50 |

---

## 7. Important Logic — Two-Pass Approach

The alternative approach uses counting.

### Step 1: Count the nodes

Example:

```text
1 → 2 → 3 → 4 → 5
```

Total size = 5.

### Step 2: Calculate the target index

Formula:

`index = size - n`

For n = 2:

`index = 5 - 2 = 3`

Zero-based indexing:

| Index | Node |
|---:|---:|
| 0 | 1 |
| 1 | 2 |
| 2 | 3 |
| 3 | 4 |
| 4 | 5 |

Target node = 4.

### Step 3: Find the predecessor

Start from dummy and move 3 steps.

```text
dummy → 1 → 2 → 3 → 4 → 5
                    ↑
                 previous
```

### Step 4: Skip the target

```text
3 → 4 → 5
```

After deletion:

```text
3 → 5
```

### Final result

```text
1 → 2 → 3 → 5
```

---

## 8. Two Approaches Comparison

| Feature | Two-Pass | One-Pass |
|---|---|---|
| Traversals | 2 | 1 |
| Count required | Yes | No |
| Uses dummy | Yes | Yes |
| Uses two pointers | No | Yes |
| Time | O(n) | O(n) |
| Auxiliary space | O(1) | O(1) |

### Which is preferred?

Both approaches have O(n) time and O(1) auxiliary space.

The one-pass approach is preferred because it avoids a separate counting traversal.

---

## 9. Edge Cases to Revise

| Case | Input | n | Output |
|---|---|---:|---|
| Single node | 1 | 1 | Empty |
| Two nodes | 1 → 2 | 1 | 1 |
| Two nodes | 1 → 2 | 2 | 2 |
| Remove head | 1 → 2 → 3 | 3 | 2 → 3 |
| Remove tail | 1 → 2 → 3 | 1 | 1 → 2 |
| Remove middle | 1 → 2 → 3 → 4 → 5 | 2 | 1 → 2 → 3 → 5 |

---

## 10. Common Mistakes

- [ ] Moving fast n - 1 steps instead of n when both start at dummy.
- [ ] Using fast != null instead of fast.next != null in the second loop.
- [ ] Returning head instead of dummy.next.
- [ ] Deleting slow instead of slow.next.
- [ ] Forgetting that slow must stop immediately before the target.
- [ ] Forgetting that n is counted from the end.
- [ ] Forgetting to handle deletion of the original head.

---

## 11. Interview Explanation

I use a dummy node and two pointers.

Both pointers start at the dummy node. First, I move the fast pointer n steps ahead to establish a gap of n nodes.

Then I move both pointers one step at a time until fast reaches the last node.

At that point, slow is immediately before the node that needs to be deleted.

I skip that node by updating slow.next and return dummy.next.

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

---

## 12. LC 876 vs LC 19 — Pointer Pattern Difference

| Feature | LC 876 | LC 19 |
|---|---|---|
| Problem | Middle of Linked List | Remove Nth From End |
| Pattern | Slow and Fast | Slow and Fast + Dummy |
| Initial pointers | head | dummy |
| Fast movement | 2 steps | Initially n steps, then 1 |
| Slow movement | 1 step | 1 step |
| Goal | Find middle | Find predecessor of target |
| Return | Middle node | Modified head |

### Remember

LC 876:

```text
Fast moves 2 steps.
Slow moves 1 step.
Find the middle.
```

LC 19:

```text
Fast first moves n steps.
Then both move 1 step.
Find the node before the target.
```

---

## 13. Revision Checklist

- [ ] Explain why the dummy node is required.
- [ ] Explain why fast moves n steps initially.
- [ ] Explain why both pointers move one step afterward.
- [ ] Identify why the loop condition uses fast.next.
- [ ] Identify the predecessor of the target node.
- [ ] Remove the head without a separate condition.
- [ ] Remove the last node.
- [ ] Remove a middle node.
- [ ] Explain the two-pass approach.
- [ ] Write the one-pass solution independently.
- [ ] Explain time and space complexity.


