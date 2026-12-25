
# 704. Binary Search

**LeetCode:** https://leetcode.com/problems/binary-search/

**Topic:** Searching → Binary Search  
**Difficulty:** Easy  
**Pattern:** Divide and Conquer  
**Status:** Completed

---

# 1. IMPORTANT LOGIC

## What is Binary Search?

Binary Search is a searching technique that finds an element in a sorted array by repeatedly dividing the search space into two halves.

Instead of checking every element, it eliminates half of the remaining elements after every comparison.

**Main condition:** The array must be sorted.

## Core Concept

We maintain three variables:

| Variable | Meaning |
|---|---|
| `low` | First index of the current search range |
| `high` | Last index of the current search range |
| `mid` | Middle index of the current search range |

### Three possible conditions

| Condition | Decision |
|---|---|
| `nums[mid] == target` | Target found → return mid |
| `nums[mid] > target` | Search left half |
| `nums[mid] < target` | Search right half |

### Boundary updates

| Situation | Update |
|---|---|
| Target is smaller | `high = mid - 1` |
| Target is greater | `low = mid + 1` |
| Target is equal | Return mid |

### Binary Search Flowchart

START

↓

Initialize:
- low = 0
- high = n - 1

↓

Is low <= high?

- NO → Return -1
- YES → Continue

↓

Calculate middle index

↓

Compare nums[mid] with target

↓

- Equal → Return mid
- Target smaller → Move high to mid - 1
- Target greater → Move low to mid + 1

↓

Recalculate middle index

↓

Repeat until found or search range becomes empty.

---

# 2. WHY BINARY SEARCH IS O(log n)

The main idea is that the search space is halved after every iteration.

Consider an array of 16 elements.

| Iteration | Remaining elements |
|---|---:|
| Initial | 16 |
| 1 | 8 |
| 2 | 4 |
| 3 | 2 |
| 4 | 1 |

Only approximately 4 divisions are needed to reduce 16 elements to 1.

For larger arrays:

| Array size | Approximate divisions |
|---:|---:|
| 8 | 3 |
| 16 | 4 |
| 32 | 5 |
| 64 | 6 |
| 128 | 7 |
| 1024 | 10 |
| 1,000,000 | 20 |

**Important observation:**

When the array size doubles, Binary Search needs only approximately one additional iteration.

This is why its time complexity is O(log n), rather than O(n).

---

# 3. DRY RUN 1 — TARGET FOUND AT THE MIDDLE

### Example

```text
nums = [2, 5, 8, 12, 16, 23, 38]

target = 12
```

Array visualization:

```text
 Index:    0    1    2    3    4    5    6

          [2]  [5]  [8]  [12] [16] [23] [38]
                             ↑
                            mid
```

### Initial values

```text
low = 0
high = 6

mid = (0 + 6) / 2
mid = 3

nums[mid] = 12
target = 12
```

### Comparison

```text
target == nums[mid]

12 == 12
```

Condition satisfied!

```text
return mid;

return 3;
```

**Final Output: 3**

### What did we understand?

- Middle element itself was the target.
- No boundary updates were needed.
- Only one iteration was required.

Time: O(1) for this execution.

---

# 4. DRY RUN 2 — TARGET FOUND AFTER SEARCHING THE LEFT HALF

### Example

```text
nums = [2, 5, 8, 12, 16, 23, 38]

target = 5
```

### INITIAL ARRAY

```text
Index:    0    1    2    3    4    5    6

         [2]  [5]  [8] [12] [16] [23] [38]
          L              M                 H
```

Initial values:

```text
low = 0
high = 6
mid = 3
nums[mid] = 12
target = 5
```

## ITERATION 1

Comparison:

```text
5 < 12
```

Target is smaller than the middle element.

Therefore, search the LEFT HALF.

Discard index 3 and everything to its right.

Boundary update:

```text
high = mid - 1

high = 3 - 1

high = 2
```

New search range:

```text
Index:    0    1    2    3    4    5    6

         [2]  [5]  [8] [12] [16] [23] [38]
          L         H
```

Recalculate middle:

```text
mid = (0 + 2) / 2

mid = 1
```

## ITERATION 2

Current values:

```text
low = 0
high = 2
mid = 1

nums[mid] = 5
target = 5
```

Comparison:

```text
5 == 5
```

Target found!

```text
return 1;
```

**Final Output: 1**

### Complete iteration table

| Iteration | Low | High | Mid | nums[mid] | Decision |
|---|---:|---:|---:|---:|---|
| 1 | 0 | 6 | 3 | 12 | Search left |
| 2 | 0 | 2 | 1 | 5 | Found |

### What did we understand?

- Target was smaller than the first middle element.
- The right half was eliminated.
- A new middle was calculated.
- Target was found in the second iteration.

---

# 5. DRY RUN 3 — TARGET NOT PRESENT

### Example

```text
nums = [2, 5, 8, 12, 16, 23, 38]

target = 20
```

This example is important because we need to understand why Binary Search returns -1.

## ITERATION 1

Initial values:

```text
low = 0
high = 6
mid = 3

nums[mid] = 12
target = 20
```

Comparison:

```text
20 > 12
```

Target is greater.

Search the RIGHT HALF.

Update:

```text
low = mid + 1

low = 3 + 1

low = 4
```

New search range:

```text
Index:    0    1    2    3    4    5    6

         [2]  [5]  [8] [12] [16] [23] [38]
                              L         H
```

