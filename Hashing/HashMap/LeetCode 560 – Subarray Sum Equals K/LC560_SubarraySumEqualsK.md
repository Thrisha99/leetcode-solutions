
# LeetCode 560 — Subarray Sum Equals K

**Topic:** Arrays → Prefix Sum → HashMap  
**Pattern:** Prefix Sum + HashMap Frequency Counting  
**Difficulty:** Medium  
**Status:** Solved — Optimal Approach

**Problem Link:** https://leetcode.com/problems/subarray-sum-equals-k/

---

# 1. Problem Understanding

Given an integer array nums and an integer k, return
the total number of continuous, non-empty subarrays
whose sum equals k.

A subarray is a continuous part of an array.

### Example

Input:

nums = [1, 1, 1]
k = 2

Output:

2

Valid subarrays:

- [1, 1] → indices 0 to 1
- [1, 1] → indices 1 to 2

Total = 2.

Important:

We must count the number of valid subarrays, not return
the subarrays themselves.

---

# 2. Important Concepts

## A. Prefix Sum

Prefix sum means the cumulative sum of elements from
the beginning of an array up to the current index.

Example:

nums = [1, 2, 3, 4]

| Index | Element | Prefix Sum |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | 6 |
| 3 | 4 | 10 |

Prefix sums:

[1, 3, 6, 10]

Each prefix sum contains the sum of all elements
from index 0 to the current index.

## B. Subarray Sum Using Prefix Sum

Suppose:

nums = [2, 3, 4, 5]

Prefix sums:

[2, 5, 9, 14]

To calculate the sum of a subarray, subtract
the prefix sum before its starting position
from the prefix sum at its ending position.

Example:

Subarray [3, 4]

Current prefix sum = 9

Previous prefix sum = 2

Subarray sum:

9 - 2 = 7

This gives the sum without traversing the subarray again.

## C. Important Formula

Let:

currentPrefix = prefix sum at current index

previousPrefix = prefix sum before the subarray starts

Then:

currentPrefix - previousPrefix = k

Rearranging:

previousPrefix = currentPrefix - k

Therefore:

REQUIRED PREFIX SUM = CURRENT PREFIX SUM - k

This is the most important formula in this problem.

## D. Why HashMap?

We need to find whether the required previous prefix
sum has appeared before.

Instead of searching through all previous prefix sums,
we use a HashMap.

The HashMap stores:

Prefix Sum → Frequency

Example:

0 → 1
1 → 2
2 → 1
3 → 1

Meaning:

- Prefix sum 0 appeared once.
- Prefix sum 1 appeared twice.
- Prefix sum 2 appeared once.
- Prefix sum 3 appeared once.

## E. Why Frequency Instead of Just Existence?

The same prefix sum can appear multiple times.

Each occurrence can represent a different starting
position for a valid subarray.

Therefore, we must store how many times each prefix
sum has appeared.

We add the entire frequency to count, not just 1.

---

# 3. Important HashMap Operations

## 1. map.put(0, 1)

Initializes the empty prefix with frequency 1.

Why?

It allows us to count subarrays that start at index 0.

Example:

nums = [2, 3]
k = 5

At index 1:

currentSum = 5

rem = 5 - 5 = 0

The initial entry 0 → 1 allows [2, 3] to be counted.

## 2. map.containsKey(rem)

Checks whether the required previous prefix sum
exists in the HashMap.

## 3. map.get(rem)

Returns the frequency of the required prefix sum.

This frequency tells us how many valid subarrays
end at the current index.

## 4. map.getOrDefault(sum, 0) + 1

Increases the frequency of the current prefix sum.

Example:

Before:

map = {0=1, 2=1}

Current sum = 2

map.getOrDefault(2, 0) + 1

= 1 + 1

= 2

After:

map = {0=1, 2=2}

The frequency of prefix sum 2 has increased.

---

# 4. Why Initialize map.put(0, 1)?

This is one of the most important parts of the problem.

Consider:

nums = [2, 3]
k = 5

At index 1:

Current prefix sum = 5

Required prefix sum:

5 - 5 = 0

The required prefix sum 0 represents the position
before the array starts.

This is called the empty prefix.

Without:

map.put(0, 1)

we would fail to count subarrays that start at index 0.

---

# 5. Why Check Before Updating the Map?

Correct order:

1. Calculate current prefix sum.
2. Calculate required prefix sum.
3. Check whether required prefix sum exists.
4. Add its frequency to count.
5. Update the current prefix sum frequency.

Why?

We must use a PREVIOUS prefix sum to form a
non-empty subarray.

If we update the map before checking, when k = 0,
the current prefix could match itself and incorrectly
represent an empty subarray.

Correct sequence:

sum += nums[i]

rem = sum - k

if (map.containsKey(rem)):
    count += map.get(rem)

map.put(sum, map.getOrDefault(sum, 0) + 1)

---

# 6. Dry Run 1 — Positive Numbers

### Input

nums = [1, 2, 3]

k = 3

Expected output = 2

Valid subarrays:

[1, 2] → sum 3

[3] → sum 3

## Initial State

