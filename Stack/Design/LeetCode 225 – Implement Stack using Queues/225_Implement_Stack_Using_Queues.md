
# LeetCode 225 – Implement Stack using Queues

## 1. Problem Understanding

Implement a Stack using only Queue operations.

### Stack
- Follows LIFO (Last In, First Out).
- The last inserted element must be removed first.

### Queue
- Follows FIFO (First In, First Out).
- The first inserted element must be removed first.

### Main Challenge

A queue naturally removes the oldest element.

A stack must remove the newest element.

We need to rearrange the queue so that its front always represents the stack's top.

---

## 2. Important Logic

### One Queue Approach

Maintain this condition after every push:

**The front of the queue must always contain the top of the stack.**

Example:

Push 10:

Front -> [10]

Push 20:

Front -> [20, 10]

Push 30:

Front -> [30, 20, 10]

Now:
- top() returns 30.
- pop() removes 30.
- Next top becomes 20.

### How Does Queue Rotation Work?

Suppose the queue is:

Front -> [10, 20, 30] -> Rear

We insert 40:

Front -> [10, 20, 30, 40] -> Rear

The new element 40 is at the rear.

We rotate the previous three elements:

1. Remove 10 and insert it at the rear.
2. Remove 20 and insert it at the rear.
3. Remove 30 and insert it at the rear.

Final queue:

Front -> [40, 10, 20, 30] -> Rear

Now the newest element is at the front.

---

## 3. Why Do We Use size - 1?

After inserting a new element:

Queue = [10, 20, 30, 40]

Size = 4

We must rotate only the previous elements.

Number of rotations = 4 - 1 = 3.

If we rotate all four elements, the newly inserted element will also move to the rear, defeating the purpose.

---

# 4. Visual Dry Run 1 – Basic Push and Pop

### Operations

push(10)
push(20)
push(30)
pop()
top()

### Initial State

Queue: []

Stack: []

### Step 1: push(10)

Insert 10.

Queue:

FRONT -> [10] -> REAR

Rotations = 1 - 1 = 0

Stack representation:

TOP
 |
10

### Step 2: push(20)

Insert 20.

Before rotation:

FRONT -> [10, 20] -> REAR

Queue size = 2

Rotations = 2 - 1 = 1

Rotation 1:
- Remove 10.
- Insert 10 at rear.

After rotation:

FRONT -> [20, 10] -> REAR

Stack representation:

TOP
 |
20
 |
10

### Step 3: push(30)

Before rotation:

FRONT -> [20, 10, 30] -> REAR

Queue size = 3

Rotations = 3 - 1 = 2

Rotation 1:
- Remove 20.
- Insert 20 at rear.

Queue: [10, 30, 20]

Rotation 2:
- Remove 10.
- Insert 10 at rear.

Final queue:

FRONT -> [30, 20, 10] -> REAR

Stack representation:

TOP
 |
30
 |
20
 |
10

### Step 4: pop()

Remove the front element.

Removed = 30

Queue:

FRONT -> [20, 10] -> REAR

Stack:

TOP
 |
20
 |
10

### Step 5: top()

Return the front element.

Answer = 20

Queue remains unchanged:

FRONT -> [20, 10] -> REAR

### Final Output

pop() = 30
top() = 20

---

# 5. Visual Dry Run 2 – Multiple Pushes and Complete Removal

### Operations

push(5)
push(15)
push(25)
push(35)
pop()
pop()
pop()
pop()
empty()

### Step 1: push(5)

Queue:

[5]

### Step 2: push(15)

Insert 15:

[5, 15]

Rotate previous element:

[15, 5]

### Step 3: push(25)

Insert 25:

[15, 5, 25]

Rotate previous elements:

Rotation 1: [5, 25, 15]

Rotation 2: [25, 15, 5]

### Step 4: push(35)

Insert 35:

[25, 15, 5, 35]

Rotate previous elements:

Rotation 1: [15, 5, 35, 25]

Rotation 2: [5, 35, 25, 15]

Rotation 3: [35, 25, 15, 5]

### Queue After All Pushes

FRONT -> [35, 25, 15, 5] -> REAR

### Step 5: First pop()

Removed = 35

Queue = [25, 15, 5]

### Step 6: Second pop()

Removed = 25

Queue = [15, 5]

### Step 7: Third pop()

Removed = 15

Queue = [5]

### Step 8: Fourth pop()

Removed = 5

Queue = []

### Step 9: empty()

Queue is empty.

Answer = true

### Final Output

pop() = 35
pop() = 25
pop() = 15
pop() = 5
empty() = true

### Important Observation

Even though a queue follows FIFO, rearranging elements after every push allows it to behave like a LIFO stack.

---

# 6. Visual Dry Run 3 – Interchanging Push, Pop and Top

### Operations

push(100)
push(200)
top()
push(300)
pop()
push(400)
top()
pop()
pop()

This example demonstrates that the queue remains correctly ordered even when operations are mixed.

### Step 1: push(100)

Queue: [100]

### Step 2: push(200)

Insert 200:

[100, 200]

After rotation:

[200, 100]

### Step 3: top()

Answer = 200

Queue remains:

[200, 100]

### Step 4: push(300)

Insert 300:

[200, 100, 300]

After two rotations:

[300, 200, 100]

### Step 5: pop()

Removed = 300

Queue:

[200, 100]

### Step 6: push(400)

Insert 400:

[200, 100, 400]

After two rotations:

[400, 200, 100]

### Step 7: top()

Answer = 400

Queue remains:

[400, 200, 100]

### Step 8: pop()

Removed = 400

Queue:

[200, 100]

### Step 9: pop()

Removed = 200

Queue:

[100]

### Final Results

top() = 200
pop() = 300
top() = 400
pop() = 400
pop() = 200

Final Queue = [100]

---

# 7. Operation Complexity

| Operation | Time Complexity |
|---|---|
| push(x) | O(n) |
| pop() | O(1) |
| top() | O(1) |
| empty() | O(1) |

### Space Complexity

Queue storage: O(n)

Auxiliary space: O(1)

Overall space: O(n)

---

# 8. Approach Comparison

| Feature | Two Queues | One Queue |
|---|---|---|
| Number of queues | 2 | 1 |
| push() | O(n) | O(n) |
| pop() | O(1) | O(1) |
| top() | O(1) | O(1) |
| Overall space | O(n) | O(n) |

### Why Prefer One Queue?

Both approaches have the same time complexity.

The one-queue approach reduces the number of queues and uses fewer data structures.

---

# 9. Important Interview Points

1. Stack follows LIFO, whereas Queue follows FIFO.
2. A queue cannot directly provide stack behaviour.
3. Queue rotation places the newest element at the front.
4. Every push rearranges the previous elements.
5. Pop and top become constant-time operations.
6. The number of rotations is always size - 1.
7. This approach makes push expensive to keep pop efficient.

### Key Invariant

After every push operation:

**Queue Front = Stack Top**

This invariant is the most important part of the solution.

---

# 10. Common Mistakes

1. Rotating size times instead of size - 1.
2. Forgetting to store the queue size after insertion.
3. Removing from the rear instead of the front.
4. Using poll() incorrectly without checking the empty condition.
5. Assuming top() should remove an element.

---

# 11. Revision Questions

1. Why do we rotate the queue after every push?
2. Why is the loop condition i < size - 1?
3. What happens if we rotate size times?
4. Why is pop() O(1)?
5. Why is top() O(1)?
6. What is the key difference between the one-queue and two-queue approaches?
7. Which operation becomes expensive in this implementation?

### One-Line Revision

**Implement Stack using Queue by rotating all previously inserted elements after every push, ensuring that the newest element always stays at the front.**