## ITERATION 2

Current values:

```text
low = 4
high = 6

mid = (4 + 6) / 2

mid = 5

nums[mid] = 23
target = 20
```

Comparison:

```text
20 < 23
```

Target is smaller.

Search the LEFT HALF.

Update:

```text
high = mid - 1

high = 5 - 1

high = 4
```

New search range:

```text
Index:    0    1    2    3    4    5    6

         [2]  [5]  [8] [12] [16] [23] [38]
                              L/H
```

## ITERATION 3

Current values:

```text
low = 4
high = 4

mid = (4 + 4) / 2

mid = 4

nums[mid] = 16
target = 20
```

Comparison:

```text
20 > 16
```

Search the RIGHT HALF.

Update:

```text
low = mid + 1

low = 4 + 1

low = 5
```

New boundaries:

```text
low = 5
high = 4
```

Now check the loop condition:

```text
low <= high

5 <= 4

FALSE
```

The search stops.

```text
return -1;
```

**Final Output: -1**

### Complete iteration table

| Iteration | Low | High | Mid | nums[mid] | Decision |
|---|---:|---:|---:|---:|---|
| 1 | 0 | 6 | 3 | 12 | Search right |
| 2 | 4 | 6 | 5 | 23 | Search left |
| 3 | 4 | 4 | 4 | 16 | Search right |
| End | 5 | 4 | - | - | Return -1 |

### What did we understand?

- Target was not present.
- Search space kept decreasing.
- Eventually low became greater than high.
- An empty search range means the target does not exist.

This is why the loop condition is `low <= high`.

---

# 6. IMPORTANT EDGE CASES FOR REVISION

| Situation | Input | Target | Output |
|---|---|---:|---:|
| First element | [2,5,8,12] | 2 | 0 |
| Last element | [2,5,8,12] | 12 | 3 |
| Middle element | [2,5,8,12,16] | 8 | 2 |
| Target smaller | [3,5,8,12] | 1 | -1 |
| Target greater | [3,5,8,12] | 20 | -1 |
| Single element, found | [5] | 5 | 0 |
| Single element, absent | [5] | 8 | -1 |

---

# 7. IMPORTANT CONCEPTS TO REMEMBER

### 1. Why do we use low <= high?

To ensure that the final remaining element is also checked.

### 2. Why do we use mid - 1 and mid + 1?

Because the middle element has already been checked. We should not include it again in the next search range.

### 3. Why must the middle be recalculated?

Because low and high change after every comparison. The middle of the new search range will be different.

### 4. Why is Binary Search faster than Linear Search?

Linear Search checks elements one by one.

Binary Search eliminates approximately half of the remaining elements in every iteration.

### 5. Why use this formula?

```java
mid = low + (high - low) / 2;
```

It prevents integer overflow that can occur with:

```java
mid = (low + high) / 2;
```

### 6. Can Binary Search work on an unsorted array?

Standard Binary Search requires sorted data because the comparison with the middle element determines which half can be eliminated.

---

# 8. APPROACH COMPARISON

| Approach | Best Time | Worst Time | Space |
|---|---|---|---|
| Linear Search | O(1) | O(n) | O(1) |
| Iterative Binary Search | O(1) | O(log n) | O(1) |
| Recursive Binary Search | O(1) | O(log n) | O(log n) |

**Preferred approach:** Iterative Binary Search.

Reason: Optimal logarithmic time with constant auxiliary space.

---

# 9. INTERVIEW REVISION QUESTIONS

Try answering these without looking at the notes.

1. What is Binary Search?
2. Why must the array be sorted?
3. What are low, high and mid?
4. Why do we use `low <= high`?
5. What happens when target is smaller than nums[mid]?
6. What happens when target is greater than nums[mid]?
7. Why do we exclude the middle element?
8. Why is Binary Search O(log n)?
9. What is the difference between iterative and recursive Binary Search?
10. Why is iterative Binary Search preferred over recursive Binary Search?
11. Why can `(low + high) / 2` cause integer overflow?
12. What happens when the target does not exist?

---

# 10. GIT REVISION CHECKLIST

- [x] Understand Binary Search concept.
- [x] Understand low, high and mid.
- [x] Understand all three comparison conditions.
- [x] Understand boundary updates.
- [x] Understand mid calculation and overflow.
- [x] Understand loop termination.
- [x] Understand time and space complexity.
- [x] Complete three different dry runs.
- [ ] Implement Linear Search without looking.
- [ ] Implement Iterative Binary Search without looking.
- [ ] Implement Recursive Binary Search without looking.
- [ ] Explain Binary Search in an interview.
- [ ] Revise after 1 day.
- [ ] Revise after 3 days.
- [ ] Revise after 7 days.
- [ ] Revise after 30 days.

---

## FINAL REVISION SUMMARY

**Problem:** Find target in a sorted array and return its index.

**Best approach:** Iterative Binary Search.

**Main logic:**
- Find the middle.
- Compare with target.
- Eliminate the irrelevant half.
- Repeat until found or the search range becomes empty.

**Time Complexity:** O(log n)

**Space Complexity:** O(1)

**Most important condition:**

`while (low <= high)`

**Most important boundary updates:**

- Left half → `high = mid - 1`
- Right half → `low = mid + 1`

**Key learning:** Binary Search works by reducing the search space by approximately half after every comparison.
