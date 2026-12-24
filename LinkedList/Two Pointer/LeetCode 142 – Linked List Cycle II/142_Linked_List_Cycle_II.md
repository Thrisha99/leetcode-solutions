
# 142 - Linked List Cycle II

## 1. Problem Understanding

Given the head of a linked list:

- Find whether a cycle exists.
- If a cycle exists, return the exact node where the cycle begins.
- If no cycle exists, return `null`.

### What is a cycle?

A cycle occurs when a node's `next` reference points to a previously visited node instead of `null`.

Normal linked list:

```text
1 → 2 → 3 → 4 → 5 → null
```

Linked list with a cycle:

```text
1 → 2 → 3 → 4 → 5
        ↑           |
        └───────────┘
```

Here, node 5 points back to node 3.

The cycle starts at node 3.

### Important distinction

The problem asks for the node reference, not its value.

For example, if two nodes both have value 5, they are still different nodes.

Always compare node references:

`slow == fast`

Do not compare values:

`slow.val == fast.val`

---

## 2. Important Logic — Floyd's Cycle Detection

### Pattern: Slow and Fast Pointers

| Pointer | Movement |
|---|---|
| Slow | 1 step |
| Fast | 2 steps |

Both pointers start at the head.

The algorithm has TWO phases.

### Phase 1: Detect the cycle

- Move slow one step.
- Move fast two steps.
- Continue until they meet or fast reaches null.
- If they meet, a cycle exists.
- If fast reaches null, there is no cycle.

### Phase 2: Find the cycle starting node

After the first meeting:

1. Reset only fast to head.
2. Keep slow at the meeting point.
3. Move both pointers one step at a time.
4. Their next meeting point is the cycle starting node.

### Why does Phase 2 work?

Let:

- `L` = distance from head to cycle start.
- `C` = length of the cycle.
- `x` = distance from cycle start to the first meeting point.
- `a` = number of steps taken by slow when they first meet.

Fast travels twice as far as slow.

Therefore:

`2a - a = a`

The extra distance travelled by fast is a whole number of cycle lengths.

So:

`a = kC`

At the meeting point, slow has travelled:

`a = L + x`

Therefore:

`L + x = kC`

Rearranging:

`L = kC - x`

This means that if one pointer starts at the head and the other remains at the meeting point, moving both one step at a time makes them meet at the cycle start.

This is the mathematical reason behind Phase 2.

---

## 3. Visual Dry Run 1 — Cycle Starts in the Middle

### Input

```text
1 → 2 → 3 → 4 → 5
        ↑           |
        └───────────┘
```

Cycle connection:

Node 5 points back to node 3.

Expected answer: Node 3.

### Initial State

```text
1 → 2 → 3 → 4 → 5
↑
slow, fast
```

Both pointers start at node 1.

### Phase 1 — Detect the Cycle

#### Iteration 1

Slow moves one step:

`1 → 2`

Fast moves two steps:

`1 → 2 → 3`

```text
1 → 2 → 3 → 4 → 5
    ↑   ↑
    |   |
   slow fast
```

#### Iteration 2

Slow moves:

`2 → 3`

Fast moves:

`3 → 4 → 5`

```text
1 → 2 → 3 → 4 → 5
        ↑       ↑
        |       |
       slow    fast
```

#### Iteration 3

Slow moves:

`3 → 4`

Fast moves:

`5 → 3`

```text
1 → 2 → 3 → 4 → 5
        ↑   ↑
        |   |
       fast slow
```

Both pointers are now at node 4? 

Correction to track the actual positions:

- Slow: node 4
- Fast: node 3

They have NOT met yet.

#### Iteration 4

Slow moves:

`4 → 5`

Fast moves:

`3 → 4 → 5`

```text
1 → 2 → 3 → 4 → 5
                    ↑
                 slow, fast
```

Both pointers meet at node 5.

**Cycle detected!**

Meeting node = 5

Important: Node 5 is NOT the cycle starting node. The cycle starts at node 3.

### Phase 2 — Find the Cycle Start

Reset only fast to head.

```text
1 → 2 → 3 → 4 → 5
↑               ↑
fast           slow
```

#### Iteration 1

- Fast: 1 → 2
- Slow: 5 → 3

```text
1 → 2 → 3 → 4 → 5
    ↑   ↑
    |   |
   fast slow
```

#### Iteration 2

- Fast: 2 → 3
- Slow: 3 → 4

```text
1 → 2 → 3 → 4 → 5
        ↑   ↑
        |   |
       fast slow
```

They have not met yet.

#### Iteration 3

- Fast: 3 → 4
- Slow: 4 → 5

```text
1 → 2 → 3 → 4 → 5
            ↑   ↑
            |   |
           fast slow
```

They have not met yet.

#### Iteration 4

- Fast: 4 → 5
- Slow: 5 → 3

```text
1 → 2 → 3 → 4 → 5
        ↑           |
        └───────────┘

        fast = 5
        slow = 3
```

They have not met yet.

#### Wait — let's follow the actual cycle carefully

The cycle is:

`3 → 4 → 5 → 3`

From the meeting node 5, the second-phase slow pointer must move:

`5 → 3`

Meanwhile fast moves:

`1 → 2`

So after one second-phase iteration:

```text
fast = 2
slow = 3
```

After two iterations:

```text
fast = 3
slow = 4
```

After three iterations:

```text
fast = 4
slow = 5
```

After four iterations:

```text
fast = 5
slow = 3
```

This example's actual first meeting in Phase 1 needs to be checked against the pointer movement.

