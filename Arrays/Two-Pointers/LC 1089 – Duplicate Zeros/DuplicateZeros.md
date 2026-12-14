
# LeetCode 1089 - Duplicate Zeros

## 1. Problem Details

- **LeetCode Number:** 1089
- **Problem Name:** Duplicate Zeros
- **Difficulty:** Easy
- **Topic:** Arrays
- **Pattern:** In-place Array Manipulation / Two Pointers
- **Language:** Java
- **Main Approach:** Backward Traversal

### Problem Statement

Given a fixed-length integer array `arr`, duplicate each occurrence of zero, shifting the remaining elements to the right.

The array must retain its original length.

Elements beyond the original array length are discarded.

Modify the original array in-place.

### Example 1

Input:
```text
arr = [1,0,2,3,0,4,5,0]
```

Output:
```text
[1,0,0,2,3,0,0,4]
```

### Example 2

Input:
```text
arr = [1,2,3]
```

Output:
```text
[1,2,3]
```

### Example 3

Input:
```text
arr = [0,0,0,0,0,0,0]
```

Output:
```text
[0,0,0,0,0,0,0]
```

---

## 2. Understanding the Problem

Whenever we encounter zero:

1. Keep the original zero.
2. Insert another zero immediately after it.
3. Shift the remaining elements to the right.
4. Discard elements that exceed the original array length.

Important conditions:

- Array length must not change.
- Original array must be modified.
- Elements must maintain their relative order.
- Extra elements outside the array are discarded.

### What does in-place mean?

In-place means modifying the original array rather than creating another array for the final answer.

---

## 3. Pattern Identification

**Pattern:** In-place Array Manipulation / Two Pointers

How to identify this pattern:

1. The problem requires modifying an existing array.
2. Inserting elements causes shifting.
3. Shifting from the beginning can overwrite existing values.
4. Backward traversal avoids overwriting unprocessed values.
5. Two pointers help track original and expanded positions.

---

## 4. Steps to Approach the Problem

### Step 1: Understand the array modification

Each zero requires one additional position.

### Step 2: Identify the difficulty

If we start shifting from the beginning, we may overwrite values that we still need.

### Step 3: Think of brute force

Create a temporary array and copy the elements while duplicating zeros.

### Step 4: Think of optimization

Can we modify the original array without an extra array?

Yes. We can traverse backwards.

### Step 5: Count zeros

Count how many zeros are present.

### Step 6: Calculate the virtual index

Use:

```java
int j = n + zeros - 1;
```

This represents the last position of the logically expanded array.

### Step 7: Use two pointers

- `i` = original array pointer.
- `j` = virtual expanded array pointer.

### Step 8: Traverse backwards

Start from the last element and move towards index zero.

### Step 9: Handle zero duplication

If the current element is zero, write it twice, provided the destination is inside the original array.

---

## 5. Approach 1 - Brute Force

### Logic

Create a temporary array of the same length.

Copy every element into it. Whenever the element is zero, copy another zero.

Finally, copy the temporary array back into the original array.

### Algorithm

1. Create `temp` of size n.
2. Initialize `j = 0`.
3. Traverse the original array.
4. Copy the current element to temp[j].
5. Increment j.
6. If the element is zero, insert another zero.
7. Stop when the temporary array is full.
8. Copy temp into arr.

### Dry Run

Input:

```text
arr = [1,0,2,3]
```

| Original element | Temporary array |
|---|---|
| 1 | [1,_,_,_] |
| 0 | [1,0,0,_] |
| 2 | [1,0,0,2] |

Output:

```text
[1,0,0,2]
```

### Complexity

- Time: O(n)
- Auxiliary Space: O(n)

### Limitation

Requires an additional array.

---

## 6. Approach 2 - Optimal Two Pointers

### Main Idea

Instead of shifting elements from left to right, start from the right side.

This prevents overwriting original values before processing them.

### Step 1: Count zeros

```java
int zeros = 0;

for (int i = 0; i < n; i++) {
    if (arr[i] == 0) {
        zeros++;
    }
}
```

Why?

Every zero requires one additional position.

### Step 2: Initialize pointers

```java
int j = n + zeros - 1;
```

Here:

- `i` starts at the last original array index.
- `j` starts at the last virtual expanded index.

### Step 3: Traverse backwards

```java
for (int i = n - 1; i >= 0; i--)
```

Why backwards?

Because we need to shift elements towards the right without losing their original values.

### Step 4: Copy the current element

```java
if (j < n) {
    arr[j] = arr[i];
}
```

Why check `j < n`?

Because the virtual array can be larger than the original array.

We must write only within valid array boundaries.

### Step 5: Duplicate zeros

```java
if (arr[i] == 0) {
    j--;

    if (j < n) {
        arr[j] = 0;
    }
}
```

The current zero is copied once, and this condition creates its second copy.

### Step 6: Move the virtual pointer

```java
j--;
```

Move to the previous destination position.

---

## 7. Detailed Dry Run

