
# LeetCode 42 - Trapping Rain Water

## 1. Problem Statement

Given an array `height` representing an elevation map, where the width of each bar is 1, calculate how much rainwater can be trapped between the bars.

Return the total trapped water.

### Example 1

Input:

```text
height = [0,1,0,2,1,0,1,3,2,1,2,1]
```

Output:

```text
6
```

### Example 2

Input:

```text
height = [4,2,0,3,2,5]
```

Output:

```text
9
```

### Example 3

Input:

```text
height = [3,0,2,0,4]
```

Output:

```text
7
```

---

# 2. Pattern Identification

**Pattern: Two Pointers + Prefix/Suffix Maximum**

This problem can be solved using three approaches:

1. Brute Force
2. Prefix Maximum + Suffix Maximum
3. Two Pointers

The main objective is to determine how much water can be stored at every index.

---

# 3. Most Important Logic

## Why can water be trapped?

Water can be stored between two taller boundaries when the current bar is shorter than both boundaries.

Example:

```text
height = [3,0,3]
```

Visual representation:

```text
Height:

3 | █       █
2 | █ ~~~   █
1 | █ ~~~   █
0 | █ █ █   █
    0 1 2

     Water = 3 units
```

The middle position has height 0.

Left boundary = 3  
Right boundary = 3  
Current height = 0

Therefore:

Water = min(3,3) - 0 = 3

---

## 4. Main Water Formula

For every index:

```text
Water[i] =
min(leftMax[i], rightMax[i]) - height[i]
```

Where:

- `leftMax[i]` = maximum height from index 0 to i.
- `rightMax[i]` = maximum height from index i to n-1.
- `height[i]` = current bar height.

### Why minimum?

Consider:

```text
Left maximum  = 5
Right maximum = 3
Current height = 1
```

The water level can only reach height 3 because the right boundary is shorter.

```text
Water = min(5,3) - 1
      = 3 - 1
      = 2
```

The shorter boundary always determines the maximum possible water level.

---

# 5. Approach 1 - Brute Force

## Logic

For every index:

1. Find the tallest bar on its left.
2. Find the tallest bar on its right.
3. Find the smaller of these two heights.
4. Subtract the current bar height.
5. Add the result to the total water.

### Example

```text
height = [3,0,3]
```

| Index | Current height | Left max | Right max | Water |
|---|---:|---:|---:|---:|
| 0 | 3 | 3 | 3 | 0 |
| 1 | 0 | 3 | 3 | 3 |
| 2 | 3 | 3 | 3 | 0 |

Total = 0 + 3 + 0 = 3.

### Complexity

Time: O(n²)

For every index, the algorithm scans the left and right portions of the array.

Space: O(1)

Only a fixed number of variables are used.

---

# 6. Approach 2 - Prefix Maximum + Suffix Maximum

## Logic

Instead of repeatedly searching for the maximum heights, calculate them once and store them in two arrays.

### Left Maximum Array

Stores the maximum height encountered from the beginning up to the current index.

Example:

```text
height = [3,0,2,0,4]
```

```text
Index:      0  1  2  3  4
Height:     3  0  2  0  4

Left Max:   3  3  3  3  4
```

### Right Maximum Array

Stores the maximum height encountered from the current index to the end.

```text
Index:      0  1  2  3  4
Height:     3  0  2  0  4

Right Max:  4  4  4  4  4
```

### Calculate Water

| Index | Height | Left max | Right max | Water |
|---|---:|---:|---:|---:|
| 0 | 3 | 3 | 4 | 0 |
| 1 | 0 | 3 | 4 | 3 |
| 2 | 2 | 3 | 4 | 1 |
| 3 | 0 | 3 | 4 | 3 |
| 4 | 4 | 4 | 4 | 0 |

Total:

```text
0 + 3 + 1 + 3 + 0 = 7
```

### Complexity

Time: O(n)

- First traversal calculates left maximums.
- Second traversal calculates right maximums.
- Third traversal calculates trapped water.

Three linear traversals still give O(n).

Space: O(n)

Two arrays of size n are created.

---

# 7. Approach 3 - Optimal Two Pointers

## Main Idea

Instead of storing two maximum arrays, maintain only two variables:

```text
lm = left maximum
rm = right maximum
```

Initialize:

```text
l = 0
r = n-1

lm = 0
rm = 0

ans = 0
```

At every iteration:

1. Update the left maximum.
2. Update the right maximum.
3. Compare both maximums.
4. Process the side with the smaller maximum.
5. Move that pointer towards the other pointer.

### Important condition

```text
if (lm < rm)
```

Process the left side:

```text
ans += lm - height[l]
l++;
```

Otherwise, process the right side:

```text
ans += rm - height[r]
r--;
```

### Why does this work?

Suppose:

```text
lm = 4
rm = 7
```

Since the right side has a maximum of 7, there is a sufficiently tall right boundary for the current left side.

The water level on the left is therefore determined by `lm`.

```text
Water at left = lm - height[l]
```

We can safely calculate the left-side water and move `l`.

If `rm` is smaller or equal, the right side is processed instead.

**Important:** The algorithm is using the smaller known boundary maximum to decide which side can be finalized. It does not need to know the exact opposite boundary for that side.

### Complexity

Time: O(n)

Each pointer moves towards the other pointer. No index is processed more than once.

Space: O(1)

Only variables are used. No additional arrays are created.

---

# 8. Detailed Dry Runs

## DRY RUN 1 - Standard Example (Both Pointers Move)

Input:

```text
height = [0,1,0,2,1,0,1,3,2,1,2,1]
```

Initial:

```text
l = 0
r = 11
lm = 0
rm = 0
ans = 0
```

Visual array:

```text
Index:    0  1  2  3  4  5  6  7  8  9  10 11
Height:   0  1  0  2  1  0  1  3  2  1   2  1
          L                                      R
```

### Iteration 1

Current values:

```text
height[l] = 0
height[r] = 1
```

Update maximums:

```text
lm = max(0,0) = 0
rm = max(0,1) = 1
```

Check:

```text
lm < rm
0 < 1 = true
```

Calculate:

```text
Water = lm - height[l]
      = 0 - 0
      = 0
```

Update:

```text
ans = 0
l = 1
```

### Iteration 2

```text
height[l] = 1
height[r] = 1

lm = max(0,1) = 1
rm = max(1,1) = 1
```

Condition:

```text
1 < 1 = false
```

Process right:

```text
Water = rm - height[r]
      = 1 - 1
      = 0
```

Update:

```text
ans = 0
r = 10
```

### Iteration 3

```text
height[l] = 1
height[r] = 2

lm = 1
rm = max(1,2) = 2
```

Left side is processed:

```text
Water = 1 - 1 = 0

ans = 0
l = 2
```

### Iteration 4

```text
height[l] = 0
height[r] = 2

lm = 1
rm = 2
```

Left side:

```text
Water = 1 - 0 = 1

ans = 1
l = 3
```

### Iteration 5

```text
height[l] = 2
height[r] = 2

lm = 2
rm = 2
```

Right side is processed:

```text
Water = 2 - 2 = 0

ans = 1
r = 9
```

### Iteration 6

```text
height[l] = 2
height[r] = 1

lm = 2
rm = 2
```

Right side:

```text
Water = 2 - 1 = 1

ans = 2
r = 8
```

### Iteration 7

```text
height[l] = 2
height[r] = 2

lm = 2
rm = 2
```

Right side:

```text
Water = 2 - 2 = 0

ans = 2
r = 7
```

### Iteration 8

```text
height[l] = 2
height[r] = 3

lm = 2
rm = 3
```

Left side:

```text
Water = 2 - 2 = 0

ans = 2
l = 4
```

### Iteration 9

```text
height[l] = 1
height[r] = 3

lm = 2
rm = 3
```

Left side:

```text
Water = 2 - 1 = 1

ans = 3
l = 5
```

### Iteration 10

```text
height[l] = 0
height[r] = 3

lm = 2
rm = 3
```

Left side:

```text
Water = 2 - 0 = 2

ans = 5
l = 6
```

### Iteration 11

```text
height[l] = 1
height[r] = 3

lm = 2
rm = 3
```

Left side:

```text
Water = 2 - 1 = 1

ans = 6
l = 7
```

Now:

```text
l = 7
r = 7
```

Loop stops.

### Complete iteration table