sum = 0

count = 0

HashMap:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |

## Step 1 — Index 0

Current element = 1

Calculate:

sum = 0 + 1 = 1

rem = sum - k

rem = 1 - 3 = -2

Check HashMap:

Does -2 exist?

NO.

No valid subarray ends at this index.

Update the map:

map.put(1, 1)

Current state:

sum = 1

count = 0

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |
| 1 | 1 |

## Step 2 — Index 1

Current element = 2

Calculate:

sum = 1 + 2 = 3

rem = 3 - 3 = 0

Check HashMap:

Does 0 exist?

YES.

map.get(0) = 1

Update count:

count = 0 + 1 = 1

Which subarray?

[1, 2]

Because the previous prefix sum was 0, the
subarray starts at index 0.

Update map:

map.put(3, 1)

Current state:

sum = 3

count = 1

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |
| 1 | 1 |
| 3 | 1 |

## Step 3 — Index 2

Current element = 3

Calculate:

sum = 3 + 3 = 6

rem = 6 - 3 = 3

Check HashMap:

Does 3 exist?

YES.

map.get(3) = 1

Update count:

count = 1 + 1 = 2

Which subarray?

[3]

Because:

Current prefix = 6

Previous prefix = 3

6 - 3 = 3

Update map:

map.put(6, 1)

Final state:

sum = 6

count = 2

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |
| 1 | 1 |
| 3 | 1 |
| 6 | 1 |

**Output: 2**

### Visual Summary

Array:

[1, 2, 3]

Prefix sums:

[1, 3, 6]

Valid subarrays:

[1, 2] = 3

[3] = 3

Total = 2.

---

# 7. Dry Run 2 — Negative Numbers and Repeated Prefix Sums

### Input

nums = [1, -1, 0]

k = 0

Expected output = 3

Valid subarrays:

1. [1, -1]
2. [0]
3. [1, -1, 0]

This example demonstrates why frequency counting
is important.

## Initial State

sum = 0

count = 0

HashMap:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |

## Step 1 — Index 0

Current element = 1

sum = 0 + 1 = 1

rem = 1 - 0 = 1

Does 1 exist in the map?

NO.

count = 0

Update map:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |
| 1 | 1 |

## Step 2 — Index 1

Current element = -1

sum = 1 + (-1) = 0

rem = 0 - 0 = 0

Does 0 exist?

YES.

Frequency = 1

Update:

count = 0 + 1 = 1

Valid subarray:

[1, -1]

Now update the frequency of prefix sum 0.

Old frequency = 1

New frequency = 1 + 1 = 2

HashMap:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 2 |
| 1 | 1 |

Important:

Prefix sum 0 has now appeared twice.

## Step 3 — Index 2

Current element = 0

sum = 0 + 0 = 0

rem = 0 - 0 = 0

Does 0 exist?

YES.

Frequency = 2

Update:

count = 1 + 2 = 3

Why add 2?

Because there are two previous occurrences
of prefix sum 0.

They represent two different subarrays:

1. [0]
2. [1, -1, 0]

Now update frequency:

Old frequency = 2

New frequency = 3

Final HashMap:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 3 |
| 1 | 1 |

Final count:

3

**Output: 3**

### Visual Prefix Sum Understanding

Array:

Index:       0    1    2

Element:     1   -1    0

Prefix sum:  1    0    0

Notice:

Prefix sum 0 appears repeatedly.

Every previous occurrence of 0 can create
a new subarray with sum 0.

This is why we store frequencies.

---

# 8. Dry Run 3 — All Zeros

### Input

nums = [0, 0, 0]

k = 0

Expected output = 6

Every possible non-empty subarray has sum 0.

## All Valid Subarrays

Starting at index 0:

[0]

[0, 0]

[0, 0, 0]

Starting at index 1:

[0]

[0, 0]

Starting at index 2:

[0]

Total = 6.

## Initial State

sum = 0

count = 0

HashMap:

| Prefix Sum | Frequency |
|---:|---:|
| 0 | 1 |

## Step 1 — Index 0

Current element = 0

sum = 0 + 0 = 0

rem = 0 - 0 = 0

Frequency of 0 = 1

count = 0 + 1 = 1

Update map frequency:

0 → 2

## Step 2 — Index 1

Current element = 0

sum = 0

rem = 0

Frequency of 0 = 2

count = 1 + 2 = 3

Update map frequency:

0 → 3

## Step 3 — Index 2

Current element = 0

sum = 0

rem = 0

Frequency of 0 = 3

count = 3 + 3 = 6

Update map frequency:

0 → 4

## Complete Table

| Index | Element | Sum | rem | Frequency added | Count | Frequency of 0 after update |
|---:|---:|---:|---:|---:|---:|---:|
| Initial | - | 0 | - | - | 0 | 1 |
| 0 | 0 | 0 | 0 | 1 | 1 | 2 |
| 1 | 0 | 0 | 0 | 2 | 3 | 3 |
| 2 | 0 | 0 | 0 | 3 | 6 | 4 |

**Output: 6**

### Why 1 + 2 + 3?

