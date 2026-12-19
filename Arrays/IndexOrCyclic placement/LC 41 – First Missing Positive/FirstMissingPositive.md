
# LC 41 - First Missing Positive

**LeetCode:** https://leetcode.com/problems/first-missing-positive/

**Difficulty:** Hard

**Topics:** Array, Hashing, Cyclic Sort

**Pattern:** In-place Index Placement

**Optimal Approach:** Cyclic Sort

---

# 1. Problem Statement

Given an unsorted integer array nums, return the smallest
missing positive integer.

A positive integer starts from 1.

The solution must have:

- O(n) time complexity.
- O(1) auxiliary space complexity.

### Example 1

Input:

    nums = [1, 2, 0]

Output:

    3

Explanation:

1 and 2 are present.
3 is the first missing positive integer.

### Example 2

Input:

    nums = [3, 4, -1, 1]

Output:

    2

Explanation:

1 is present.
2 is missing.

### Example 3

Input:

    nums = [7, 8, 9, 11, 12]

Output:

    1

Explanation:

1 is not present in the array.

---

# 2. Important Logic of the Problem

## 2.1 Key Observation

For an array of length n, the answer must be between:

    1 and n + 1

Why?

Consider:

    nums = [1, 2, 3, 4]

Array length:

    n = 4

All positive numbers from 1 to 4 are present.

Therefore:

    First missing positive = 5

    Answer = n + 1

If any number between 1 and n is missing, the answer
will be within that range.

## 2.2 Correct Index Concept

The most important observation:

    Correct index = Number - 1

Visual mapping:

| Number | Correct index |
|---|---:|
| 1 | 0 |
| 2 | 1 |
| 3 | 2 |
| 4 | 3 |
| 5 | 4 |
| 6 | 5 |

Example:

    nums = [3, 4, -1, 1]

Number 3 belongs at index 2.
Number 4 belongs at index 3.
Number 1 belongs at index 0.
Number -1 is invalid.

Our goal is to place every valid number at its correct index.

## 2.3 Index Placement Visual

Before:

    Index:   0   1   2   3
    Array:  [3,  4, -1,  1]

After correct placement:

    Index:   0   1   2   3
    Array:  [1, -1,  3,  4]

Now compare:

    Index 0 -> Expected 1 -> Actual 1
    Index 1 -> Expected 2 -> Actual -1
    Index 2 -> Expected 3 -> Actual 3
    Index 3 -> Expected 4 -> Actual 4

The first mismatch is at index 1.

Therefore:

    Missing positive = 1 + 1 = 2

---

# 3. Pattern Identification

**Pattern:** Cyclic Sort / In-place Index Placement

**Main concept:**

Every valid number should occupy its corresponding index.

Valid number condition:

    nums[i] >= 1 && nums[i] <= n

Correct index:

    nums[i] - 1

Important conditions:

    nums[i] >= 1
    nums[i] <= n
    nums[i] != nums[nums[i] - 1]

All three conditions are required for a swap.

## Why ignore numbers outside 1 to n?

For an array of length n, the answer is between 1 and n + 1.

Therefore:

- Zero cannot be the answer.
- Negative numbers cannot be the answer.
- Numbers greater than n cannot affect the first missing positive.

These values do not need to be placed.

## Why check duplicates?

Consider:

    nums = [1, 1]

Both numbers want to occupy index 0.

If we keep swapping without checking whether the destination
already contains the same number, we may repeat the same swap.

The condition:

    nums[i] != nums[nums[i] - 1]

prevents unnecessary swaps.

---

# 4. Approach 1 - Brute Force

## Logic

Check positive integers one by one, starting from 1.

For every positive number:

1. Search the entire array.
2. If the number exists, check the next positive number.
3. If it does not exist, return it.
4. If all numbers from 1 to n exist, return n + 1.

## Example

Input:

    nums = [3, 4, -1, 1]

Check 1:

    1 exists.

Check 2:

    2 does not exist.

Answer:

    2

## Algorithm

    for num from 1 to n + 1:

        found = false

        for each element in nums:

            if element == num:
                found = true
                break

        if found == false:
            return num

    return n + 1

## Complexity

Time: O(n^2)

Space: O(1)

Reason:

For each of the possible positive integers, the entire
array may be searched.

This approach is simple but inefficient.

---

# 5. Approach 2 - HashSet