| Iteration | l | r | lm | rm | Side processed | Water added | ans |
|---|---:|---:|---:|---:|---|---:|---:|
| 1 | 0 | 11 | 0 | 1 | Left | 0 | 0 |
| 2 | 1 | 11 | 1 | 1 | Right | 0 | 0 |
| 3 | 1 | 10 | 1 | 2 | Left | 0 | 0 |
| 4 | 2 | 10 | 1 | 2 | Left | 1 | 1 |
| 5 | 3 | 10 | 2 | 2 | Right | 0 | 1 |
| 6 | 3 | 9 | 2 | 2 | Right | 1 | 2 |
| 7 | 3 | 8 | 2 | 2 | Right | 0 | 2 |
| 8 | 3 | 7 | 2 | 3 | Left | 0 | 2 |
| 9 | 4 | 7 | 2 | 3 | Left | 1 | 3 |
| 10 | 5 | 7 | 2 | 3 | Left | 2 | 5 |
| 11 | 6 | 7 | 2 | 3 | Left | 1 | 6 |

Final answer:

```text
6
```

---

## DRY RUN 2 - One Large Boundary on the Right

Input:

```text
height = [4,2,0,3,2,5]
```

Initial:

```text
l = 0
r = 5

lm = 0
rm = 0

ans = 0
```

Visual:

```text
Index:    0  1  2  3  4  5
Height:   4  2  0  3  2  5
          L              R
```

### Iteration 1

```text
lm = max(0,4) = 4
rm = max(0,5) = 5
```

Since 4 < 5, process left.

```text
Water = 4 - 4 = 0

ans = 0
l = 1
```

### Iteration 2

```text
height[l] = 2
height[r] = 5

lm = 4
rm = 5
```

Process left:

```text
Water = 4 - 2 = 2

ans = 2
l = 2
```

### Iteration 3

```text
height[l] = 0
height[r] = 5

lm = 4
rm = 5
```

Process left:

```text
Water = 4 - 0 = 4

ans = 6
l = 3
```

### Iteration 4

```text
height[l] = 3
height[r] = 5

lm = 4
rm = 5
```

Process left:

```text
Water = 4 - 3 = 1

ans = 7
l = 4
```

### Iteration 5

```text
height[l] = 2
height[r] = 5

lm = 4
rm = 5
```

Process left:

```text
Water = 4 - 2 = 2

ans = 9
l = 5
```

Now:

```text
l = 5
r = 5
```

Loop stops.

### Complete table

| Iteration | l | r | lm | rm | Water added | ans |
|---|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 5 | 4 | 5 | 0 | 0 |
| 2 | 1 | 5 | 4 | 5 | 2 | 2 |
| 3 | 2 | 5 | 4 | 5 | 4 | 6 |
| 4 | 3 | 5 | 4 | 5 | 1 | 7 |
| 5 | 4 | 5 | 4 | 5 | 2 | 9 |

Final answer:

```text
9
```

### Visual water distribution

```text
Height:    4  2  0  3  2  5
Water:     0  2  4  1  2  0
           -----------------
Total:     9 units
```

This example demonstrates how the left maximum remains 4 while the right boundary is 5.

---

## DRY RUN 3 - Multiple Valleys with Equal Maximum Boundaries

Input:

```text
height = [3,0,2,0,4]
```

Initial:

```text
l = 0
r = 4

lm = 0
rm = 0

ans = 0
```

Visual:

```text
Index:    0  1  2  3  4
Height:   3  0  2  0  4
          L           R
```

### Iteration 1

```text
lm = max(0,3) = 3
rm = max(0,4) = 4
```

Left maximum is smaller.

```text
Water = 3 - 3 = 0

ans = 0
l = 1
```

### Iteration 2

```text
height[l] = 0

lm = 3
rm = 4
```

Process left:

```text
Water = 3 - 0 = 3

ans = 3
l = 2
```

### Iteration 3

```text
height[l] = 2

lm = 3
rm = 4
```

Process left:

```text
Water = 3 - 2 = 1

ans = 4
l = 3
```

### Iteration 4

```text
height[l] = 0

lm = 3
rm = 4
```

Process left:

```text
Water = 3 - 0 = 3

ans = 7
l = 4
```

Loop stops.

### Complete table

| Iteration | l | r | lm | rm | Water added | ans |
|---|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 4 | 3 | 4 | 0 | 0 |
| 2 | 1 | 4 | 3 | 4 | 3 | 3 |
| 3 | 2 | 4 | 3 | 4 | 1 | 4 |
| 4 | 3 | 4 | 3 | 4 | 3 | 7 |

Final answer:

```text
7
```

### Visual water distribution

```text
Height:    3  0  2  0  4
Water:     0  3  1  3  0
           ----------------
Total:     7 units
```

