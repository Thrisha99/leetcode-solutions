
# LeetCode 11 - Container With Most Water

## 1. Problem Statement

You are given an integer array `height`.

Each element represents the height of a vertical line drawn at that index.

Choose two lines that, together with the x-axis, form a container that holds the maximum amount of water.

Return the maximum water that can be stored.

### Example 1

Input:
```text
height = [1,8,6,2,5,4,8,3,7]
```

Output:
```text
49
```

Explanation:

Choose the lines at index 1 and index 8.

- Left height = 8
- Right height = 7
- Width = 8 - 1 = 7
- Container height = min(8,7) = 7

Area = 7 × 7 = 49.

### Example 2

Input:
```text
height = [1,1]
```

Output:
```text
1
```

Explanation:

- Width = 1
- Height = 1
- Area = 1 × 1 = 1

---

## 2. Pattern Identification

**Pattern: Two Pointers**

Why?

- We need to select two elements from an array.
- One pointer starts from the beginning.
- Another pointer starts from the end.
- Both pointers move towards each other.
- We avoid checking every possible pair.

### Pointer initialization

```text
l = 0
r = n - 1
```

Visual representation:

```text
Index:    0   1   2   3   4   5

Height:   2   5   1   4   6   3
          L                   R
```

The pointers initially select the widest possible container.

---

## 3. Most Important Logic

### Formula for Container Area

Area depends on two things:

1. Width
2. Shorter boundary height

Formula:

```text
Width = Right Index - Left Index

Container Height = min(left height, right height)

Area = Width × Container Height
```

### Why do we use the minimum height?

Consider:

```text
Left height  = 8
Right height = 5
Width        = 4
```

The container cannot hold water above the shorter boundary.

Therefore:

```text
Container height = min(8,5) = 5

Area = 4 × 5 = 20
```

Even though one boundary has height 8, water will overflow over the boundary of height 5.

### Why do we move the shorter pointer?

This is the most important observation in the problem.

Suppose:

```text
Left height  = 3
Right height = 7
Width        = 6
```

Current area:

```text
Area = min(3,7) × 6
     = 3 × 6
     = 18
```

The left boundary is shorter.

If we move the right pointer:

- Width decreases.
- The limiting height is still at most 3 because the left boundary is unchanged.
- Therefore, the area cannot become larger.

If we move the left pointer:

- Width decreases.
- But we might find a taller left boundary.
- This could increase the limiting height enough to produce a larger area.

Therefore:

```text
If left height < right height:
    Move left forward.

Otherwise:
    Move right backward.
```

**Important:** We are not guaranteed to find a larger area after moving the shorter pointer. We are eliminating a pointer position that cannot produce a better result with the current opposite boundary.

---

## 4. Brute Force Approach

### Logic

Check every possible pair of lines.

For each pair:

1. Calculate the width.
2. Find the shorter height.
3. Calculate the area.
4. Update the maximum area.

### Example

```text
height = [2,3,4]
```

Possible pairs:

| Left index | Right index | Width | Height | Area |
|---|---|---:|---:|---:|
| 0 | 1 | 1 | 2 | 2 |
| 0 | 2 | 2 | 2 | 4 |
| 1 | 2 | 1 | 3 | 3 |

Maximum area = 4.

### Complexity

- Time: O(n²) because every possible pair is checked.
- Auxiliary space: O(1) because no additional data structure is used.

---

## 5. Optimal Approach - Two Pointers

### Logic

Instead of checking all pairs:

1. Start with the first and last elements.
2. Calculate the current area.
3. Update the maximum area.
4. Move the pointer at the shorter boundary.
5. Continue until both pointers meet.

### Important variables

| Variable | Purpose |
|---|---|
| l | Left pointer |
| r | Right pointer |
| w | Distance between pointers |
| h | Shorter boundary height |
| area | Current container area |
| max | Maximum area found so far |

### Complexity

- Time: O(n), because each iteration moves one pointer.
- Auxiliary space: O(1), because only a fixed number of variables are used.

---

# 6. Detailed Dry Runs

## Dry Run 1 - Standard Example with Multiple Pointer Movements

Input:

```text
height = [1,8,6,2,5,4,8,3,7]
```

Initial state:

```text
l = 0
r = 8
max = 0
```

Visual array:

```text
Index:    0  1  2  3  4  5  6  7  8
Height:   1  8  6  2  5  4  8  3  7
          L                       R
```

### Iteration 1