## Logic

Store all array elements in a HashSet.

Then check positive integers starting from 1.

HashSet provides average O(1) lookup.

## Example

Input:

    nums = [3, 4, -1, 1]

HashSet:

    {3, 4, -1, 1}

Check:

    1 -> Present
    2 -> Missing

Answer:

    2

## Algorithm

1. Create a HashSet.
2. Insert every array element.
3. Check numbers from 1 to n + 1.
4. Return the first number not present in the set.
5. If all are present, return n + 1.

## Complexity

Time: O(n) average

Space: O(n)

Reason:

- Inserting all elements takes O(n) average time.
- Checking positive integers takes O(n) average time.
- The HashSet requires additional memory.

This approach meets the time requirement but does not
meet the O(1) auxiliary space requirement.

---

# 6. Approach 3 - Cyclic Sort (Optimal)

## Logic

Place every valid positive number at its correct index.

The relationship is:

    Number = Index + 1

Therefore:

    Correct index = Number - 1

Example:

    Number 3 -> Index 2
    Number 1 -> Index 0

### Phase 1: Index Placement

Traverse the array.

If the current number is between 1 and n:

1. Find its correct index.
2. Swap it into that index.
3. Stay at the same index.
4. Continue until the current index is settled.

The while loop is important because a swap may bring
another valid number into the current position.

### Phase 2: Find Missing Number

Traverse the array again.

Check:

    nums[i] != i + 1

The first mismatch identifies the missing positive number.

If there is no mismatch:

    return n + 1

## Algorithm

    n = nums.length

    for i from 0 to n - 1:

        while nums[i] >= 1 AND
              nums[i] <= n AND
              nums[i] != nums[nums[i] - 1]:

            correctIndex = nums[i] - 1

            swap nums[i] and nums[correctIndex]

    for i from 0 to n - 1:

        if nums[i] != i + 1:
            return i + 1

    return n + 1

## Complexity

Time: O(n)

Auxiliary Space: O(1)

Reason:

Every successful swap places a valid number at its
correct index.

A position cannot be correctly filled more than once.
Therefore, the total number of successful swaps is O(n).

The algorithm modifies the input array directly and does
not create another array, HashSet or map.

---

# 7. Detailed Dry Run 1 - Multiple Swaps at One Index

Input:

    nums = [3, 4, -1, 1]

    n = 4

Initial array:

    Index:   0   1   2   3
    Array:  [3,  4, -1,  1]

## Iteration 1: i = 0

Current value:

    nums[0] = 3

Check conditions:

    3 >= 1 -> true
    3 <= 4 -> true
    3 != nums[2] -> 3 != -1 -> true

All conditions are true.

Find correct index:

    c = nums[i] - 1
    c = 3 - 1
    c = 2

Swap index 0 and index 2.

Before:

    [3, 4, -1, 1]
     ^     ^

After:

    [-1, 4, 3, 1]

Number 3 is now at index 2.

### Check the same index again

Current:

    nums[0] = -1

Condition:

    -1 >= 1 -> false

Exit while.

Move to i = 1.

## Iteration 2: i = 1

Current:

    nums[1] = 4

Conditions:

    4 >= 1 -> true
    4 <= 4 -> true
    4 != nums[3] -> 4 != 1 -> true

Correct index:

    c = 4 - 1 = 3

Swap index 1 and index 3.

Before:

    [-1, 4, 3, 1]
         ^     ^

After:

    [-1, 1, 3, 4]

Number 4 is now at index 3.

### Check the same index again

Current:

    nums[1] = 1

Conditions:

    1 >= 1 -> true
    1 <= 4 -> true
    1 != nums[0] -> 1 != -1 -> true

Correct index:

    c = 1 - 1 = 0

Swap index 1 and index 0.

Before:

    [-1, 1, 3, 4]
     ^   ^

After:

    [1, -1, 3, 4]

Number 1 is now at index 0.

### Check the same index again

Current:

    nums[1] = -1

Condition:

    -1 >= 1 -> false

Exit while.

Move to i = 2.

## Iteration 3: i = 2

Current:

    nums[2] = 3

Conditions:

    3 >= 1 -> true
    3 <= 4 -> true
    3 != nums[2] -> 3 != 3 -> false

Number 3 is already at its correct index.

No swap.

Move to i = 3.

## Iteration 4: i = 3

