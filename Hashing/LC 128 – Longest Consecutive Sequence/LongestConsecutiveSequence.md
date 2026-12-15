
# LC 128 - Longest Consecutive Sequence

**LeetCode:** https://leetcode.com/problems/longest-consecutive-sequence/

**Difficulty:** Medium

**Topic:** Arrays, Hashing, HashSet

**Pattern:** HashSet - Sequence Starting Point

---

## 1. Problem Statement

Given an unsorted integer array `nums`, return the length
of the longest consecutive elements sequence.

A consecutive sequence contains numbers that follow one
another without gaps.

The numbers do not need to be adjacent in the original array.

The solution must run in O(n) time.

### Example 1

Input:
nums = [100, 4, 200, 1, 3, 2]

Output:
4

Longest sequence:
1 -> 2 -> 3 -> 4

### Example 2

Input:
nums = [0, 3, 7, 2, 5, 8, 4, 6, 0, 1]

Output:
9

Longest sequence:
0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8

### Example 3

Input:
nums = [1, 0, 1, 2]

Output:
3

Longest sequence:
0 -> 1 -> 2

---

## 2. Pattern Identification

**Primary pattern:** Hashing

**Data structure:** HashSet

Why HashSet?

- Stores unique elements.
- Provides average O(1) lookup.
- Helps check whether the previous or next number exists.
- Avoids repeatedly searching the original array.

Important observation:

A number is the starting point of a consecutive sequence
if its previous number does not exist in the HashSet.

Key condition:

    if (!set.contains(num - 1))

This means the current number has no predecessor and
can be treated as the beginning of a sequence.

---

## 3. Steps to Approach the Problem

1. Understand that the input array is unsorted.
2. Identify that sorting can arrange consecutive numbers,
   but sorting takes O(n log n).
3. Use a HashSet to achieve average O(1) lookup.
4. Insert every array element into the HashSet.
5. Traverse the unique numbers in the HashSet.
6. Check whether the previous number (num - 1) exists.
7. If it exists, skip the current number.
8. If it does not exist, start counting from this number.
9. Keep checking whether the next number exists.
10. Increase the count for every consecutive number.
11. Update the maximum sequence length.
12. Return the longest sequence length.

---

## 4. Approach 1 - Sorting

### Logic

1. Sort the array.
2. Traverse the sorted array.
3. Ignore duplicate elements.
4. If the current number is previous number + 1,
   increase the consecutive count.
5. Otherwise, reset the count to 1.
6. Track the maximum count.

### Example

Original:
[100, 4, 200, 1, 3, 2]

After sorting:
[1, 2, 3, 4, 100, 200]

| Current | Previous | Action | Count |
|---|---|---|---|
| 2 | 1 | Consecutive | 2 |
| 3 | 2 | Consecutive | 3 |
| 4 | 3 | Consecutive | 4 |
| 100 | 4 | Reset | 1 |
| 200 | 100 | Reset | 1 |

Answer = 4

### Java Implementation

    Arrays.sort(nums);

    int count = 1;
    int longest = 1;

    for (int i = 1; i < nums.length; i++) {

        if (nums[i] == nums[i - 1]) {
            continue;
        }

        if (nums[i] == nums[i - 1] + 1) {
            count++;
        } else {
            count = 1;
        }

        longest = Math.max(longest, count);
    }

    return longest;

### Complexity

Time: O(n log n)

Space: Depends on sorting implementation.

Limitation:
Does not satisfy the required O(n) time complexity.

---

## 5. Approach 2 - HashSet (Optimal)

### Main Idea

Use a HashSet to check whether numbers exist.

Instead of starting a sequence from every number,
start only when the previous number is absent.

### Step 1 - Insert elements

Input:
[100, 4, 200, 1, 3, 2]

HashSet:
{100, 4, 200, 1, 3, 2}

### Step 2 - Identify sequence starting points

| Number | num - 1 | Present? | Action |
|---|---|---|---|
| 100 | 99 | No | Start |
| 4 | 3 | Yes | Skip |
| 200 | 199 | No | Start |
| 1 | 0 | No | Start |
| 3 | 2 | Yes | Skip |
| 2 | 1 | Yes | Skip |

Only 100, 200 and 1 are starting points.

### Step 3 - Count consecutive elements

Starting from 1:

| Current number | Next number | Present? | Count |
|---|---|---|---|
| 1 | 2 | Yes | 2 |
| 2 | 3 | Yes | 3 |
| 3 | 4 | Yes | 4 |
| 4 | 5 | No | Stop |

Longest = 4