Every new zero creates one valid subarray for
each previous prefix position.

Index 0:

1 new subarray.

Index 1:

2 new subarrays.

Index 2:

3 new subarrays.

Total:

1 + 2 + 3 = 6.

---

# 9. Compare the Three Dry Runs

| Example | Input | k | Output | Main concept |
|---|---|---:|---:|---|
| 1 | [1, 2, 3] | 3 | 2 | Normal prefix matching |
| 2 | [1, -1, 0] | 0 | 3 | Repeated prefix sums |
| 3 | [0, 0, 0] | 0 | 6 | Frequency counting |

---

# 10. Why Sliding Window Is Not Generally Valid

For a standard sliding-window approach, we often rely
on the sum increasing when adding positive values
and decreasing when removing them.

Negative values break that predictable behaviour.

Example:

nums = [2, -1, 2]

k = 3

Adding -1 decreases the running sum.

Therefore, we cannot reliably decide whether to expand
or shrink the window based only on whether the sum is
greater than or less than k.

Prefix Sum + HashMap handles positive numbers,
negative numbers and zeros.

---

# 11. Approach Comparison

Let n = number of array elements.

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | O(n²) | O(1) |
| Prefix Sum + HashMap | O(n) average | O(n) |

### Why is Prefix Sum + HashMap better?

Brute force generates every possible continuous subarray.

Prefix Sum + HashMap processes each element once
and checks the required previous prefix sum using
an average O(1) HashMap lookup.

Therefore, it reduces the average time complexity
from O(n²) to O(n).

---

# 12. Common Mistakes

1. Forgetting map.put(0, 1).

   This causes subarrays starting at index 0 to be missed.

2. Checking sum == k instead of sum - k.

   We need the required previous prefix sum.

3. Using count++ instead of count += map.get(rem).

   Multiple previous prefix sums may create multiple
   valid subarrays ending at the current index.

4. Updating the HashMap before checking the required
   prefix sum.

   This can count an empty subarray when k = 0.

5. Storing only whether a prefix sum exists.

   We need its frequency, not just its presence.

6. Using sliding window with negative values.

   The usual sliding-window logic is not reliable
   for this general problem.

7. Confusing subarrays with subsequences.

   A subarray must contain continuous elements.

---

# 13. Interview Explanation

"I use prefix sum combined with a HashMap to count
continuous subarrays whose sum equals k.

At each index, I calculate the current prefix sum.

Using the formula:

previousPrefix = currentPrefix - k

I find the prefix sum required to form a subarray
whose sum is k.

The HashMap stores previously encountered prefix sums
and their frequencies.

If the required prefix sum exists, I add its frequency
to the answer because each occurrence represents
a different valid starting position.

Then I update the frequency of the current prefix sum.

I initialize the HashMap with 0 mapped to 1 to handle
subarrays starting from index 0.

The average time complexity is O(n), and the auxiliary
space complexity is O(n)."

---

# 14. Final Revision Cheat Sheet

PROBLEM:

Count continuous, non-empty subarrays whose sum = k.

PATTERN:

Prefix Sum + HashMap Frequency.

FORMULA:

previousPrefix = currentPrefix - k

INITIALIZATION:

map.put(0, 1)

VARIABLES:

sum   -> Current prefix sum

rem   -> Required previous prefix sum

count -> Number of valid subarrays

map   -> Prefix sum and its frequency

ORDER:

1. sum += nums[i]

2. rem = sum - k

3. If map contains rem:
       count += map.get(rem)

4. Update:
       map.put(sum, map.getOrDefault(sum, 0) + 1)

COMPLEXITY:

Time  -> O(n) average

Space -> O(n)

IMPORTANT:

- Handles positive numbers.
- Handles negative numbers.
- Handles zeros.
- Frequency is essential.
- Do not use the ordinary sliding-window approach
  for the general problem.

---

# 15. Revision Checklist

- [ ] Understand prefix sum.
- [ ] Derive currentPrefix - previousPrefix = k.
- [ ] Derive previousPrefix = currentPrefix - k.
- [ ] Understand why HashMap is needed.
- [ ] Understand why frequency is stored.
- [ ] Understand map.put(0, 1).
- [ ] Explain why lookup happens before updating.
- [ ] Dry run positive numbers.
- [ ] Dry run negative numbers.
- [ ] Dry run all zeros.
- [ ] Explain why sliding window is not generally valid.
- [ ] Write the optimal solution without referring to notes.
- [ ] Explain O(n) average time and O(n) space.

---

# 16. Related LeetCode Problems

1. [LC 1 — Two Sum](https://leetcode.com/problems/two-sum/)
2. [LC 303 — Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/)
3. [LC 525 — Contiguous Array](https://leetcode.com/problems/contiguous-array/)
4. [LC 523 — Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/)
5. [LC 974 — Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/)
6. [LC 930 — Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/)

---

# 17. Git Commands

```bash
git status

git add Arrays/560_SubarraySumEqualsK.java
git add Arrays/560_SubarraySumEqualsK.md

git commit -m "Add LeetCode 560 Subarray Sum Equals K solutions and notes"

git push origin main
```