Current:

    nums[3] = 4

Conditions:

    4 >= 1 -> true
    4 <= 4 -> true
    4 != nums[3] -> 4 != 4 -> false

Number 4 is already at its correct index.

No swap.

## Phase 1 Result

    Index:   0   1   2   3
    Array:  [1, -1,  3,  4]

## Phase 2: Find Missing Positive

| Index | Actual value | Expected value | Result |
|---|---:|---:|---|
| 0 | 1 | 1 | Match |
| 1 | -1 | 2 | Mismatch |
| 2 | 3 | 3 | Match |
| 3 | 4 | 4 | Match |

At index 1:

    nums[1] != 1 + 1

    return 2

**Final Answer: 2**

---

# 8. Detailed Dry Run 2 - Zero and Missing Last Number

Input:

    nums = [1, 2, 0]

    n = 3

Initial:

    Index:   0   1   2
    Array:  [1,  2,  0]

## Phase 1: Index Placement

### i = 0

Current:

    nums[0] = 1

Conditions:

    1 >= 1 -> true
    1 <= 3 -> true
    1 != nums[0] -> 1 != 1 -> false

Already correct.

### i = 1

Current:

    nums[1] = 2

Conditions:

    2 >= 1 -> true
    2 <= 3 -> true
    2 != nums[1] -> 2 != 2 -> false

Already correct.

### i = 2

Current:

    nums[2] = 0

First condition:

    0 >= 1 -> false

Zero is ignored.

Final array:

    [1, 2, 0]

## Phase 2: Find Missing Positive

| Index | Actual | Expected | Result |
|---|---:|---:|---|
| 0 | 1 | 1 | Match |
| 1 | 2 | 2 | Match |
| 2 | 0 | 3 | Mismatch |

At index 2:

    return 2 + 1

**Final Answer: 3**

Important observation:

When all numbers from 1 to n - 1 exist, the missing
number may be n.

---

# 9. Detailed Dry Run 3 - All Numbers Invalid for Placement

Input:

    nums = [7, 8, 9, 11, 12]

    n = 5

Valid range:

    1 to 5

Numbers outside this range do not need placement.

## Phase 1: Index Placement

### i = 0

    nums[0] = 7

    7 >= 1 -> true
    7 <= 5 -> false

No swap.

### i = 1

    nums[1] = 8

    8 >= 1 -> true
    8 <= 5 -> false

No swap.

### i = 2

    nums[2] = 9

    9 >= 1 -> true
    9 <= 5 -> false

No swap.

### i = 3

    nums[3] = 11

    11 >= 1 -> true
    11 <= 5 -> false

No swap.

### i = 4

    nums[4] = 12

    12 >= 1 -> true
    12 <= 5 -> false

No swap.

Final array:

    [7, 8, 9, 11, 12]

## Phase 2: Find Missing Positive

At index 0:

    nums[0] = 7
    Expected = 1

    7 != 1 -> true

Return:

    1

**Final Answer: 1**

Important observation:

The first positive number is missing, so the algorithm
does not need to inspect the remaining positions.

---

# 10. Detailed Dry Run 4 - Duplicate Numbers

Input:

    nums = [1, 1]

    n = 2

Initial:

    Index:   0   1
    Array:  [1,  1]

## Phase 1: Index Placement

### i = 0

Current:

    nums[0] = 1

Conditions:

    1 >= 1 -> true
    1 <= 2 -> true
    1 != nums[0] -> 1 != 1 -> false

No swap.

### i = 1

Current:

    nums[1] = 1

Conditions:

    1 >= 1 -> true
    1 <= 2 -> true
    1 != nums[0] -> 1 != 1 -> false

No swap.

Final:

    [1, 1]

## Phase 2: Find Missing Positive

Index 0:

    nums[0] = 1
    Expected = 1

    Match.

Index 1:

    nums[1] = 1
    Expected = 2

    Mismatch.

Return:

    2

**Final Answer: 2**

Important observation:

Duplicate values must not cause repeated swapping.

---

# 11. Overall Dry Run Summary

| Input | Array after placement | Answer |
|---|---|---:|
| [3, 4, -1, 1] | [1, -1, 3, 4] | 2 |
| [1, 2, 0] | [1, 2, 0] | 3 |
| [7, 8, 9, 11, 12] | [7, 8, 9, 11, 12] | 1 |
| [1, 1] | [1, 1] | 2 |