### Java Implementation

    HashSet<Integer> set = new HashSet<>();

    for (int num : nums) {
        set.add(num);
    }

    int longest = 0;

    for (int num : set) {

        if (!set.contains(num - 1)) {

            int currentNum = num;
            int count = 1;

            while (set.contains(currentNum + 1)) {
                currentNum++;
                count++;
            }

            longest = Math.max(longest, count);
        }
    }

    return longest;

### Complexity

Time: O(n) average

Space: O(n)

---

## 6. Detailed Dry Run

Input:

    nums = [100, 4, 200, 1, 3, 2]

Initial:

    longest = 0

HashSet:

    {100, 4, 200, 1, 3, 2}

Sequence 1:

    num = 100
    set.contains(99) = false

    currentNum = 100
    count = 1

    set.contains(101) = false

    longest = 1

Sequence 2:

    num = 200
    set.contains(199) = false

    currentNum = 200
    count = 1

    set.contains(201) = false

    longest = 1

Sequence 3:

    num = 1
    set.contains(0) = false

    currentNum = 1
    count = 1

    set.contains(2) = true
    currentNum = 2
    count = 2

    set.contains(3) = true
    currentNum = 3
    count = 3

    set.contains(4) = true
    currentNum = 4
    count = 4

    set.contains(5) = false

    longest = Math.max(1, 4)
    longest = 4

Numbers 2, 3 and 4 are skipped as starting points
because their previous numbers exist.

Final output:

    4

---

## 7. Java Concepts Used

| Method / Concept | Meaning | Returns |
|---|---|---|
| HashSet<Integer> | Stores unique integers | HashSet object |
| add(num) | Inserts an element | boolean |
| contains(num) | Checks if element exists | boolean |
| ! | Reverses a boolean condition | boolean |
| currentNum++ | Increments current number | Updated variable |
| Math.max(a, b) | Finds larger value | int |
| Arrays.sort(nums) | Sorts the array | void |

### Important condition

    !set.contains(num - 1)

Meaning:

The previous number does not exist.

Therefore, the current number is the beginning of
a consecutive sequence.

### Important while loop

    while (set.contains(currentNum + 1))

Meaning:

Continue as long as the next consecutive number exists.

---

## 8. Complexity Comparison

Let n = number of input elements.

| Approach | Time | Space |
|---|---|---|
| Sorting | O(n log n) | Depends on sorting |
| HashSet | O(n) average | O(n) |

Why is HashSet O(n) average?

- Building the set takes O(n) average time.
- Traversing the set takes O(n).
- Each consecutive sequence is counted from its starting point.
- Numbers inside a sequence are skipped as starting points.
- Therefore, total sequence counting is O(n).

---

## 9. Common Mistakes

1. Checking adjacent elements in the original unsorted array.
2. Using nested loops to find consecutive numbers.
3. Starting sequence counting from every number.
4. Forgetting to skip duplicates.
5. Forgetting to update the longest count.
6. Using sorting and assuming it satisfies O(n).

---

## 10. Edge Cases

| Input | Expected Output | Reason |
|---|---:|---|
| [] | 0 | Empty array |
| [1] | 1 | Single element |
| [1, 2, 3, 4] | 4 | Entire array consecutive |
| [5, 5, 5] | 1 | Duplicate elements |
| [9, 1, 4, 7, 3, 2, 6, 8] | 4 | Longest sequence 6, 7, 8, 9 |
| [100, 4, 200, 1, 3, 2] | 4 | Sequence 1, 2, 3, 4 |

---

## 11. Interview Explanation

"I insert all array elements into a HashSet to enable
average O(1) lookup.

Then I iterate through the set and check whether the
previous number exists.

If the previous number does not exist, the current number
is the starting point of a consecutive sequence.

I count the consecutive numbers by checking whether the
next number exists in the set.

Finally, I update the maximum sequence length.

This gives average O(n) time complexity and O(n) space."

---

## 12. Revision Checklist

- [ ] Understand why sorting is not optimal.
- [ ] Understand why HashSet is used.
- [ ] Understand the starting-point condition.
- [ ] Understand the while loop.
- [ ] Dry run the example independently.
- [ ] Write the optimal code without looking.
- [ ] Explain the O(n) time complexity.
- [ ] Revise edge cases.

---

## 13. Quick Revision

Pattern:
HashSet - Consecutive Sequence

Data structure:
HashSet<Integer>

Most important condition:

    if (!set.contains(num - 1))

Counting condition:

    while (set.contains(currentNum + 1))

Update answer:

    longest = Math.max(longest, count);

Optimal complexity:

    Time: O(n) average
    Space: O(n)

Key idea:

Start counting only from numbers whose previous
number does not exist.

---

## 14. Git Commands

    git status

    git add Arrays/Hashing/LongestConsecutiveSequence/

    git commit -m "Add LC 128 Longest Consecutive Sequence"

    git push origin main
