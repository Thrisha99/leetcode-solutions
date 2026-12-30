
# LeetCode 231 – Power of Two

## 1. Problem Understanding

Given an integer n, determine whether it is a power of two.

Mathematical representation:

n = 2^x

Where x >= 0.

### Power of Two Sequence

| n | Result |
|---|---|
| 1 | true |
| 2 | true |
| 4 | true |
| 8 | true |
| 16 | true |
| 32 | true |
| 3 | false |
| 6 | false |
| 10 | false |
| 0 | false |
| -4 | false |

### Important Observation

Every positive power of two can be repeatedly divided
by 2 until the result becomes 1.

Also, every positive power of two has exactly
one set bit in its binary representation.

---

# 2. Important Logic – Approach 1

## Repeated Division

### Main Idea

Repeatedly divide the number by 2 as long as it is
even.

If the final result is 1, it is a power of two.

Otherwise, it is not.

### Algorithm

1. Check whether n <= 0.
2. If true, return false.
3. While n is divisible by 2:
   - Divide n by 2.
4. Check whether n == 1.
5. Return the result.

### Important Condition

n % 2 == 0

This checks whether the number is divisible by 2.

### Final Condition

n == 1

If the number becomes exactly 1, it is a power of two.

---

# 3. Important Logic – Approach 2

## Bit Manipulation

### Main Idea

Every positive power of two contains exactly
one set bit (1) in binary.

Examples:

| Decimal | Binary |
|---|---|
| 1 | 0001 |
| 2 | 0010 |
| 4 | 0100 |
| 8 | 1000 |
| 16 | 10000 |
| 32 | 100000 |

### Important Formula

n & (n - 1) == 0

### What Does & Mean?

& is the bitwise AND operator.

It compares corresponding binary bits.

| Bit 1 | Bit 2 | AND result |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

The result is 1 only when both bits are 1.

### Why Does n & (n - 1) Work?

Consider:

n = 8

Binary:

8     = 1000
8 - 1 = 0111

AND:

         1000
         0111
         ----
         0000

Result = 0

Therefore, 8 is a power of two.

### Important Condition

n > 0

We must check positivity because zero and negative
numbers are not powers of two.

---

# 4. Dry Run 1 – n = 16

## Approach 1: Repeated Division

Input:

n = 16

Initial condition:

n <= 0

16 <= 0 is false.

Therefore, enter the while loop.

### Iteration 1

Current n = 16

Check:

16 % 2 == 0

16 is divisible by 2.

Update:

n = 16 / 2 = 8

### Iteration 2

Current n = 8

Check:

8 % 2 == 0

True.

Update:

n = 8 / 2 = 4

### Iteration 3

Current n = 4

Check:

4 % 2 == 0

True.

Update:

n = 4 / 2 = 2

### Iteration 4

Current n = 2

Check:

2 % 2 == 0

True.

Update:

n = 2 / 2 = 1

### Iteration 5

Current n = 1

Check:

1 % 2 == 0

False.

Exit the loop.

### Final Condition

n == 1

1 == 1 -> true

Output = true

### Complete Dry Run Table

| Iteration | n before | n % 2 == 0 | n after |
|---|---:|---|---:|
| 1 | 16 | true | 8 |
| 2 | 8 | true | 4 |
| 3 | 4 | true | 2 |
| 4 | 2 | true | 1 |
| 5 | 1 | false | Stop |

Final Answer = true

---

# 5. Dry Run 2 – n = 12

## Approach 1: Repeated Division

Input:

n = 12

Initial condition:

12 <= 0 -> false

Enter the loop.

### Iteration 1

n = 12

12 % 2 == 0 -> true

Update:

n = 12 / 2 = 6

### Iteration 2

n = 6

6 % 2 == 0 -> true

Update:

n = 6 / 2 = 3

### Iteration 3

n = 3

3 % 2 == 0 -> false

Exit the loop.

### Final Condition

n == 1

3 == 1 -> false

Output = false

### Complete Dry Run Table

| Iteration | n before | n % 2 == 0 | n after |
|---|---:|---|---:|
| 1 | 12 | true | 6 |
| 2 | 6 | true | 3 |
| 3 | 3 | false | Stop |

Final Answer = false

### Why Is 12 Not a Power of Two?

12 can be divided by 2:

12 -> 6 -> 3

But 3 is not equal to 1.

Therefore, 12 is not a power of two.

---

# 6. Bit Manipulation Visual Dry Run

Consider n = 16.

n     = 10000
n - 1 = 01111

AND:

         10000
         01111
         -----
         00000

Result = 0

Therefore, true.

Consider n = 12.

n     = 01100
n - 1 = 01011

AND:

         01100
         01011
         -----
         01000

Result = 8

Since the result is not zero:

Output = false.

---

# 7. Approach Comparison

| Criteria | Repeated Division | Bit Manipulation |
|---|---|---|
| Technique | Mathematics | Binary operations |
| Time | O(log n) | O(1) |
| Space | O(1) | O(1) |
| Loop | Yes | No |
| Best approach | No | YES |

### Which Approach Is Best?

Approach 2 – Bit Manipulation.

Reasons:

1. Constant-time operation.
2. No repeated division.
3. No loop required.
4. Directly uses the binary property of powers of two.

Approach 1 is still a good approach for understanding
the mathematical logic.

---

# 8. Important Interview Points

1. A power of two must be positive.
2. 1 is also a power of two because 2^0 = 1.
3. Every positive power of two has exactly one set bit.
4. n & (n - 1) removes the lowest set bit.
5. If the result is zero and n is positive, n is a power of two.
6. Repeated division is O(log n).
7. Bit manipulation is O(1).

---

# 9. Common Mistakes

1. Forgetting to check n <= 0.
2. Returning true for zero.
3. Checking only whether n is even.
4. Forgetting that 1 is a power of two.
5. Using n & (n - 1) without checking positivity.

---

# 10. One-Line Revision

A number is a power of two if it is positive and
contains exactly one set bit in binary.

Best condition:

n > 0 && (n & (n - 1)) == 0

Best complexity:

Time = O(1)
Space = O(1)