---

# 12. Edge Cases

| Input | Output | Reason |
|---|---:|---|
| [] | 1 | Empty array |
| [1] | 2 | 1 exists |
| [0] | 1 | Zero is not positive |
| [-1, -2] | 1 | No positive values |
| [1, 2, 3] | 4 | All numbers from 1 to n exist |
| [1, 1] | 2 | Duplicate |
| [2, 2, 2] | 1 | 1 is missing |
| [3, 4, -1, 1] | 2 | 2 is missing |
| [7, 8, 9, 11, 12] | 1 | 1 is missing |
| [2, 1] | 3 | Both valid numbers exist |

---

# 13. Common Mistakes

1. Sorting the array and assuming it satisfies O(n) time.
2. Creating a new array or HashSet in the optimal approach.
3. Forgetting to ignore zero and negative numbers.
4. Forgetting to ignore numbers greater than n.
5. Using if instead of while for repeated placement.
6. Forgetting the duplicate check.
7. Calculating the correct index as nums[i] instead of nums[i] - 1.
8. Returning nums[i] instead of i + 1 when a mismatch is found.
9. Forgetting the final return n + 1.
10. Assuming the input array is already sorted.

---

# 14. Important Java Concepts

| Concept | Purpose |
|---|---|
| nums.length | Gets array length |
| for loop | Traverses array |
| while loop | Repeats placement swaps |
| nums[i] - 1 | Finds correct index |
| Temporary variable | Performs swapping |
| && | Checks all placement conditions |
| != | Checks mismatch |
| return | Returns first missing positive |

## Important Conditions

Valid range:

    nums[i] >= 1 && nums[i] <= n

Correct index:

    nums[i] - 1

Duplicate protection:

    nums[i] != nums[nums[i] - 1]

Missing number:

    nums[i] != i + 1

Fallback:

    return n + 1

---

# 15. Complexity Comparison

Let n = array length.

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | O(n^2) | O(1) |
| HashSet | O(n) average | O(n) |
| Cyclic Sort | O(n) | O(1) |

## Why Cyclic Sort is Optimal

- Each valid number is placed at its correct index.
- Every successful swap fixes at least one position.
- Total successful swaps are bounded by O(n).
- The verification pass takes O(n).
- No additional data structure is created.

Total:

    Time = O(n)
    Auxiliary Space = O(1)

---

# 16. Interview Explanation

"I use an in-place index placement approach.

For an array of length n, the answer must be between 1
and n + 1.

I traverse the array and place every valid positive
number x at index x - 1.

I use a while loop because after a swap, the current
index may contain another number that also needs placement.

I ignore negative numbers, zero, values greater than n,
and duplicates.

After the placement phase, I traverse the array again.
The first index where nums[i] is not equal to i + 1
gives the missing positive number.

If every position is correct, I return n + 1.

The time complexity is O(n), and the auxiliary space
complexity is O(1)."

---

# 17. Quick Revision Notes

Problem:
LC 41 - First Missing Positive

Pattern:
Cyclic Sort / In-place Index Placement

Core rule:

    Correct index = Number - 1

Valid range:

    1 <= nums[i] <= n

Swap condition:

    nums[i] != nums[nums[i] - 1]

Find missing:

    nums[i] != i + 1

Final return:

    n + 1

Optimal complexity:

    Time: O(n)
    Auxiliary Space: O(1)

Most important concept:

Place every valid positive number at its correct index.
Then the first index mismatch identifies the answer.

---

# 18. Revision Checklist

- [ ] Understand why answer is between 1 and n + 1.
- [ ] Understand correct index = number - 1.
- [ ] Understand the valid range condition.
- [ ] Understand the duplicate protection condition.
- [ ] Understand why while is needed instead of if.
- [ ] Dry run [3, 4, -1, 1].
- [ ] Dry run [1, 2, 0].
- [ ] Dry run [7, 8, 9, 11, 12].
- [ ] Dry run duplicate values.
- [ ] Write the optimal solution independently.
- [ ] Explain O(n) time complexity.
- [ ] Explain O(1) auxiliary space.
- [ ] Explain the algorithm in an interview.

---

# 19. Git Commands

    git status

    git add Arrays/Cyclic-Sort/FirstMissingPositive/

    git commit -m "Add LC 41 First Missing Positive"

    git push origin main