```text
height[l] = 1
height[r] = 7

width = 8 - 0 = 8
h = min(1,7) = 1

area = 8 × 1 = 8
max = max(0,8) = 8
```

Since 1 < 7:

```text
l++
l = 1
```

Visual:

```text
Index:    0  1  2  3  4  5  6  7  8
Height:   1  8  6  2  5  4  8  3  7
             L                    R
```

### Iteration 2

```text
height[l] = 8
height[r] = 7

width = 8 - 1 = 7
h = min(8,7) = 7

area = 7 × 7 = 49
max = max(8,49) = 49
```

Since 8 is not smaller than 7:

```text
r--
r = 7
```

### Iteration 3

```text
height[l] = 8
height[r] = 3

width = 7 - 1 = 6
h = min(8,3) = 3

area = 6 × 3 = 18
max = max(49,18) = 49
```

Since 8 > 3:

```text
r--
r = 6
```

### Iteration 4

```text
height[l] = 8
height[r] = 8

width = 6 - 1 = 5
h = min(8,8) = 8

area = 5 × 8 = 40
max = max(49,40) = 49
```

Since both heights are equal, the else condition executes:

```text
r--
r = 5
```

### Iteration 5

```text
height[l] = 8
height[r] = 4

width = 5 - 1 = 4
h = min(8,4) = 4

area = 4 × 4 = 16
max = 49

r--
r = 4
```

### Iteration 6

```text
height[l] = 8
height[r] = 5

width = 4 - 1 = 3
h = min(8,5) = 5

area = 3 × 5 = 15
max = 49

r--
r = 3
```

### Iteration 7

```text
height[l] = 8
height[r] = 2

width = 3 - 1 = 2
h = min(8,2) = 2

area = 2 × 2 = 4
max = 49

r--
r = 2
```

### Iteration 8

```text
height[l] = 8
height[r] = 6

width = 2 - 1 = 1
h = min(8,6) = 6

area = 1 × 6 = 6
max = 49

r--
r = 1
```

Now:

```text
l = 1
r = 1
```

Condition `l < r` becomes false.

Loop stops.

### Final iteration table

| Iteration | l | r | Left height | Right height | Width | Area | max |
|---|---:|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 8 | 1 | 7 | 8 | 8 | 8 |
| 2 | 1 | 8 | 8 | 7 | 7 | 49 | 49 |
| 3 | 1 | 7 | 8 | 3 | 6 | 18 | 49 |
| 4 | 1 | 6 | 8 | 8 | 5 | 40 | 49 |
| 5 | 1 | 5 | 8 | 4 | 4 | 16 | 49 |
| 6 | 1 | 4 | 8 | 5 | 3 | 15 | 49 |
| 7 | 1 | 3 | 8 | 2 | 2 | 4 | 49 |
| 8 | 1 | 2 | 8 | 6 | 1 | 6 | 49 |

**Final Answer = 49**

---

## Dry Run 2 - Equal Heights and Minimum Array Length

Input:

```text
height = [1,1]
```

Initial:

```text
l = 0
r = 1
max = 0
```

Visual:

```text
Index:    0   1
Height:   1   1
          L   R
```

### Iteration 1

```text
width = 1 - 0 = 1

h = min(1,1) = 1

area = 1 × 1 = 1

max = max(0,1) = 1
```

Check pointer condition:

```text
height[l] < height[r]

1 < 1 = false
```

Therefore:

```text
r--
r = 0
```

Now:

```text
l = 0
r = 0
```

`l < r` is false.

Loop stops.

**Final Answer = 1**

Important observation:

When both heights are equal, your code moves the right pointer because the condition uses `<`, not `<=`.

---

## Dry Run 3 - Equal Outer Boundaries and a Tall Middle Element

Input:

```text
height = [4,3,2,1,4]
```

Initial:

```text
l = 0
r = 4
max = 0
```

Visual:

```text
Index:    0  1  2  3  4
Height:   4  3  2  1  4
          L           R
```

### Iteration 1

```text
Left height = 4
Right height = 4

width = 4 - 0 = 4
h = min(4,4) = 4

area = 4 × 4 = 16
max = 16
```

Equal heights, so right moves:

```text
r = 3
```

### Iteration 2

```text
Left height = 4
Right height = 1

width = 3 - 0 = 3
h = min(4,1) = 1

area = 3 × 1 = 3
max = 16
```

Right is shorter:

```text
r = 2
```

### Iteration 3

```text
Left height = 4
Right height = 2

width = 2 - 0 = 2
h = min(4,2) = 2

area = 2 × 2 = 4
max = 16
```