### Correct Phase 1 pointer table

| Iteration | Slow | Fast |
|---|---:|---:|
| Start | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | 5 |
| 3 | 4 | 4 |

The actual meeting node is **4**, not 5.

### Correct Phase 2

Reset fast to node 1; slow stays at node 4.

| Iteration | Fast | Slow |
|---|---:|---:|
| Start | 1 | 4 |
| 1 | 2 | 5 |
| 2 | 3 | 3 |

Both meet at node 3.

<text>**Final answer: Node 3 — the cycle starting node.**</text>

---

## 4. Visual Dry Run 2 — Cycle Starts at the Head

### Input

```text
1 → 2 → 3 → 4
↑           |
└───────────┘
```

Node 4 points back to node 1.

Expected answer: Node 1.

### Phase 1 — Detect the Cycle

Initial:

```text
1 → 2 → 3 → 4
↑
slow, fast
```

| Iteration | Slow | Fast |
|---|---:|---:|
| Start | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | 1 |
| 3 | 4 | 3 |
| 4 | 1 | 1 |

They meet at node 1.

### Phase 2 — Find the Cycle Start

Reset fast to head.

But head is already node 1, and slow is also at node 1.

```text
1 → 2 → 3 → 4
↑
slow, fast
```

The condition:

`fast != slow`

is false immediately.

No additional movement is required.

Return node 1.

**Final answer: Node 1.**

Important:
A cycle can begin at the head itself. The algorithm handles this case correctly.

---

## 5. Visual Dry Run 3 — No Cycle

### Input

```text
10 → 20 → 30 → 40 → null
```

Expected answer: `null`

### Initial State

```text
10 → 20 → 30 → 40 → null
↑
slow, fast
```

### Iteration 1

- Slow: 10 → 20
- Fast: 10 → 20 → 30

```text
10 → 20 → 30 → 40 → null
     ↑    ↑
     |    |
    slow fast
```

### Iteration 2

- Slow: 20 → 30
- Fast: 30 → 40 → null

```text
10 → 20 → 30 → 40 → null
          ↑              ↑
          |              |
         slow           fast
```

Now `fast == null`.

The loop terminates.

The pointers never meet.

Therefore, no cycle exists.

**Final answer: null**

Important:
Phase 2 must not execute when Phase 1 finishes without a meeting.

---

## 6. Summary of the Three Dry Runs

| Example | Cycle starts at | Phase 1 meeting | Final result |
|---|---|---|---|
| Example 1 | Node 3 | Node 4 | Node 3 |
| Example 2 | Node 1 | Node 1 | Node 1 |
| Example 3 | No cycle | No meeting | null |

---

## 7. Two Approaches Comparison

### Approach 1: HashSet

Important logic:

- Store every visited node reference.
- If a node appears again, it is the cycle starting node.
- If null is reached, no cycle exists.

Complexity:

- Time: O(n)
- Space: O(n)

### Approach 2: Floyd's Algorithm

Important logic:

- Slow moves one step.
- Fast moves two steps.
- First meeting confirms a cycle.
- Reset only fast to head.
- Move both one step.
- Second meeting identifies the cycle start.

Complexity:

- Time: O(n)
- Space: O(1)

### Which approach should you prefer?

Floyd's Algorithm is preferred because it achieves linear time with constant auxiliary space.

---

## 8. Important Differences — LC 141 vs LC 142

| Feature | LC 141 | LC 142 |
|---|---|---|
| Problem | Linked List Cycle | Linked List Cycle II |
| Goal | Detect a cycle | Find cycle starting node |
| Technique | Slow and Fast | Slow and Fast |
| First meeting | Return true | Reset one pointer |
| Second phase | Not required | Required |
| Return type | boolean | ListNode |
| No cycle | false | null |
| Time | O(n) | O(n) |
| Space | O(1) | O(1) |

### Remember

LC 141:

```text
Slow and Fast meet?
       |
       v
   return true
```

LC 142:

```text
Slow and Fast meet?
       |
       v
   Reset fast to head
       |
       v
 Move both one step
       |
       v
 Return their next meeting node
```

---

## 9. Common Mistakes to Avoid

- [ ] Comparing node values instead of references.
- [ ] Resetting both pointers instead of only fast.
- [ ] Moving fast two steps in Phase 2.
- [ ] Returning the first meeting node.
- [ ] Forgetting to return null when no cycle exists.
- [ ] Running Phase 2 before confirming a cycle.
- [ ] Forgetting to return immediately after finding the cycle start.

---

## 10. Interview Explanation

I use Floyd's Cycle Detection Algorithm with two pointers.

In the first phase, the slow pointer moves one step and the fast pointer moves two steps. If both pointers meet, a cycle exists.

To find the starting node, I reset the fast pointer to the head while keeping the slow pointer at the meeting point.

Then I move both pointers one step at a time. Their next meeting point is the beginning of the cycle.

If the fast pointer reaches null, the list has no cycle.

Time Complexity: O(n)

Auxiliary Space Complexity: O(1)

---

## 11. Revision Checklist

- [ ] Explain what a linked-list cycle is.
- [ ] Explain why slow and fast pointers meet inside a cycle.
- [ ] Identify the first meeting point.
- [ ] Explain why only fast is reset to head.
- [ ] Explain why both pointers move one step in Phase 2.
- [ ] Find the cycle start for a cycle beginning at head.
- [ ] Find the cycle start for a cycle beginning in the middle.
- [ ] Handle a linked list without a cycle.
- [ ] Explain why node references must be compared.
- [ ] Write the complete solution independently.

