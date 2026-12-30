
# LeetCode 509 – Fibonacci Number

## 1. Problem Understanding

Given an integer n, return the nth Fibonacci number.

The Fibonacci sequence is formed by adding the previous
two numbers to generate the next number.

### Fibonacci Sequence

| Position (n) | Fibonacci F(n) |
|---|---|
| 0 | 0 |
| 1 | 1 |
| 2 | 1 |
| 3 | 2 |
| 4 | 3 |
| 5 | 5 |
| 6 | 8 |
| 7 | 13 |
| 8 | 21 |
| 9 | 34 |
| 10 | 55 |

### Formula

F(n) = F(n-1) + F(n-2)

Base cases:

F(0) = 0
F(1) = 1

---

## 2. Important Logic

### Main Idea: Iterative Dynamic Programming

We calculate the Fibonacci sequence from smaller values
to larger values.

We don't need to store the entire sequence.

We only need the previous two numbers.

### Three Important Variables

| Variable | Meaning |
|---|---|
| f | Previous number |
| s | Current number |
| t | Next number |

Initially:

f = 0
s = 1

For every iteration:

t = f + s

Then update:

f = s
s = t

### Important Observation

After every iteration:

- f stores F(i-1).
- s stores F(i).

The variable s always contains the latest calculated
Fibonacci number.

---

# 3. Dry Run 1 – Example: n = 5

### Input

n = 5

### Expected Output

5

### Initial State

f = 0
s = 1

We start the loop from i = 2.

### Iteration 1: i = 2

Calculate:

t = f + s
t = 0 + 1
t = 1

Update:

f = s = 1
s = t = 1

Visual representation:

Before:

f = 0
s = 1

After:

f = 1
s = 1

Current Fibonacci number = 1

### Iteration 2: i = 3

Calculate:

t = f + s
t = 1 + 1
t = 2

Update:

f = 1
s = 2

Current Fibonacci number = 2

### Iteration 3: i = 4

Calculate:

t = f + s
t = 1 + 2
t = 3

Update:

f = 2
s = 3

Current Fibonacci number = 3

### Iteration 4: i = 5

Calculate:

t = f + s
t = 2 + 3
t = 5

Update:

f = 3
s = 5

Current Fibonacci number = 5

### Complete Dry Run Table

| i | f (before) | s (before) | t = f+s | f (after) | s (after) |
|---|---:|---:|---:|---:|---:|
| 2 | 0 | 1 | 1 | 1 | 1 |
| 3 | 1 | 1 | 2 | 1 | 2 |
| 4 | 1 | 2 | 3 | 2 | 3 |
| 5 | 2 | 3 | 5 | 3 | 5 |

### Final Step

Return s.

s = 5

Output = 5

---

# 4. Dry Run 2 – Example: n = 7

### Input

n = 7

### Expected Output

13

### Initial Values

f = 0
s = 1

### Step-by-Step Execution

| i | Calculation (t = f+s) | f after update | s after update |
|---|---|---:|---:|
| 2 | 0 + 1 = 1 | 1 | 1 |
| 3 | 1 + 1 = 2 | 1 | 2 |
| 4 | 1 + 2 = 3 | 2 | 3 |
| 5 | 2 + 3 = 5 | 3 | 5 |
| 6 | 3 + 5 = 8 | 5 | 8 |
| 7 | 5 + 8 = 13 | 8 | 13 |

### Visual Movement

Initial:

f = 0
s = 1

After i = 2:

f = 1
s = 1

After i = 3:

f = 1
s = 2

After i = 4:

f = 2
s = 3

After i = 5:

f = 3
s = 5

After i = 6:

f = 5
s = 8

After i = 7:

f = 8
s = 13

### Final Step

return s;

Output = 13

---

# 5. Edge Case Dry Run – n = 0

Input:

n = 0

Condition:

if(n <= 1)

Since 0 <= 1 is true:

return n;

Output = 0

Important:

The loop does not execute.

Similarly:

n = 1 -> Output = 1

---

# 6. Complexity Analysis

### Time Complexity: O(n)

The loop executes from 2 to n.

Each iteration performs constant-time operations.

Total time complexity = O(n).

### Space Complexity: O(1)

Only three variables are maintained:

f, s, t.

No additional array or recursion stack is used.

Space complexity = O(1).

---

# 7. Important Interview Concepts

1. Fibonacci follows the recurrence relation:
   F(n) = F(n-1) + F(n-2).

2. The first two Fibonacci numbers are 0 and 1.

3. Iterative DP calculates answers using previously
   calculated results.

4. Space optimization is possible because only the
   previous two values are needed.

5. The loop starts at 2 because F(0) and F(1) are
   already initialized.

6. The loop uses i <= n because we must calculate
   the nth Fibonacci number.

7. The final answer is stored in s.

---

# 8. Common Mistakes

1. Returning 1 for both n = 0 and n = 1.
2. Using multiplication instead of addition.
3. Updating f before calculating t.
4. Starting the loop at 1 instead of 2.
5. Using i < n instead of i <= n.
6. Returning f instead of s.

---

# 9. One-Line Revision

Calculate Fibonacci numbers iteratively using only
the previous two values, updating them at every
iteration to achieve O(n) time and O(1) space.