Input:

```text
arr = [1,0,2,3,0,4,5,0]
```

Initial values:

```text
n = 8
zeros = 3

i = 7
j = 8 + 3 - 1 = 10
```

| i | arr[i] | j before | Operation |
|---|---|---|---|
| 7 | 0 | 10 | Duplicate cannot fit |
| 6 | 5 | 8 | Skip outside boundary |
| 5 | 4 | 7 | Place 4 at index 7 |
| 4 | 0 | 6 | Place zero at 6 and 5 |
| 3 | 3 | 4 | Place 3 at index 4 |
| 2 | 2 | 3 | Place 2 at index 3 |
| 1 | 0 | 2 | Place zero at 2 and 1 |
| 0 | 1 | 0 | Place 1 at index 0 |

Final output:

```text
[1,0,0,2,3,0,0,4]
```

---

## 8. Why Do We Need Two Pointers?

| Pointer | Meaning |
|---|---|
| i | Original element position |
| j | Expanded destination position |

Example:

```text
Original array:
[1,0,2,3]

Virtual expanded array:
[1,0,0,2,3]
```

The original array cannot hold all five elements.

The virtual pointer helps us identify which elements fit into the original array.

---

## 9. Complexity Comparison

| Approach | Time Complexity | Auxiliary Space |
|---|---|---|
| Brute Force | O(n) | O(n) |
| Optimal Two Pointers | O(n) | O(1) |

### Best Approach

Two Pointers with backward traversal.

Reason:

- No temporary array.
- Only one counting pass and one backward pass.
- Constant auxiliary space.
- Modifies the original array.

---

## 10. Important Java Concepts

### 1. Array Length

```java
int n = arr.length;
```

Returns the number of elements in the array.

### 2. Backward For Loop

```java
for (int i = n - 1; i >= 0; i--)
```

Starts from the last index and moves towards zero.

### 3. Array Assignment

```java
arr[j] = arr[i];
```

Copies the value at index i into index j.

### 4. Boundary Checking

```java
if (j < n)
```

Prevents writing beyond the original array's last index.

### 5. Virtual Index

```java
int j = n + zeros - 1;
```

Represents the last position after logically duplicating all zeros.

---

## 11. Common Mistakes

1. Traversing forward and overwriting unprocessed elements.
2. Forgetting to count zeros before modifying the array.
3. Initializing j incorrectly.
4. Forgetting to duplicate the zero.
5. Writing outside the array boundary.
6. Forgetting the final `j--`.
7. Confusing the original pointer with the virtual pointer.
8. Assuming the virtual expanded array is actually created.

### Important Observation

The original array is not physically expanded.

The variable `j` only tracks the positions that elements would occupy in the expanded version.

---

## 12. Edge Cases

| Input | Output |
|---|---|
| [1,2,3] | [1,2,3] |
| [0] | [0] |
| [0,1,2,3] | [0,0,1,2] |
| [1,0] | [1,0] |
| [0,0,0] | [0,0,0] |
| [1,0,2,3,0] | [1,0,0,2,3] |

---

## 13. Interview Explanation

"I first considered using a temporary array to duplicate zeros and copy the result back. This takes O(n) time and O(n) auxiliary space.

For the optimal solution, I use two pointers and backward traversal.

First, I count the number of zeros and calculate the virtual expanded array's last index.

Then I traverse the original array backwards. One pointer tracks the original elements, while another tracks their expanded positions.

If the destination is within the original array boundary, I copy the element. If the element is zero, I write another zero as well.

Backward traversal prevents overwriting unprocessed elements.

The final solution takes O(n) time and O(1) auxiliary space."

---

## 14. Revision Checklist

- [ ] Understand the problem requirement.
- [ ] Understand in-place modification.
- [ ] Implement brute force using a temporary array.
- [ ] Understand why forward shifting is risky.
- [ ] Count zeros correctly.
- [ ] Calculate the virtual index.
- [ ] Understand the roles of i and j.
- [ ] Implement the optimal solution using a for loop.
- [ ] Dry-run without looking at notes.
- [ ] Recall O(n) time and O(1) auxiliary space.
- [ ] Explain why backward traversal is required.

---

## 15. Git Commands

```bash
cd "C:\Users\Thrisha G V\OneDrive\Documents\leetcode-solutions"

git status

git add Arrays/Two-Pointers/DuplicateZeros/DuplicateZeros.java

git add Arrays/Two-Pointers/DuplicateZeros/DuplicateZeros.md

git commit -m "Add LeetCode 1089 Duplicate Zeros"

git push origin main
```

---

## 16. Quick Revision

| Question | Answer |
|---|---|
| LC Number | 1089 |
| Topic | Arrays |
| Pattern | Two Pointers |
| Traversal | Backward |
| Original pointer | i |
| Virtual pointer | j |
| Extra variable | zeros |
| Optimal Time | O(n) |
| Optimal Space | O(1) |
| Main concept | Backward in-place modification |