Move right:

```text
r = 1
```

### Iteration 4

```text
Left height = 4
Right height = 3

width = 1 - 0 = 1
h = min(4,3) = 3

area = 1 × 3 = 3
max = 16
```

Move right:

```text
r = 0
```

Loop stops.

### Summary

| Iteration | l | r | Width | Limiting height | Area | max |
|---|---:|---:|---:|---:|---:|---:|
| 1 | 0 | 4 | 4 | 4 | 16 | 16 |
| 2 | 0 | 3 | 3 | 1 | 3 | 16 |
| 3 | 0 | 2 | 2 | 2 | 4 | 16 |
| 4 | 0 | 1 | 1 | 3 | 3 | 16 |

**Final Answer = 16**

Important observation:

The maximum area was found immediately using the two outer boundaries. The algorithm still checks the remaining valid pointer pairs according to its movement rule.

---

# 7. Brute Force vs Optimal

| Comparison | Brute Force | Two Pointers |
|---|---|---|
| Technique | Nested loops | Two pointers |
| Pair checking | All possible pairs | Selected pairs |
| Time complexity | O(n²) | O(n) |
| Auxiliary space | O(1) | O(1) |
| Efficiency | Slow for large arrays | Efficient |
| Recommended | Learning/reference | LeetCode submission |

---

# 8. Important Concepts to Remember

### 1. Width

Width is the distance between the two selected indices.

```text
width = r - l
```

Not `r - l + 1`.

### 2. Limiting Height

The shorter boundary decides how much water can be held.

```text
h = Math.min(height[l], height[r]);
```

### 3. Maximum Area

Always compare the current area with the maximum found so far.

```text
max = Math.max(max, area);
```

### 4. Pointer Movement

```text
if (height[l] < height[r])
    l++;
else
    r--;
```

Move the shorter boundary.

### 5. Loop Condition

```text
while (l < r)
```

Both pointers must remain at different indices to form a container.

---

# 9. Common Mistakes

| Mistake | Why it is wrong |
|---|---|
| Using the greater height | Water is limited by the shorter boundary |
| Using `r-l+1` for width | Width is the difference between indices |
| Moving the taller pointer | Cannot improve the limiting height with the current shorter boundary |
| Using `l <= r` | Same index cannot form a container |
| Forgetting to update max | Can return an incorrect maximum |
| Checking every pair unnecessarily | Results in O(n²) time |

---

# 10. Edge Cases to Revise

| Input | Expected Output | Reason |
|---|---:|---|
| `[1,1]` | 1 | Minimum size |
| `[5,5,5]` | 10 | Equal heights |
| `[1,2,3,4,5]` | 6 | Increasing heights |
| `[5,4,3,2,1]` | 6 | Decreasing heights |
| `[0,2,0,4]` | 2 | Zero-height boundaries |
| `[4,3,2,1,4]` | 16 | Equal outer boundaries |

---

# 11. Interview Explanation

"I use the Two Pointers approach to solve this problem in O(n) time and O(1) auxiliary space.

Initially, I place one pointer at the beginning and another at the end of the array to get the maximum possible width.

For every pair, I calculate the area using the distance between the pointers multiplied by the minimum of their heights.

I update the maximum area whenever I find a larger value.

Then I move the pointer at the shorter height because keeping that shorter boundary cannot produce a better area with a smaller width.

I repeat this process until both pointers meet and return the maximum area."

---

# 12. Quick Revision

```text
PROBLEM:
Find maximum water container area.

PATTERN:
Two Pointers.

INITIALIZATION:
l = 0
r = n - 1
max = 0

FORMULA:
width = r - l
height = min(height[l], height[r])
area = width * height

UPDATE:
max = max(max, area)

MOVEMENT:
If left height < right height:
    l++
Else:
    r--

STOP:
l >= r

OPTIMAL COMPLEXITY:
Time  = O(n)
Space = O(1)
```

---

# 13. Revision Checklist

- [ ] Understand why minimum height is used.
- [ ] Understand why width is `r-l`.
- [ ] Understand why the shorter pointer moves.
- [ ] Dry run the standard example independently.
- [ ] Dry run an equal-height example.
- [ ] Write the optimal solution without referring to notes.
- [ ] Explain why brute force takes O(n²).
- [ ] Explain why two pointers takes O(n).

---

# 14. Git Commands

```bash
cd "C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions"

git status

git add Arrays/Two-Pointers/ContainerWithMostWater/

git commit -m "Add LC 11 Container With Most Water"

git push origin main
```