This example demonstrates that different valleys can trap different quantities of water, and the total is the sum of water at every index.

---

# 9. Comparison of All Three Approaches

| Feature | Brute Force | Prefix + Suffix | Two Pointers |
|---|---|---|---|
| Time | O(n²) | O(n) | O(n) |
| Auxiliary space | O(1) | O(n) | O(1) |
| Extra arrays | No | Yes | No |
| Maximum calculations | Repeated | Precomputed | Maintained dynamically |
| Efficiency | Low | High | High |
| Recommended | Learning | Alternative solution | Best |

## Which is the best approach?

**Two Pointers is the best approach for this problem.**

Reason:

- Same O(n) time complexity as prefix/suffix.
- Uses O(1) auxiliary space instead of O(n).
- Does not require additional arrays.
- Processes the elevation map using two boundaries and their running maximums.

---

# 10. Important Concepts to Remember

| Concept | Meaning |
|---|---|
| `lm` | Maximum height encountered from the left |
| `rm` | Maximum height encountered from the right |
| `l` | Left pointer |
| `r` | Right pointer |
| `ans` | Total trapped water |
| `Math.max()` | Finds the greater of two values |
| `Math.min()` | Finds the smaller of two values |

### Three formulas

**1. Water at an index**

```text
min(leftMax, rightMax) - currentHeight
```

**2. Update left maximum**

```text
lm = max(lm, height[l])
```

**3. Update right maximum**

```text
rm = max(rm, height[r])
```

---

# 11. Common Mistakes

| Mistake | Why it is incorrect |
|---|---|
| Using maximum of both boundaries for water level | Water level is determined by the smaller maximum |
| Forgetting to subtract current height | Only the empty space above the bar stores water |
| Not updating running maximums | Previous taller boundaries must be remembered |
| Moving the wrong pointer | The side with the smaller known maximum should be processed |
| Initializing maximums incorrectly | Initial maximums should start at 0 because heights are nonnegative |
| Using `l <= r` | Processing the same position as a pair is unnecessary |
| Adding negative water | Water cannot be negative; running maximum must include the current height |

---

# 12. Edge Cases

| Input | Output | Reason |
|---|---:|---|
| `[5]` | 0 | Single bar |
| `[2,1]` | 0 | No space between two boundaries |
| `[1,2,3,4]` | 0 | Increasing heights |
| `[4,3,2,1]` | 0 | Decreasing heights |
| `[3,3,3,3]` | 0 | Equal heights |
| `[3,0,3]` | 3 | One valley |
| `[4,2,0,3,2,5]` | 9 | Multiple valleys |
| `[3,0,2,0,4]` | 7 | Multiple water levels |

---

# 13. Interview Explanation

"I can solve the Trapping Rain Water problem using three approaches.

The brute-force approach calculates the maximum boundary on both sides for every index, which takes O(n²) time.

A better approach uses prefix and suffix maximum arrays. This reduces the time complexity to O(n), but requires O(n) additional space.

The optimal approach uses two pointers. I maintain the maximum height encountered from both ends using two variables.

At every iteration, I compare the left and right maximum heights. If the left maximum is smaller, I calculate the water on the left and move the left pointer. Otherwise, I calculate the water on the right and move the right pointer.

This gives O(n) time and O(1) auxiliary space."

---

# 14. Quick Revision Notes

```text
PROBLEM:
Calculate total trapped rainwater.

PATTERN:
Two Pointers.

INITIALIZATION:
l = 0
r = n-1
lm = 0
rm = 0
ans = 0

UPDATE MAXIMUMS:
lm = max(lm,height[l])
rm = max(rm,height[r])

CONDITION:
if (lm < rm)

LEFT:
ans += lm-height[l]
l++

RIGHT:
ans += rm-height[r]
r--

STOP:
l >= r

OPTIMAL COMPLEXITY:
Time  = O(n)
Space = O(1)
```

---

# 15. Revision Checklist

- [ ] Understand why water depends on the minimum boundary.
- [ ] Understand left maximum and right maximum.
- [ ] Understand the prefix maximum array.
- [ ] Understand the suffix maximum array.
- [ ] Understand why two pointers can replace two arrays.
- [ ] Dry run an example independently.
- [ ] Write the prefix/suffix solution without notes.
- [ ] Write the two-pointer solution without notes.
- [ ] Explain why the two-pointer approach uses O(1) space.
- [ ] Explain all three approaches in an interview.


